package cn.weiyisoft.platform.base.core;

import cn.weiyisoft.platform.base.core.tkmybatisextend.LogicalDeleteByIdMapper;
import cn.weiyisoft.platform.base.core.tkmybatisextend.LogicalDeleteByIdsMapper;
import cn.weiyisoft.platform.base.core.tkmybatisextend.MyDeleteByIdsMapper;
import cn.weiyisoft.platform.base.core.tkmybatisextend.MySelectByIdsMapper;
import tk.mybatis.mapper.common.BaseMapper;
import tk.mybatis.mapper.common.ConditionMapper;
import tk.mybatis.mapper.common.ExampleMapper;
import tk.mybatis.mapper.common.IdsMapper;
import tk.mybatis.mapper.common.special.InsertListMapper;

/**
 * 定制版MyBatis Mapper插件接口，如需其他接口参考官方文档自行添加。
 */
public interface CommonMapper<T>
        extends
        BaseMapper<T>,
        ConditionMapper<T>,
//        IdsMapper<T>,
        InsertListMapper<T>,
        ExampleMapper<T>,
        LogicalDeleteByIdsMapper<T>,
        MyDeleteByIdsMapper<T>,
        MySelectByIdsMapper<T>,
        LogicalDeleteByIdMapper<T>

{
}
