package cn.weiyisoft.platform.base.core;


import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.exceptions.TooManyResultsException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import tk.mybatis.mapper.entity.Condition;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.util.List;

/**
 * 基于通用MyBatis Mapper插件的Service接口的实现
 */
@Slf4j
public abstract class AbstractService<T> implements Service<T> {

    @Autowired
    protected CommonMapper<T> commonMapper;

    private Class<T> modelClass;    // 当前泛型真实类型的Class

    public AbstractService() {
        ParameterizedType pt = (ParameterizedType) this.getClass().getGenericSuperclass();
        modelClass = (Class<T>) pt.getActualTypeArguments()[0];
    }

    @Override
    public int save(T model) {
        return commonMapper.insertSelective(model);
    }

    @Override
    public void save(List<T> models) {
        commonMapper.insertList(models);
    }

    @Override
    public void deleteById(Long id) {
        commonMapper.deleteByPrimaryKey(id);
    }

    @Override
    public void deleteByIds(List<Long> ids) {
        commonMapper.deleteByIds(ids);
    }

    @Override
    public int update(T model) {
        return commonMapper.updateByPrimaryKeySelective(model);
    }

    @Override
    public void forceUpdate(T model) {
        commonMapper.updateByPrimaryKey(model);
    }

    @Transactional(readOnly = true)
    @Override
    public T findById(Long id) {
        return commonMapper.selectByPrimaryKey(id);
    }

    @Transactional(readOnly = true)
    @Override
    public T findBy(String fieldName, Object value) throws TooManyResultsException {
        try {
            T model = modelClass.newInstance();
            Field field = modelClass.getDeclaredField(fieldName);
            field.setAccessible(true);
            field.set(model, value);
            return commonMapper.selectOne(model);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }


    @Transactional(readOnly = true)
    @Override
    public List<T> findListBy(String fieldName, Object value)  {
        try {
            T model = modelClass.newInstance();
            Field field = modelClass.getDeclaredField(fieldName);
            field.setAccessible(true);
            field.set(model, value);
            return commonMapper.select(model);
        } catch (InstantiationException | IllegalAccessException | NoSuchFieldException e) {
            log.error("执行数据库查询错误>>", e);
            throw new BusException("执行数据库查询错误");
        }

    }

    @Transactional(readOnly = true)
    @Override
    public List<T> findByIds(List<Long> ids) {
        return commonMapper.selectByIds(ids);
    }

    @Transactional(readOnly = true)
    @Override
    public List<T> findByCondition(Condition condition) {
        return commonMapper.selectByCondition(condition);
    }

    @Transactional(readOnly = true)
    @Override
    public List<T> findAll() {
        return commonMapper.selectAll();
    }


    //根据条件查找返回单个实体
    @Transactional(readOnly = true)
    @Override
    public T fineOneByCondition(Condition condition) {
         List<T>  list =  commonMapper.selectByCondition(condition);
         T detail = null;

         if(!list.isEmpty()){
             detail = list.get(0);
         }

         return detail;
    }


    @Override
    @Transactional(readOnly = true)
    public  List<T> findByExample(T example){
        return this.commonMapper.select(example);

    };

    @Override
    public  int logicalDeleteByIds(List<Long> ids){
        return this.commonMapper.logicalDeleteByIds( ids);
    };

    @Override
    public int logicalDeleteById(Long id){
        return this.commonMapper.logicalDeleteById(id);

    }
}
