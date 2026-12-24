package cn.weiyisoft.platform.domain.wms.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.domain.wms.dao.StorehouseUserMapper;
import cn.weiyisoft.platform.domain.wms.entity.StorehouseUser;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * @description:
 * @author: zhougx
 * @create: 2020-09-15 09:28
 **/
@Slf4j
@Service
@Transactional
public class StorehouseUserService extends AbstractService<StorehouseUser> {

    @Autowired
    private StorehouseUserMapper storehouseUserMapper;

    public void deleteByStorehouseId(Long storehouseId) {
        this.storehouseUserMapper.deleteByStorehouseId(storehouseId);
    }

    public List<Long> getStorehouseUserByStorehouseId(Long storehouseId) {
        return this.storehouseUserMapper.getStorehouseUserByStorehouseId(storehouseId);
    }


}
