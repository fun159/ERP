package cn.weiyisoft.platform.domain.cache.service;


import cn.weiyisoft.platform.base.config.SystemConfig;
import cn.weiyisoft.platform.base.constant.RedisConst;
import cn.weiyisoft.platform.base.constant.SmsTemplate;
import cn.weiyisoft.platform.base.core.result.ResultCode;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.domain.cache.dao.RedisRepository;
import cn.weiyisoft.platform.domain.sys.dto.UserSession;
import cn.weiyisoft.platform.domain.sys.entity.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import java.util.UUID;

/**
 * Created by LAI on 2017/9/14.
 */
@Slf4j
@Service
public class RedisService {
    // 一月时间过期
    public static final long TOKEN_EXPIRE = 30 * 24 * 60 * 60;

    public enum OrderType{
        SKU_SN("KS", "规格唯一编号"),
        SPU_SN("PS", "商品唯一编号"),
        PRODUCT_PLAN_SN("PP", "生产计划单号"),
        PURCHASE_ORDER_SN("PO", "采购单号"),
        SALES_ORDER_SN("SO", "销售单号"),
        INBOUND_ORDER_SN("IO", "入库单号"),
        OUTBOUND_ORDER_SN("OO", "出库单号"),
        INVENTORY_ORDER_SN("PD", "盘点单号"),
        RECHARGE_ORDER_SN("RO", "充值单号"),
        SALSE_REJECT_ORDER_SN("XT", "销售退货单"),
        purchase_reject_ORDER_SN("CT", "采购退货单"),
        QUOTATION_ORDER_SN("BJ","报价单"),
        INQUIRY_ORDER_SN("XP", "询盘"),
        CLEARANCE_OF_GOODS_ORDER_SN("BG", "报关"),
        QUALITY_ORDER_SN("XL", "质量"),
        XH_CONTRACT_ORDER_SN("XH", "销售合同"),
        CH_CONTRACT_ORDER_SN("CH", "采购合同"),
        SUPPLIER_ORDER_SN("GYS", "供应商"),
        CUSTOMER_ORDER_SN("KH", "客户");
        ;

        private String code;


        private String label;

        OrderType(String code, String label) {
            this.code = code;
            this.label = label;
        }

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public String getLabel() {
            return label;
        }

        public void setLabel(String label) {
            this.label = label;
        }
    }


    private static String systemName = "vee_erp";

    // 租户号:OD:yyyyMMdd:订单类型
    public static String ORDER_NO_KEY_FORMAT = systemName + ":%d:%s:%s";

    // 5分钟验证码失效
    public static final long CODE_EXPIRE = 5 * 60;



    @Lazy
    @Autowired
    private SystemConfig systemConfig;

    @Autowired
    private RedisRepository redisRepository;


    /**
     * 设置后台用户登陆信息到redis中
     *
     * @param user
     * @param token
     * @return
     */
    public String createAndSetUserToken(User user, String token) {

        UserSession userSession = UserSession.convertFrom(user);
        this.redisRepository.set(String.format(RedisConst.TOKEN_KEY_FORMAT, systemConfig.getName(), token), userSession, systemConfig.getTokenExpire().longValue());

        return token;
    }


    /**
     * 获取后台用户登陆信息
     *
     * @param token
     * @return
     */
    public UserSession checkAndGetUser(String token) {

        UserSession userSession = redisRepository.get(String.format(RedisConst.TOKEN_KEY_FORMAT, systemConfig.getName(), token));

        if (Objects.isNull(userSession)) {
            throw new BusException(ResultCode.BUS_TOKEN_INVALID, "登陆过期，请重新登陆");
        }
        return userSession;

    }


    /**
     * 清除缓存
     *
     * @param pattern 格式：platform:cachevalue:*
     */
    public void evict(String pattern) {
        if (!pattern.startsWith(systemConfig.getName())) {
            pattern = String.join(":", systemConfig.getName(), pattern);
        }

        if (!pattern.endsWith(":*")) {
            pattern = String.join(":", pattern, "*");
        }
        this.redisRepository.removePattern(pattern);
    }


    /**
     * 设置短信验证码
     *
     * @param mobile
     * @param smsCode
     * @param smsTplType
     */
    public void setSmsCode(String mobile, String smsCode, SmsTemplate smsTplType) {
        String key = String.format(RedisConst.SMS_KEY_FORMAT, systemConfig.getName(), mobile, smsTplType.name());
        // 累加1分钟内，以及1小时内发送短信的次数
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("YYYYMMddHHmm");
        String minute = formatter.format(now);

        String hour = DateTimeFormatter.ofPattern("YYYYMMddHH").format(now);

        String tenMinuteKey = String.join("_", key, minute);
        Integer tenMinuteCount = redisRepository.get(tenMinuteKey);

        String oneHourKey = String.join("_", key, hour);
        Integer onHourCount = redisRepository.get(oneHourKey);

        if ((Objects.nonNull(tenMinuteCount) && tenMinuteCount > 30) || (Objects.nonNull(onHourCount) && onHourCount > 200)) {
            throw new BusException("请不要频繁发送短信");
        }

        redisRepository.set(key, smsCode, 300L);
        redisRepository.incr(tenMinuteKey, 1L, 65L);
        redisRepository.incr(oneHourKey, 1L, 3600L);
    }

    /**
     * 获取短信验证码
     *
     * @param mobile
     * @param smsTplType
     * @return
     */
    public String getSmsCode(String mobile, SmsTemplate smsTplType) {

        return this.redisRepository.get(String.format(RedisConst.SMS_KEY_FORMAT, systemConfig.getName(), mobile, smsTplType.name()));
    }


    public void setEmailVerificationCode(String email, String code) {
        redisRepository.set(email, code, 24*60*60L);
    }

    /**
     * 获取email验证码
     *
     * @param email
     * @return
     */
    public String getEmailVerificationCode(String email) {

        return this.redisRepository.get(email);
    }

    /**
     * 创建唯一流水号
     *
     * @param tenantId
     * @param orderType
     * @return
     */
    public String genOrderNo(Long tenantId, OrderType orderType) {

        String currentDate = DateTimeFormatter.ofPattern("yyyyMMdd").format(LocalDateTime.now());

        String key = String.format(ORDER_NO_KEY_FORMAT, tenantId, orderType.getCode(),  currentDate);

        long num = this.redisRepository.incr(key, 1L, 24 * 60 * 60L);
        return String.format("%s%05d%s%03d", orderType.getCode(), tenantId, currentDate, num);

    }

    /**
     * 创建唯一流水号
     *
     * @param tenantId
     * @param orderType
     * @return
     */
    public String genOrderNo(Long tenantId, String orderType) {

        String currentDate = DateTimeFormatter.ofPattern("yyyyMMdd").format(LocalDateTime.now());

        String key = String.format(ORDER_NO_KEY_FORMAT, tenantId, orderType,  currentDate);

        long num = this.redisRepository.incr(key, 1L, 24 * 60 * 60L);
        return String.format("%s%05d%s%03d", orderType, tenantId, currentDate, num);

    }


    /**
     *  设置验证码到缓存中，用于登陆时进行校验
     *
     * @param uuid 唯一标识
     * @param code 验证码
     */
    public void setValidateCode(String uuid, String code) {
        this.redisRepository.set(String.format(RedisConst.VALIDATE_CODE_KEY_FORMAT, uuid), code, CODE_EXPIRE);
    }


    /**
     *  获取验证码
     *
     * @param uuid 唯一标识
     */
    public String getValidateCode(String uuid) {
        return this.redisRepository.get(String.format(RedisConst.VALIDATE_CODE_KEY_FORMAT, uuid));
    }


    /**
     * 后台用户退出
     *
     * @param token
     */
    public void logout(String token) {
        this.redisRepository.remove(String.format(RedisConst.TOKEN_KEY_FORMAT, systemConfig.getName(), token));
    }


    /**
     * 根据前台会员提供的token获取会员信息
     *
     * @param token
     * @return
     */
    public <T> T checkAndGetMember(String token) {
        T memberSessionDto = redisRepository.get(String.format(RedisConst.TOKEN_KEY_FORMAT, systemConfig.getName(), token));

        if (Objects.isNull(memberSessionDto)) {
            throw new BusException(ResultCode.BUS_TOKEN_INVALID, "登陆过期，请重新登陆");
        }
        return memberSessionDto;
    }


    /**
     * 前台会员登陆成功后，信息放到缓存中，并返回token，后续接口请求均带上token
     *
     * @param memberSession
     * @return
     */
    public <T> String createAndSetMemberToken(T memberSession) {

        String token = UUID.randomUUID().toString().replaceAll("-", "");
        this.redisRepository.set(String.format(RedisConst.TOKEN_KEY_FORMAT, systemConfig.getName(), token), memberSession, systemConfig.getTokenExpire().longValue());

        return token;
    }

    public String createAndSetUserToken(User user) {

        UserSession userSession = UserSession.convertFrom(user);
        String token = UUID.randomUUID().toString().replaceAll("-", "");
        String tokenStr = String.format(RedisConst.TOKEN_KEY_FORMAT, systemConfig.getName(), token);

        this.redisRepository.set(tokenStr, userSession, TOKEN_EXPIRE);

        // 保存 用户, token之间的关联, 有助于批量删除此用户的多个token
        String userTokenStr = getUserTokenMapKeyFormat(user.getUserName());
        this.redisRepository.add(userTokenStr, token);

        return token;
    }

    private String getUserTokenMapKeyFormat(String username) {
        return String.format(RedisConst.USER_TOKEN_KEY_FORMAT, username);
    }


    /**
     * 刷新缓存
     *
     * @param token
     */
    public void refreshToken(String token) {
        this.redisRepository.expire(String.format(RedisConst.TOKEN_KEY_FORMAT, systemConfig.getName(), token), (long) systemConfig.getTokenExpire());

    }


}
