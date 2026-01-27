package com.ruoyi.smartpart.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.smartpart.domain.entity.Contract;
import com.ruoyi.smartpart.domain.query.Contract.ContractInsertQuery;
import com.ruoyi.smartpart.domain.query.Contract.ContractQuery;
import com.ruoyi.smartpart.domain.query.Contract.ContractUpdataQuery;
import com.ruoyi.smartpart.domain.vo.Contract.ContractListVo;
import com.ruoyi.smartpart.service.ContractService;
import com.ruoyi.smartpart.utils.BaseController;
import com.ruoyi.smartpart.utils.PageDTO;
import com.ruoyi.smartpart.utils.PageParam;
import com.ruoyi.smartpart.utils.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 合同 前端控制器
 * </p>
 *
 * @author 345项目团队
 * @since 2026-01-15
 */
@RestController
@RequestMapping("/contract")
@Api(tags = "合同相关接口")
public class ContractController extends BaseController {

    @Autowired
    private ContractService contractService;



    @ApiOperation(value = "分页查询合同信息列表",notes = "ruoyi自带的实现方法")
    @GetMapping("/list")
    public PageDTO<ContractListVo> list(@Validated PageParam pageParam,
                                              ContractQuery contractQuery){


        Page<ContractListVo> page = contractService.getPageLists(pageParam,contractQuery);


        return PageDTO.of(page,ContractListVo.class);

    }

    @PostMapping
    @ApiOperation("新增合同对象")
    public Result<Void> contractInsert(@RequestBody @Validated ContractInsertQuery contractInsertQuery){

        return toResult(contractService.insert(contractInsertQuery));

    }

    @ApiOperation("修改合同对象信息")
    @PutMapping
    public  Result<Void> contractupdataById(@RequestBody @Validated ContractUpdataQuery contractUpdataQuery){

        // 查询合同对象
        Long contractId = contractUpdataQuery.getContractId();
        Contract one = contractService.getOne(new LambdaQueryWrapper<Contract>()
                .eq(Contract::getContractId, contractId).eq(Contract::getDelFlag, 0));



        String status = one.getStatus();

        if (!status.equals("0")){

            return Result.fail("该合同已经签约,无法进行修改操作");
        }

        return  toResult(contractService.updata(contractUpdataQuery));
    }










}
