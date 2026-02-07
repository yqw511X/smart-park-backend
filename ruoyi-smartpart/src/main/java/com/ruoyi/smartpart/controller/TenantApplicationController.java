package com.ruoyi.smartpart.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.smartpart.domain.query.room.HomeRoomQuery;
import com.ruoyi.smartpart.domain.vo.room.HomeRoomVo;
import com.ruoyi.smartpart.service.RoomService;
import com.ruoyi.smartpart.utils.BaseController;
import com.ruoyi.smartpart.utils.PageDTO;
import com.ruoyi.smartpart.utils.PageParam;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tenant/application")
@Api(tags = "租户端-租房申请相关接口")
public class TenantApplicationController extends BaseController {

    @Autowired
    private RoomService roomService;

    @ApiOperation("查询首页房间列表")
    @GetMapping("/room/list")
    public PageDTO<HomeRoomVo> getHomeRoomList(HomeRoomQuery query, @Validated PageParam pageParam) {
        Page<HomeRoomVo> pageList = roomService.getHomeRoomList(query, pageParam);
        return PageDTO.of(pageList, HomeRoomVo.class);
    }

}
