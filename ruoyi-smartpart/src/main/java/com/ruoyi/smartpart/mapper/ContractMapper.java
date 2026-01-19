package com.ruoyi.smartpart.mapper;

<<<<<<< HEAD
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.smartpart.domain.entity.Contract;
import com.ruoyi.smartpart.domain.vo.Contract.ContractListVo;
import org.apache.ibatis.annotations.Param;
=======
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.smartpart.domain.entity.Contract;
>>>>>>> origin/main

/**
 * <p>
 * 合同 Mapper 接口
 * </p>
 *
 * @author 345项目团队
 * @since 2026-01-15
 */
public interface ContractMapper extends BaseMapper<Contract> {

<<<<<<< HEAD
    Page<ContractListVo> getPageList(@Param("page")Page<ContractListVo> page,
                                     @Param(Constants.WRAPPER) Wrapper<Contract> wrapper);



=======
>>>>>>> origin/main
}
