package com.ruoyi.smartpart.service.impl;

import com.ruoyi.smartpart.domain.entity.RepairLog;
import com.ruoyi.smartpart.domain.vo.repairlog.RepairLogProVo;
import com.ruoyi.smartpart.mapper.RepairLogMapper;
import com.ruoyi.smartpart.service.RepairLogService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author 345项目团队
 * @since 2026-02-09
 */
@Service
public class RepairLogServiceImpl extends ServiceImpl<RepairLogMapper, RepairLog> implements RepairLogService {

    @Autowired
    private RepairLogMapper repairLogMapper;

    @Override
    public List<RepairLogProVo> selectList(Long repairOrderId) {
        return repairLogMapper.selectProList(repairOrderId);
    }
}
