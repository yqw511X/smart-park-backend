package com.ruoyi.smartpart.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.smartpart.domain.entity.MsUser;
import com.ruoyi.smartpart.domain.vo.repairman.RepairManNameListVo;

import java.util.List;

public interface MsUserService extends IService<MsUser> {
    /**
     * 获取维修工名称列表
     * @return 维修工名称列表
     */
    List<RepairManNameListVo> getRepairManNameList();
}
