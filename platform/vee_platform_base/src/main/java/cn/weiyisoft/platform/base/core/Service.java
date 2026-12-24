package cn.weiyisoft.platform.base.core;

import org.apache.ibatis.exceptions.TooManyResultsException;
import tk.mybatis.mapper.entity.Condition;

import java.util.List;

/**
 * Service 层 基础接口，其他Service 接口 请继承该接口
 */
public interface Service<T> {
    int save(T model);// 持久化
    void save(List<T> models);// 批量持久化
    void deleteById(Long id);// 通过主鍵刪除
    void deleteByIds(List<Long> ids);// 批量刪除 eg：ids -> “1,2,3,4”
    int update(T model);// 更新
    void forceUpdate(T model);// 更新
    T findById(Long id);// 通过ID查找
    List<T> findByIds(List<Long> ids);//通过多个ID查找//eg：ids -> “1,2,3,4”

    T findBy(String fieldName, Object value) throws TooManyResultsException; //通过Model中某个成员变量名称（非数据表中column的名称）查找,value需符合unique约束
    List<T> findListBy(String fieldName, Object value);
    List<T> findByCondition(Condition condition);// 根据条件查找
    List<T> findAll();// 获取所有
    T fineOneByCondition(Condition condition);//根据条件查找返回单个实体

    List<T> findByExample(T example);

    int logicalDeleteByIds(List<Long> ids);

    int logicalDeleteById(Long id);
}
