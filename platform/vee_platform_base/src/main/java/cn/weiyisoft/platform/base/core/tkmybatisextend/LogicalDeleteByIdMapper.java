package cn.weiyisoft.platform.base.core.tkmybatisextend;

import org.apache.ibatis.annotations.DeleteProvider;
import tk.mybatis.mapper.annotation.RegisterMapper;

import java.util.List;

@RegisterMapper
public interface LogicalDeleteByIdMapper<T> {
    @DeleteProvider(
            type = MyIdsProvider.class,
            method = "dynamicSQL"
    )
    int logicalDeleteById(Long id);
}
