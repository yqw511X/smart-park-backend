package com.ruoyi.smartpart.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.smartpart.domain.entity.Building;
import com.ruoyi.smartpart.domain.query.BuildingCreate;
import com.ruoyi.smartpart.mapper.BuildingMapper;
import com.ruoyi.smartpart.mapping.BuildingMapping;
import com.ruoyi.smartpart.service.BuildingService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 楼宇表 服务实现类
 * </p>
 *
 * @author 345项目团队
 * @since 2026-01-15
 */
@Service
public class BuildingServiceImpl extends ServiceImpl<BuildingMapper, Building> implements BuildingService {

    @Autowired
    private BuildingMapper buildingMapper;

    @Override
    public Integer addBuilding(BuildingCreate create) {
        //名称唯一性校验
        LambdaQueryWrapper<Building> lqw = Wrappers.lambdaQuery();
        lqw.eq(Building::getBuildingName, create.getBuildingName());
        if(buildingMapper.selectCount(lqw) > 0){
            throw new ServiceException("该楼宇已存在，请勿重复添加！");
        }

        Building entity = BuildingMapping.INSTANCE.toEntity(create);
        //园区暂时写死在后端里面
        entity.setParkName("翻斗花园");
        return buildingMapper.insert(entity);
    }
}
