package cn.weiyisoft.platform.base.core.tkmybatisextend;

import org.apache.ibatis.annotations.SelectProvider;

import java.util.List;

public interface MySelectByIdsMapper<T> {
    @SelectProvider(
            type = MyIdsProvider.class,
            method = "dynamicSQL"
    )
    List<T> selectByIds(List<?> ids);
}
