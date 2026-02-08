package com.ruoyi.smartpart.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ruoyi.common.constant.RoomApplicationConstants;
import com.ruoyi.common.constant.RoomConstants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.smartpart.domain.entity.Room;
import com.ruoyi.smartpart.domain.entity.TenantApplication;
import com.ruoyi.smartpart.domain.query.TenantApplication.TenantApplicationSaveQuery;
import com.ruoyi.smartpart.domain.query.TenantApplication.TenantInfoCheckQuery;
import com.ruoyi.smartpart.mapper.RoomMapper;
import com.ruoyi.smartpart.mapper.TenantApplicationMapper;
import com.ruoyi.smartpart.mapping.TenantApplicationMapping;
import com.ruoyi.smartpart.service.TenantApplicationService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * <p>
 * 租户申请表 服务实现类
 * </p>
 *
 * @author 345项目团队
 * @since 2026-01-15
 */
@Service
public class TenantApplicationServiceImpl extends ServiceImpl<TenantApplicationMapper, TenantApplication> implements TenantApplicationService {

    @Autowired
    private RoomMapper roomMapper;

    @Autowired
    private TenantApplicationMapper tenantApplicationMapper;

    @Override
    public Integer submitApplication(TenantApplicationSaveQuery saveQuery) {
        // 1. 校验房间是否存在且已上架
        Room room = roomMapper.selectById(saveQuery.getRoomId());
        if (room == null) {
            throw new ServiceException("房间不存在");
        }
        if (!RoomConstants.SHELVES.equals(room.getStatus())) {
            throw new ServiceException("房间未上架，无法申请");
        }

        // 2. 校验房间是否在租
        if (RoomConstants.RENT.equals(room.getTenantStatus())) {
            throw new ServiceException("房间已在租，无法申请");
        }

        // 3. 校验租户是否已经申请过该房间（且处于待审批状态）
        Long userId = SecurityUtils.getUserId();
        LambdaQueryWrapper<TenantApplication> lqw = new LambdaQueryWrapper<>();
        lqw.eq(TenantApplication::getRoomId, saveQuery.getRoomId());
        lqw.eq(TenantApplication::getTenantId, userId);
        lqw.eq(TenantApplication::getStatus, RoomApplicationConstants.PENDING_APPROVAL);
        if (tenantApplicationMapper.selectCount(lqw) > 0) {
            throw new ServiceException("您已申请过该房间，请耐心等待审批");
        }

        // 4. 保存申请信息
        TenantApplication application = TenantApplicationMapping.INSTANCE.toEntity(saveQuery);
        application.setTenantId(userId);
        application.setApplyTime(LocalDateTime.now());
        application.setStatus(RoomApplicationConstants.PENDING_APPROVAL);
        application.setCreateBy(SecurityUtils.getUsername());
        application.setCreateTime(LocalDateTime.now());

        return tenantApplicationMapper.insert(application);
    }

    @Override
    public void checkLeaseStatus(TenantInfoCheckQuery checkQuery) {
        Long userId = SecurityUtils.getUserId();

        // 1. 校验是否处于【在租】状态
        LambdaQueryWrapper<Room> roomLqw = new LambdaQueryWrapper<>();
        roomLqw.eq(Room::getUserId, userId);
        roomLqw.eq(Room::getTenantStatus, RoomConstants.RENT);
        if (roomMapper.selectCount(roomLqw) > 0) {
            throw new ServiceException("当前您尚有房源处于未退租状态，故暂时无法进行新房屋的租赁事宜");
        }

        // 2. 校验是否处于【未租】状态且有租赁申请（待审批）
        LambdaQueryWrapper<TenantApplication> applyLqw = new LambdaQueryWrapper<>();
        applyLqw.eq(TenantApplication::getTenantId, userId);
        applyLqw.eq(TenantApplication::getStatus, RoomApplicationConstants.PENDING_APPROVAL);
        if (tenantApplicationMapper.selectCount(applyLqw) > 0) {
            throw new ServiceException("当前您尚有房源处于申请租赁状态，故暂时无法进行新房屋的租赁事宜");
        }
    }
}
