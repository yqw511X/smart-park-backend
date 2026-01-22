package com.ruoyi.smartpart.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.smartpart.domain.entity.Contract;
import com.ruoyi.smartpart.domain.query.ContractQuery;
import com.ruoyi.smartpart.domain.vo.Contract.ContractListVo;
import com.ruoyi.smartpart.mapper.ContractMapper;
import com.ruoyi.smartpart.service.ContractService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.smartpart.utils.PageParam;
import com.ruoyi.system.mapper.SysUserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 合同 服务实现类
 * </p>
 *
 * @author 345项目团队
 * @since 2026-01-15
 */
@Service
public class ContractServiceImpl extends ServiceImpl<ContractMapper, Contract> implements ContractService {

    @Autowired
    private  ContractMapper contractMapper;

    @Autowired
    private SysUserMapper sysUserMapper;


    @Override
    public Page<ContractListVo> getPageLists(PageParam pageParam, ContractQuery contractQuery) {

        // 获取分页对象
        Page<ContractListVo> page=new Page<>(pageParam.getPageNum(),pageParam.getPageSize());

        //获取构造器对象
        QueryWrapper<Contract> qw= Wrappers.query();
        qw.like(StringUtils.isNotEmpty(contractQuery.getContractName()),"contract_name",
                contractQuery.getContractName());
        qw.like(StringUtils.isNotEmpty(contractQuery.getStatus()),"status",
                contractQuery.getStatus());



        qw.like(StringUtils.isNotEmpty(contractQuery.getContractNum()),"contract_num",
                contractQuery.getContractNum());
        String nickName = contractQuery.getNickName();
        if (nickName != null && !nickName.isEmpty()) {
            Long userId = sysUserMapper.selectUserByNickName(nickName).getUserId();

        if(userId!= null){
        qw.eq("tenant_id", userId);
        }
        }
        qw.eq("del_flag", 0);

        return contractMapper.getPageLists(page, qw);



    }



}
