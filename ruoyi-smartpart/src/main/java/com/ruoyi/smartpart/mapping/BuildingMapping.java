package com.ruoyi.smartpart.mapping;

import com.ruoyi.smartpart.domain.entity.Building;
import com.ruoyi.smartpart.domain.query.BuildingCreate;
import com.ruoyi.smartpart.domain.query.BuildingUpdate;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface BuildingMapping {

    BuildingMapping INSTANCE = Mappers.getMapper(BuildingMapping.class);

    //转实体
    Building toEntity(BuildingCreate create);

    //转实体
    Building toEntity(BuildingUpdate update);
}
