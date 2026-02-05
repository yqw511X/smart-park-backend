package com.ruoyi.smartpart.mapping;

import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.TenantBody;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface SysUserMapping {
    SysUserMapping INSTANCE = Mappers.getMapper(SysUserMapping.class);

    TenantBody toPreview(SysUser sysUser);


}
