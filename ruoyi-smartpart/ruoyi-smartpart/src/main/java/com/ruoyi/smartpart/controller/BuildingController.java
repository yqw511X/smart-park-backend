package com.ruoyi.smartpart.controller;

import com.ruoyi.smartpart.domain.query.BuildingCreate;
import com.ruoyi.smartpart.mapping.BuildingMapping;
import com.ruoyi.smartpart.service.BuildingService;
import com.ruoyi.smartpart.utils.BaseController;
import com.ruoyi.smartpart.utils.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 楼宇表 前端控制器
 * </p>
 *
 * @author 345项目团队
 * @since 2026-01-15
 */
@RestController
@RequestMapping("/building")
@Api(tags = "楼宇相关接口")
public class BuildingController extends BaseController {

    @Autowired
    private BuildingService buildingService;

    @ApiOperation("新增楼宇")
    @PostMapping
    public Result addBuilding(@RequestBody BuildingCreate create){
        return toResult(buildingService.save(BuildingMapping.INSTANCE.toEntity(create)));
    }

}
