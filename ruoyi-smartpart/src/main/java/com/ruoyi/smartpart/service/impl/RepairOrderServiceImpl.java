package com.ruoyi.smartpart.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.smartpart.domain.create.RepairOrderCreate;
import com.ruoyi.smartpart.domain.entity.*;
import com.ruoyi.smartpart.domain.query.repairorder.RepairOrderMeQuery;
import com.ruoyi.smartpart.domain.query.repairorder.RepairOrderQuery;
import com.ruoyi.smartpart.domain.vo.repairorder.*;
import com.ruoyi.smartpart.mapper.*;
import com.ruoyi.smartpart.service.RepairOrderService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.system.service.impl.SysUserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/**
 * <p>
 * 维修单 服务实现类
 * </p>
 *
 * @author 345项目团队
 * @since 2026-01-15
 */
@Service
public class RepairOrderServiceImpl extends ServiceImpl<RepairOrderMapper, RepairOrder> implements RepairOrderService {

    @Autowired
    private RepairOrderMapper repairOrderMapper;

    @Autowired
    private SysUserServiceImpl sysUserService;

    @Autowired
    private RoomMapper roomMapper;;

    @Autowired
    private BuildingMapper buildingMapper;

    @Autowired
    private FloorMapper floorMapper;

    @Autowired
    private RepairLogMapper repairLogMapper;

    @Override
    public List<RepairOrder> selectList(String repairNum, String status) {
        return repairOrderMapper.selectListRepairOrder(repairNum, status);
    }

    @Override
    public int insertRenterOrder(RepairOrderCreate repairOrder) {

        RepairOrder repairOrderEntity = new RepairOrder();
        repairOrderEntity.setTenantId(SecurityUtils.getUserId());
        repairOrderEntity.setStatus("0");
        repairOrderEntity.setRoomId(repairOrder.getRoomId());
        repairOrderEntity.setRepairOrderId(repairOrder.getRepairOrderId());
        repairOrderEntity.setRepairArea(repairOrder.getRepairArea());
        repairOrderEntity.setRepairTime(repairOrder.getRepairTime());
        repairOrderEntity.setRepairImage(repairOrder.getRepairImage());
        repairOrderEntity.setRepairNum(generatePureNumRepairOrderNum());
        repairOrderEntity.setVisitTime(repairOrder.getVisitTime());
        repairOrderEntity.setContactName(repairOrder.getContactName());
        repairOrderEntity.setContactPhone(repairOrder.getContactPhone());
        int insert = repairOrderMapper.insert(repairOrderEntity);
        RepairLog repairLog = new RepairLog();
        repairLog.setStatus("0");
        repairLog.setRepairOrderId(repairOrderEntity.getRepairOrderId());
        repairLog.setOperationTime(repairOrderEntity.getRepairTime());
        repairLog.setHuman(sysUserService.selectById(repairOrderEntity.getTenantId()).getNickName());
        repairLogMapper.insert(repairLog);
        return insert;
    }

    @Override
    public int updateRepairOrder(Long id, Long repairId) {
        RepairOrder repairOrder = repairOrderMapper.selectById(id);
        if(repairOrder == null){
            return 0;
        }
        repairOrder.setRepairId(repairId);
        repairOrder.setStatus("1");
        RepairLog repairLog = new RepairLog();
        repairLog.setStatus("1");
        repairLog.setRepairOrderId(repairOrder.getRepairOrderId());
        repairLog.setOperationTime(repairOrder.getUpdateTime());
        repairLog.setHuman(sysUserService.selectById(repairOrder.getTenantId()).getNickName());
        repairLog.setRepairName(sysUserService.selectById(repairId).getNickName());
        repairLogMapper.insert(repairLog);
        return repairOrderMapper.updateById(repairOrder);
    }

    @Override
    public int updateRepairOrderStatus(Long id, String status) {
        RepairOrder repairOrder = repairOrderMapper.selectById(id);
        if(repairOrder == null || status.equals("1")){
            return 0;
        }
        if(status.equals("3")){
            if(repairOrder.getStatus().equals("0") || repairOrder.getStatus().equals("1")){
                repairOrder.setStatus(status);
                RepairLog repairLog = new RepairLog();
                repairLog.setStatus(status);
                repairLog.setRepairOrderId(repairOrder.getRepairOrderId());
                repairLog.setOperationTime(repairOrder.getUpdateTime());
                repairLog.setHuman(sysUserService.selectById(repairOrder.getTenantId()).getNickName());
                repairLogMapper.insert(repairLog);
                return repairOrderMapper.updateById(repairOrder);
            }else{
                return 0;
            }
        }
        repairOrder.setStatus(status);
        RepairLog repairLog = new RepairLog();
        repairLog.setStatus(status);
        repairLog.setRepairOrderId(repairOrder.getRepairOrderId());
        repairLog.setOperationTime(repairOrder.getUpdateTime());
        repairLog.setHuman(sysUserService.selectById(repairOrder.getTenantId()).getNickName());
        return repairOrderMapper.updateById(repairOrder);
    }

    @Override
    public int deleteRepairOrderByIds(Long[] repairOrderIds) {
        List<Long> ids = Arrays.asList(repairOrderIds);
        return repairOrderMapper.deleteBatchIds(ids);
    }

    @Override
    public RepairOrderDtlVo getRepairOrderDtlVo(Long repairOrderId) {
        RepairOrder repairOrder = repairOrderMapper.selectById(repairOrderId);
        if(repairOrder == null){
            return null;
        }
        Long roomId = repairOrder.getRoomId();
        Room room = roomMapper.selectById(roomId);
        String roomName = room.getRoomName();
        String parkName = room.getParkName();
        Long buildingId = room.getBuildingId();
        Long floorId = room.getFloorId();
        Building building = buildingMapper.selectById(buildingId);
        String buildingName = building.getBuildingName();
        Floor floor = floorMapper.selectById(floorId);
        String floorName = floor.getFloorName();
        RepairOrderDtlVo repairOrderDtlVo = new RepairOrderDtlVo();
        repairOrderDtlVo.setRepairImage(repairOrder.getRepairImage());
        repairOrderDtlVo.setRemark(repairOrder.getRemark());
        repairOrderDtlVo.setRepairOrderNum(repairOrder.getRepairNum());
        repairOrderDtlVo.setVisitTime(repairOrder.getVisitTime());
        repairOrderDtlVo.setRepairArea(repairOrder.getRepairArea());
        repairOrderDtlVo.setRepairTime(repairOrder.getRepairTime());
        repairOrderDtlVo.setContactPhone(repairOrder.getContactPhone());
        repairOrderDtlVo.setContactName(repairOrder.getContactName());
        repairOrderDtlVo.setTenantName(sysUserService.selectById(repairOrder.getTenantId()).getNickName());
        repairOrderDtlVo.setRoomName(roomName);
        repairOrderDtlVo.setParkName(parkName);
        repairOrderDtlVo.setBuildingName(buildingName);
        repairOrderDtlVo.setFloorName(floorName);
        return repairOrderDtlVo;
    }

    @Override
    public List<RepairLogMeVo> selectRepairList(Long repairOrderId) {
        LambdaQueryWrapper<RepairLog> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(RepairLog::getRepairOrderId, repairOrderId);
        List<RepairLog> repairLogs = repairLogMapper.selectList(wrapper);
        ArrayList<RepairLogMeVo> objects = new ArrayList<>();
        for (RepairLog repairLog : repairLogs) {
            RepairLogMeVo repairLogMeVo = new RepairLogMeVo();
            repairLogMeVo.setStatus(repairLog.getStatus());
            repairLogMeVo.setHuman(repairLog.getHuman());
            repairLogMeVo.setRepairName(repairLog.getRepairName());
            repairLogMeVo.setOperationTime(repairLog.getOperationTime());
            objects.add(repairLogMeVo);
        }
        return objects;
    }

    @Override
    public List<RepairOrderPageVo> selectRepairTenant(RepairOrderQuery repairOrderQuery) {
        LambdaQueryWrapper<RepairOrder> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(RepairOrder::getTenantId, SecurityUtils.getUserId());
        wrapper.like(StringUtils.isNotEmpty(repairOrderQuery.getStatus()), RepairOrder::getStatus, repairOrderQuery.getStatus());
        wrapper.like(StringUtils.isNotEmpty(repairOrderQuery.getRepairNum()), RepairOrder::getRepairNum, repairOrderQuery.getRepairNum());
        List<RepairOrder> repairOrders = repairOrderMapper.selectList(wrapper);
        ArrayList<RepairOrderPageVo> objects = new ArrayList<>();
        for (RepairOrder repairOrder : repairOrders) {
            RepairOrderPageVo repairOrderPageVo = new RepairOrderPageVo();
            repairOrderPageVo.setRepairArea(repairOrder.getRepairArea());
            repairOrderPageVo.setRepairTime(repairOrder.getRepairTime());
            repairOrderPageVo.setStatus(repairOrder.getStatus());
            repairOrderPageVo.setRepairOrderId(repairOrder.getRepairOrderId());
            repairOrderPageVo.setContactName(repairOrder.getContactName());
            repairOrderPageVo.setRepairName(sysUserService.selectById(repairOrder.getRepairId()).getNickName());
            repairOrderPageVo.setContactPhone(repairOrder.getContactPhone());
            objects.add(repairOrderPageVo);
        }
        return objects;
    }

    @Override
    public int updateRepairOrderTenant(RepairOrderCreate repairOrderUpdate, Long repairOrderId) {
        RepairOrder repairOrder = repairOrderMapper.selectById(repairOrderId);
        if(repairOrder == null){
            return 0;
        }
        repairOrder.setRoomId(repairOrderUpdate.getRoomId());
        repairOrder.setRepairTime(repairOrderUpdate.getRepairTime());
        repairOrder.setRepairImage(repairOrderUpdate.getRepairImage());
        repairOrder.setContactName(repairOrderUpdate.getContactName());
        repairOrder.setContactPhone(repairOrderUpdate.getContactPhone());
        repairOrder.setRepairArea(repairOrderUpdate.getRepairArea());
        repairOrder.setRemark(repairOrderUpdate.getRemark());
        repairOrder.setVisitTime(repairOrderUpdate.getVisitTime());

        return repairOrderMapper.updateById(repairOrder);
    }

    @Override
    public RepairOrderReDtlVo getRepairOrderReDtlVo(Long repairOrderId) {
        RepairOrder repairOrder = repairOrderMapper.selectById(repairOrderId);
        if(repairOrder == null){
            return null;
        }
        Long roomId = repairOrder.getRoomId();
        Room room = roomMapper.selectById(roomId);
        String parkName = room.getParkName();
        RepairOrderReDtlVo repairOrderReDtlVo = new RepairOrderReDtlVo();
        repairOrderReDtlVo.setTenantName(sysUserService.selectById(repairOrder.getTenantId()).getNickName());
        repairOrderReDtlVo.setParkName(room.getParkName());
        repairOrderReDtlVo.setRepairNum(repairOrder.getRepairNum());
        repairOrderReDtlVo.setRepairTime(repairOrder.getRepairTime());
        repairOrderReDtlVo.setRepairArea(repairOrder.getRepairArea());
        repairOrderReDtlVo.setStatus(repairOrder.getStatus());
        repairOrderReDtlVo.setContactPhone(repairOrder.getContactPhone());
        return repairOrderReDtlVo;
    }

    @Override
    public RepairOrderMeQuery selectRepairListWorker(Long repairOrderId) {
        RepairOrder repairOrder = repairOrderMapper.selectById(repairOrderId);
        if(repairOrder == null){
            return null;
        }
        Long repairId = repairOrder.getRepairId();
        LocalDateTime createTime = repairOrder.getCreateTime();
        LocalDateTime updateTime = repairOrder.getUpdateTime();

        String nickName = sysUserService.selectById(repairId).getNickName();
        String phone = sysUserService.selectById(repairId).getPhonenumber();

        RepairOrderMeQuery repairOrderMeVo = new RepairOrderMeQuery();
        repairOrderMeVo.setRepairName(nickName);
        repairOrderMeVo.setPhonenumber(phone);
        repairOrderMeVo.setCreateTime(createTime);
        repairOrderMeVo.setUpdateTime(updateTime);

        return repairOrderMeVo;
    }

    public static String generatePureNumRepairOrderNum() {
        // 1. 获取13位时间戳（秒级，保证单号随时间递增）
        long timestamp = System.currentTimeMillis();
        // 2. 生成4位随机数（可调整位数，比如3位/5位）
        int randomNum = ThreadLocalRandom.current().nextInt(1000, 9999); // 4位随机数（1000-9999）
        // 3. 拼接成纯数字单号
        return timestamp + String.valueOf(randomNum);
    }
}
