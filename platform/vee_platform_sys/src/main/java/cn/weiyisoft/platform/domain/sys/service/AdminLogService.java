package cn.weiyisoft.platform.domain.sys.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.domain.sys.dao.AdminLogMapper;
import cn.weiyisoft.platform.domain.sys.entity.AdminLog;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
* @author lai
* @date 2019-06-25
*/
@Transactional
@Service
public class AdminLogService extends AbstractService<AdminLog> {
    @Autowired
    private AdminLogMapper adminLogMapper;

}