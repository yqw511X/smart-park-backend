package com.ruoyi.smartpart.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.smartpart.domain.query.room.MyRoomQuery;
import com.ruoyi.smartpart.domain.vo.Contract.ContracPreviewtListVo;
import com.ruoyi.smartpart.domain.vo.room.MyRoomVo;
import com.ruoyi.smartpart.domain.vo.room.TenantInfoVo;
import com.ruoyi.smartpart.service.RoomService;
import com.ruoyi.smartpart.utils.BaseController;
import com.ruoyi.smartpart.utils.PageDTO;
import com.ruoyi.smartpart.utils.PageParam;
import com.ruoyi.smartpart.utils.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 租户端-我的房间
 */
@RestController
@RequestMapping("/tenant/room")
@Api(tags = "租户端-我的房间相关接口")
public class TenantRoomController extends BaseController {

    @Autowired
    private RoomService roomService;

    @ApiOperation("查询已上架的房间列表(我的房间)")
    @GetMapping("/list")
    public PageDTO<MyRoomVo> getMyRoomList(MyRoomQuery query, @Validated PageParam pageParam) {
        Page<MyRoomVo> pageList = roomService.getMyRoomList(query, pageParam);
        return PageDTO.of(pageList, MyRoomVo.class);
    }

    @ApiOperation("取消申请")
    @PutMapping("/cancel/{applicationId}")
    @ApiImplicitParam(name = "applicationId",value = "房间申请记录id")
    public Result<Void> cancelApplication(@PathVariable Long applicationId) {
        return toResult(roomService.cancelApplication(applicationId));
    }

    @ApiOperation("合同详情-待写")
    @PutMapping("/contract/{roomId}")
    @ApiImplicitParam(name = "roomId",value = "房间id")
    public Result<ContracPreviewtListVo> getContractDetail(){
        return new Result<>();
    }
}
