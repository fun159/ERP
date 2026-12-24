package cn.weiyisoft.platform.base.core.tkmybatisextend;

import org.apache.ibatis.annotations.DeleteProvider;
import tk.mybatis.mapper.annotation.RegisterMapper;

import java.util.List;

@RegisterMapper
public interface LogicalDeleteByIdsMapper<T> {
    @DeleteProvider(
            type = MyIdsProvider.class,
            method = "dynamicSQL"
    )
    int logicalDeleteByIds(List<?> ids);
}
