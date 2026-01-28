package com.ruoyi.smartpart.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.smartpart.domain.query.room.RoomCreate;
import com.ruoyi.smartpart.domain.query.room.RoomQuery;
import com.ruoyi.smartpart.domain.vo.room.RoomListVo;
import com.ruoyi.smartpart.service.RoomService;
import com.ruoyi.smartpart.utils.BaseController;
import com.ruoyi.smartpart.utils.PageDTO;
import com.ruoyi.smartpart.utils.PageParam;
import com.ruoyi.smartpart.utils.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/room")
@Api(tags = "房间相关接口")
public class RoomController extends BaseController {

    @Autowired
    private RoomService roomService;

    @ApiOperation("房间分页列表")
    @GetMapping
    public PageDTO<RoomListVo> getPageList(RoomQuery query, @Validated PageParam pageParam){
        Page<RoomListVo> pageList = roomService.getPageList(query, pageParam);
        return PageDTO.of(pageList, RoomListVo.class);
    }

    @ApiOperation(value = "新增房间",notes = "图片要用数组的形式传回")
    @PostMapping
    public Result<Void> createRoom(@RequestBody RoomCreate create){
        return toResult(roomService.createRoom(create));
    }

}
