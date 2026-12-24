package cn.weiyisoft.platform.base.constant;

/**
 * Created by LAI on 2017/9/21.
 */
public interface RedisConst {

    String PROJECT_PREFIX = "vee_erp";


    String TOKEN_KEY_FORMAT =  "%s:token:%s";   // String.join(":", PROJECT_PREFIX, "token:%s");
    String SMS_KEY_FORMAT = "%s:sms:%s:%s";    //String.join(":", PROJECT_PREFIX, "sms:%s");
    String VALIDATE_CODE_KEY_FORMAT = String.join(":", PROJECT_PREFIX, "code:%s");

    String USER_TOKEN_KEY_FORMAT = String.join(":", PROJECT_PREFIX, "user:%s");


}
