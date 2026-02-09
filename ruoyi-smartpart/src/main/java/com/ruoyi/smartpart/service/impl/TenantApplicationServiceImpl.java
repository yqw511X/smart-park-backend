package com.ruoyi.smartpart.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ruoyi.common.constant.RoomApplicationConstants;
import com.ruoyi.common.constant.RoomConstants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.smartpart.domain.entity.Building;
import com.ruoyi.smartpart.domain.entity.Floor;
import com.ruoyi.smartpart.domain.entity.Room;
import com.ruoyi.smartpart.domain.entity.TenantApplication;
import com.ruoyi.smartpart.domain.query.TenantApplication.TenantApplicationQuery;
import com.ruoyi.smartpart.domain.query.TenantApplication.TenantApplicationSaveQuery;
import com.ruoyi.smartpart.mapper.BuildingMapper;
import com.ruoyi.smartpart.mapper.FloorMapper;
import com.ruoyi.smartpart.mapper.RoomMapper;
import com.ruoyi.smartpart.mapper.TenantApplicationMapper;
import com.ruoyi.smartpart.service.TenantApplicationService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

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
    private FloorMapper floorMapper;

    @Autowired
    private BuildingMapper buildingMapper;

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
        TenantApplication application = new TenantApplication();
        application.setRoomId(saveQuery.getRoomId());
        application.setTenantId(userId);
        application.setStartTime(saveQuery.getStartTime());
        application.setEndTime(saveQuery.getEndTime());
        application.setApplyTime(LocalDateTime.now());
        application.setStatus(RoomApplicationConstants.PENDING_APPROVAL);
        application.setRemark(saveQuery.getRemark());
        application.setCreateBy(SecurityUtils.getUsername());
        application.setCreateTime(LocalDateTime.now());

        return tenantApplicationMapper.insert(application);
    }

    public List<TenantApplicationQuery> selectTenant(String name, String phone) {
        LambdaQueryWrapper<TenantApplication> lqw = new LambdaQueryWrapper<>();
        lqw.like(StringUtils.isNotEmpty(name), TenantApplication::getApplyName, name);
        lqw.like(StringUtils.isNotEmpty(phone), TenantApplication::getContactPhone, phone);
        List<TenantApplication> tenantApplications = tenantApplicationMapper.selectList(lqw);
        ArrayList<TenantApplicationQuery> objects= new ArrayList<>();
        for (TenantApplication tenantApplication : tenantApplications) {
            Long roomId = tenantApplication.getRoomId();
            Room room = roomMapper.selectById(roomId);
            String parkName = room.getParkName();
            Floor floor = floorMapper.selectById(room.getFloorId());
            String floorName = floor.getFloorName();
            Building building = buildingMapper.selectById(room.getBuildingId());
            String buildingName = building.getBuildingName();
            String status = room.getStatus();
            TenantApplicationQuery tenantApplicationQuery = new TenantApplicationQuery();
                tenantApplicationQuery.setId(tenantApplication.getId());
                tenantApplicationQuery.setTenantName(tenantApplication.getApplyName());
                tenantApplicationQuery.setPhone(tenantApplication.getContactPhone());
                tenantApplicationQuery.setStartTime(tenantApplication.getStartTime());
                tenantApplicationQuery.setEndTime(tenantApplication.getEndTime());
                tenantApplicationQuery.setApprovalStatus(tenantApplication.getStatus());
                tenantApplicationQuery.setParkName(parkName);
                 tenantApplicationQuery.setFloorName(floorName);
                 tenantApplicationQuery.setBuildingName(buildingName);
                 tenantApplicationQuery.setStatus(status);
                objects.add(tenantApplicationQuery);
        }
        return objects;
    }

    public int updateApprovalStatus(Long id) {

                TenantApplication tenantApplication = tenantApplicationMapper.selectById(id);
                tenantApplication.setStatus(RoomApplicationConstants.APPROVED);
                return tenantApplicationMapper.updateById(tenantApplication);
    }
}
