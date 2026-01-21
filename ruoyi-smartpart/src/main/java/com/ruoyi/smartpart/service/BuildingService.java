package com.ruoyi.smartpart.service;

import com.ruoyi.smartpart.domain.entity.Building;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.smartpart.domain.query.BuildingCreate;
import com.ruoyi.smartpart.domain.query.BuildingUpdate;

/**
 * <p>
 * 楼宇表 服务类
 * </p>
 *
 * @author 345项目团队
 * @since 2026-01-15
 */
public interface BuildingService extends IService<Building> {
    /**
     * 新增楼宇
     * @param create 楼宇参数
     * @return 影响行数
     */
    Integer addBuilding(BuildingCreate create);

    /**
     * 修改楼宇
     * @param update 楼宇参数
     * @return 影响行数
     */
    Integer updateBuilding(BuildingUpdate update);
}
