package com.ruoyi.smartpart.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.smartpart.domain.entity.MsUser;
import com.ruoyi.smartpart.domain.vo.repairman.RepairManNameListVo;
import com.ruoyi.smartpart.utils.PageParam;
import com.ruoyi.system.domain.vo.renter.RenterListVo;

import java.util.List;

public interface MsUserService extends IService<MsUser> {
    /**
     * 获取维修工名称列表
     * @return 维修工名称列表
     */
    List<RepairManNameListVo> getRepairManNameList();

    /**
     * 获取租户列表
     * @param renterName 租户名称
     * @return 租户列表
     */
    Page<RenterListVo> getRenterList(PageParam pageParam, String renterName);
}
