package cn.weiyisoft.platform.domain.cache.dao;

import com.google.common.collect.Lists;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.*;
import org.springframework.data.redis.support.atomic.RedisAtomicLong;
import org.springframework.stereotype.Repository;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;


@Repository
@Slf4j
public class RedisRepository {


    @Autowired
    private RedisTemplate redisTemplate;

    /**
     * 写入缓存
     * @param key
     * @param value
     * @return
     */
    public boolean set(final String key, Object value) {
        boolean result = false;
        try {
            ValueOperations<Serializable, Object> operations = redisTemplate.opsForValue();
            operations.set(key, value);
            result = true;
        } catch (Exception e) {
            log.error("缓存写入失败:", e);
        }
        return result;
    }
    /**
     * 写入缓存设置时效时间
     * @param key
     * @param value
     * @return
     */
    public boolean set(final String key, Object value, Long expireTime) {
        boolean result = false;
        try {
            ValueOperations operations = redisTemplate.opsForValue();
            operations.set(key, value);
            redisTemplate.expire(key, expireTime, TimeUnit.SECONDS);
            result = true;
        } catch (Exception e) {
            log.error("缓存写入失败:", e);
        }
        return result;
    }
    /**
     * 批量删除对应的value
     * @param keys
     */
    public void remove(final String... keys) {
        for (String key : keys) {
            remove(key);
        }
    }

    /**
     * 批量删除key
     * @param pattern
     */
    public void removePattern(final String pattern) {
        Set keys = redisTemplate.keys(pattern);
        if (keys.size() > 0)
            redisTemplate.delete(keys);
    }


    /**
     * 批量删除key
     * @param pattern
     */
    public void getPattern(final String pattern) {
        Set<Serializable> keys = redisTemplate.keys(pattern);
        if (keys.size() > 0)
            redisTemplate.delete(keys);
    }
    /**
     * 删除对应的value
     * @param key
     */
    public void remove(final String key) {
        if (exists(key)) {
            redisTemplate.delete(key);
        }
    }
    /**
     * 判断缓存中是否有对应的value
     * @param key
     * @return
     */
    public boolean exists(final String key) {
        return redisTemplate.hasKey(key);
    }
    /**
     * 读取缓存
     * @param key
     * @return
     */
    public <T> T get(final String key) {
        T result = null;
        ValueOperations<Serializable, Object> operations = redisTemplate.opsForValue();
        result = (T) operations.get(key);
        return result;
    }
    /**
     * 哈希 添加
     * @param key
     * @param hashKey
     * @param value
     */
    public void hmSet(String key, Object hashKey, Object value){
        HashOperations<String, Object, Object> hash = redisTemplate.opsForHash();
        hash.put(key,hashKey,value);
    }

    /**
     * 哈希获取数据
     * @param key
     * @param hashKey
     * @return
     */
    public <T> T hmGet(String key, Object hashKey){
        HashOperations<String, Object, Object> hash = redisTemplate.opsForHash();
        return (T) hash.get(key,hashKey);
    }

    /**
     * 列表添加
     * @param k
     * @param v
     */
    public void lPush(String k,Object v){
        ListOperations<String, Object> list = redisTemplate.opsForList();
        list.rightPush(k,v);
    }

    /**
     * 列表获取
     * @param k
     * @param l
     * @param l1
     * @return
     */
    public List<Object> lRange(String k, long l, long l1){
        ListOperations<String, Object> list = redisTemplate.opsForList();
        return list.range(k,l,l1);
    }

    /**
     * 集合中添加元素
     * @param key
     * @param value
     */
    public void add(String key,Object value){
        SetOperations<String, Object> set = redisTemplate.opsForSet();
        set.add(key,value);
    }

    /**
     * 集合减元素
     * @param key
     * @param value
     */
    public void reduce(String key,Object value){
        SetOperations<String, Object> set = redisTemplate.opsForSet();
        set.remove(key,value);
    }

    /**
     * 获取集合
     * @param key
     */
    public Set getSet(String key){
        Set<Object> s;
        SetOperations<String, Object> set = redisTemplate.opsForSet();
        s = set.members(key);
        return s;
    }

    /**
     * 元素是否在集合中
     * @param key
     * @param value
     */
    public boolean isMember(String key,Object value){
        SetOperations<String, Object> set = redisTemplate.opsForSet();
        return set.isMember(key, value);
    }



    /**
     * 集合获取
     * @param key
     * @return
     */
    public Set<Object> setMembers(String key){
        SetOperations<String, Object> set = redisTemplate.opsForSet();
        return set.members(key);
    }

    /**
     * 有序集合添加
     *
     * @param key
     * @param value
     * @param score
     */
    public <T> void zAdd(String key, T value, double score) {
        ZSetOperations<String, Object> zset = redisTemplate.opsForZSet();
        zset.add(key, value, score);
    }

    /**
     * 返回排名，没有的话就为null
     *
     * @param key
     * @param value
     * @return
     */
    public <T> Long zRank(String key, T value){
        ZSetOperations<String, Object> zset = redisTemplate.opsForZSet();
        return zset.rank(key,value);
    }

    /**
     * 获取有序集合的成员数
     *
     * @param key
     * @return
     */
    public <T> Long zCard(String key){
        ZSetOperations<String, Object> zset = redisTemplate.opsForZSet();
        return zset.zCard(key);
    }


    /**
     * 为成员添加
     *
     * @param key
     * @return
     */
    public <T> void zIncrBy(String key, T value, double increment){
        ZSetOperations<String, Object> zset = redisTemplate.opsForZSet();
        zset.incrementScore(key, value, increment);
    }

    /**
     * 有序集合获取
     *
     * @param key
     * @param scoreBegin
     * @param scoreEnd
     * @return
     */
    public <T> Set<T> rangeByScore(String key, double scoreBegin, double scoreEnd) {

        ZSetOperations<String, T> zset = redisTemplate.opsForZSet();
        return zset.rangeByScore(key, scoreBegin, scoreEnd);
    }

    /**
     * 有序集合中删除元素
     *
     * @param key
     * @param value
     * @return
     */
    public <T> Long zrem(String key, T value) {

        ZSetOperations<String, T> zset = redisTemplate.opsForZSet();
        return zset.remove(key, value);
    }

    public long generateByKey(String key){
        log.info("---------------------------generate "+key);
        RedisAtomicLong counter = new RedisAtomicLong(key, redisTemplate.getConnectionFactory());
        counter.getAndAdd(1);
        counter.expire(1, TimeUnit.DAYS);
        long x1=counter.longValue();
        log.info("---------------------------generate "+key+"----------value="+x1);
        return  x1;
    }


    public <T> List<T> getByPattern(String pattern) {

        Set<String> keys = this.redisTemplate.keys(pattern);
        log.info(">>>>>{}", new Gson().toJson(keys));


        // mget替换？
        List<T> list = Lists.newArrayList();
        for (String key : keys) {
            T t = this.get(key);
            list.add(t);
        }
//        return list;
        return mget(keys);

    }

    public <T> List<T> mget(final Set<String> keys) {

        return (List<T>) this.redisTemplate.execute((RedisCallback) connection -> {

            List<T> rs = Lists.newArrayList();
            byte[][] ret = new byte[keys.size()][];

            int i = 0;
            for (String key : keys) {
                ret[i] = key.getBytes();
                i++;
            }


            List<byte[]> results = connection.mGet(ret);

            for (byte[] result : results) {
                T deserialize = (T) redisTemplate.getValueSerializer().deserialize(result);

                rs.add(deserialize);
            }


            return rs;
        });
    }

    public <T> T getAndSet(String key, Object val) {
        T result;
        ValueOperations<Serializable, Object> operations = redisTemplate.opsForValue();
        result = (T) operations.getAndSet(key, val);

        return result;

    }

    public Boolean setNx(String key, Object val, Date expiredAt) {
        ValueOperations<Serializable, Object> operations = redisTemplate.opsForValue();
        Boolean flag = operations.setIfAbsent(key, val);
        if (flag) {
            redisTemplate.expireAt(key, expiredAt);
        }
        return flag;
    }

    public boolean setNx(String key, Object val) {
        ValueOperations<Serializable, Object> operations = redisTemplate.opsForValue();
        return operations.setIfAbsent(key, val);
    }

    public Long incr(String key, Long value, Long expireTime) {
        Long result = 0L;
        try {
            ValueOperations<Serializable, Object> operations = redisTemplate.opsForValue();
            result = operations.increment(key, value);
            redisTemplate.expire(key, expireTime, TimeUnit.SECONDS);
        } catch (Exception e) {
            log.error("缓存写入失败:", e);
        }


        return result;
    }


    public Long decrBy(String key, Long value) {
        Long result = 0L;
        try {
            ValueOperations<Serializable, Object> operations = redisTemplate.opsForValue();
            result = operations.decrement(key, value);
        } catch (Exception e) {
            log.error("缓存写入失败:", e);
        }


        return result;
    }

    /**
     * 设置过期时间（秒）
     * @param key
     * @param timeOut
     * @return
     */
    public boolean expire(String key, Long timeOut) {
        ValueOperations<Serializable, Object> operations = redisTemplate.opsForValue();
        return redisTemplate.expire(key, timeOut, TimeUnit.SECONDS);
    }

}
