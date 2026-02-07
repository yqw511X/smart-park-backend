package com.ruoyi.smartpart.service;

import com.ruoyi.smartpart.domain.entity.TenantApplication;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.smartpart.domain.query.TenantApplication.TenantApplicationSaveQuery;

/**
 * <p>
 * 租户申请表 服务类
 * </p>
 *
 * @author 345项目团队
 * @since 2026-01-15
 */
public interface TenantApplicationService extends IService<TenantApplication> {

    /**
     * 提交租房申请
     * @param saveQuery 申请参数
     * @return 影响行数
     */
    Integer submitApplication(TenantApplicationSaveQuery saveQuery);

}
