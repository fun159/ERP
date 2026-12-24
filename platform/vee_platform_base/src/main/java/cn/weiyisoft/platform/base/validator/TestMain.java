package cn.weiyisoft.platform.base.validator;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.thread.ThreadUtil;
import cn.hutool.cron.CronUtil;
import cn.hutool.cron.task.Task;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class TestMain {
    public static void main(String[] args) {


        // 多少时间过期
        DateTime expiredTime = DateUtil.offsetMinute(DateUtil.date(), 1);

        // 执行时间cron表达式
        String cron = String.format("%d %d %d %d %d ? %d", expiredTime.second(), expiredTime.minute(), expiredTime.hour(true), expiredTime.dayOfMonth(), expiredTime.month()+1, expiredTime.year());

        log.info(cron);
        // 几分钟后如果未支付，释放库存，取消订单
        CronUtil.schedule(cron, new Task() {
            @Override
            public void execute() {
                log.error(">>>>test");

            }
        });

        ThreadUtil.sleep(1000 * 60 * 2);


    }
}
