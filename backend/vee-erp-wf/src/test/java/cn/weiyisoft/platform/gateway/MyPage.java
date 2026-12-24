package cn.weiyisoft.platform.gateway;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.assertj.core.util.Lists;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.lang.Nullable;

import java.util.List;
import java.util.function.Function;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class MyPage<T>{
    private static final long serialVersionUID = 867755909294344406L;

    private long totalElements;

    private List<T> content = Lists.newArrayList();


}
