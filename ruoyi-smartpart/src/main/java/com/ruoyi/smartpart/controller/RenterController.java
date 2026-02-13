package com.ruoyi.smartpart.controller;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.smartpart.domain.query.TenantApplication.TenantApplicationQuery;
import com.ruoyi.smartpart.service.impl.TenantApplicationServiceImpl;
import com.ruoyi.smartpart.utils.PageParam;
import com.ruoyi.smartpart.utils.Result;
import com.ruoyi.system.domain.renter.RenterAdd;
import com.ruoyi.system.domain.vo.renter.RenterListVo;
import com.ruoyi.system.service.impl.SysUserServiceImpl;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Api(tags = "租户管理")
@RestController
@RequestMapping("/renter")
public class RenterController extends BaseController {


    @Autowired
    private SysUserServiceImpl sysUserService;

    @Autowired
    private TenantApplicationServiceImpl tenantApplicationService;

    @ApiOperation("根据用户名查询所有租户")
    @GetMapping("/all")
    public TableDataInfo<List<RenterListVo>> getRenterList(PageParam pageParam,String username){
        List<RenterListVo> renterListVo = sysUserService.selectList(username);
        List<RenterListVo> renterListVo1List = renterListVo.subList((pageParam.getPageNum() - 1) * pageParam.getPageSize(), Math.min(pageParam.getPageNum() * pageParam.getPageSize(), renterListVo.size()));
        return getDataTable(renterListVo1List,(long) renterListVo.size());
    }

    @PostMapping("/add")
    @ApiOperation("添加租户")
    public Result<Integer> addRenter(@RequestBody RenterAdd renterAdd){
        // 校验确认密码是否与密码一致
        if (!renterAdd.getPassword().equals(renterAdd.getConfirmPassword())){
            return Result.fail("确认密码与密码不一致");
        }
        int i = sysUserService.insertRenter(renterAdd);
        return Result.success(i);
    }

    @PutMapping("/update")
    @ApiOperation("更新租户")
    public Result<Integer> updateRenter(@RequestBody RenterAdd renterAdd, Long userId){
        // 校验确认密码是否与密码一致
        if (!renterAdd.getPassword().equals(renterAdd.getConfirmPassword())){
            return Result.fail("确认密码与密码不一致");
        }
        int i = sysUserService.updateRenter(renterAdd,userId);
        return Result.success(i);
    }

    @GetMapping("/{userId}")
    @ApiOperation("根据ID查询租户(可以在编辑(修改租户)是获取到原来数据)")
    public Result<RenterAdd> getRenterById(@PathVariable Long userId){
        RenterAdd renterAdd = sysUserService.selectById(userId);
        return Result.success(renterAdd);
    }

    @ApiOperation("删除租户(支持批量)")
    @DeleteMapping("/{userIds}")
    public Result<Integer> deleteRenterByIds(@PathVariable Long[] userIds){
        int i = sysUserService.deleteUserByIds(userIds);
        return Result.success(i);
    }

    @ApiOperation("租赁申请审批")
    @PostMapping("/approveRenterStatus")
    public TableDataInfo<List<TenantApplicationQuery>> approveRenterStatus(PageParam pageParam,String name ,String phone,String status){
        List<TenantApplicationQuery> tenantApplicationQueryList = tenantApplicationService.selectTenant(name,phone,status);
        List<TenantApplicationQuery> tenantApplicationQueryList1 = tenantApplicationQueryList.subList((pageParam.getPageNum() - 1) * pageParam.getPageSize(), Math.min(pageParam.getPageNum() * pageParam.getPageSize(), tenantApplicationQueryList.size()));
        return getDataTable(tenantApplicationQueryList1,(long) tenantApplicationQueryList.size());
    }

    @ApiOperation("修改审批状态为通过")
    @PostMapping("/approveRenterPass")
    public Result<Integer> approveRenterPass(Long id){
        int i = tenantApplicationService.updateApprovalStatus(id);
        if (i == 0){
            return Result.fail("修改失败");
        }
        return Result.success(i);
    }

}
