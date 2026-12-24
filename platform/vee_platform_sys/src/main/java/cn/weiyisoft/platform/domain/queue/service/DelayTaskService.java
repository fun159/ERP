package cn.weiyisoft.platform.domain.queue.service;

import cn.weiyisoft.platform.domain.cache.dao.RedisRepository;
import cn.weiyisoft.platform.domain.queue.dto.DelayTaskDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Set;

/**
 * 延时队列
 *
 */
@Service
public class DelayTaskService {


    private final static String QUEUE_KEY = "%s:delaytask_global";

    @Autowired
    private RedisRepository redisRepository;

    @Value("${system.name}")
    private String sysName;




    /**
     * 把任务加入队列
     *
     * @param timeStamp
     */
    public void product(long timeStamp, DelayTaskDto taskDto) {
        redisRepository.zAdd(String.format(QUEUE_KEY, sysName), taskDto, timeStamp);
    }


    /**
     * 消费已过期任务
     *
     * @return
     */
    public Set<DelayTaskDto> consume() {
        return redisRepository.rangeByScore(String.format(QUEUE_KEY, sysName), 0, System.currentTimeMillis());
    }

    /**
     * 删除任务
     *
     * @param taskDto
     *
     * @return 返回删除成功的个数
     */
    public Long removeTask(DelayTaskDto taskDto) {
        return this.redisRepository.zrem(String.format(QUEUE_KEY, sysName), taskDto);

    }

}
