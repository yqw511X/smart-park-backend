package com.ruoyi.smartpart.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.constant.SqlConstants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.smartpart.domain.entity.Building;
import com.ruoyi.smartpart.domain.entity.Room;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.smartpart.domain.query.room.*;
import com.ruoyi.smartpart.domain.vo.room.*;
import com.ruoyi.smartpart.mapper.BuildingMapper;
import com.ruoyi.smartpart.mapper.RoomMapper;
import com.ruoyi.smartpart.mapper.RoomRecordMapper;
import com.ruoyi.smartpart.mapping.RoomMapping;
import com.ruoyi.smartpart.service.RoomService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.smartpart.utils.PageParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author 345项目团队
 * @since 2026-01-15
 */
@Service
public class RoomServiceImpl extends ServiceImpl<RoomMapper, Room> implements RoomService {

    @Autowired
    private RoomMapper roomMapper;

    @Autowired
    private BuildingMapper buildingMapper;

    @Autowired
    private RoomRecordMapper roomRecordMapper;

    @Override
    public Page<RoomListVo> getPageList(RoomQuery query, PageParam pageParam) {
        //条件构造器对象
        QueryWrapper<RoomListVo> qw = Wrappers.query();
        qw.eq("r.del_flag", SqlConstants.EXIST);
        qw.like(StringUtils.isNotNull(query.getRoomName()), "r.room_name",
                query.getRoomName());
        qw.like(StringUtils.isNotNull(query.getBuildingName()), "b.building_name",
                query.getBuildingName());
        qw.eq(StringUtils.isNotNull(query.getTenantStatus()), "r.tenant_status",
                query.getTenantStatus());
        qw.orderByDesc("r.create_time");

        //分页构造器对象
        Page<RoomListVo> page = new Page<>(pageParam.getPageNum(),pageParam.getPageSize());

        return roomMapper.getPageList(qw, page);
    }

    @Override
    public Page<MyRoomVo> getMyRoomList(MyRoomQuery query, PageParam pageParam) {
        // 条件构造器
        QueryWrapper<MyRoomVo> qw = Wrappers.query();
        // 只能查询自己的申请记录
        qw.eq("ta.tenant_id", SecurityUtils.getUserId());
        // 只查询已上架的房间
        qw.eq("r.status", "1");

        // 搜索条件
        qw.like(StringUtils.isNotNull(query.getRoomName()), "r.room_name", query.getRoomName());
        qw.like(StringUtils.isNotNull(query.getBuildingName()), "b.building_name", query.getBuildingName());
        qw.like(StringUtils.isNotNull(query.getParkName()), "r.park_name", query.getParkName());

        qw.orderByDesc("ta.apply_time");

        // 分页对象
        Page<MyRoomVo> page = new Page<>(pageParam.getPageNum(), pageParam.getPageSize());

        return roomMapper.getMyRoomList(qw, page);
    }

    @Override
    public Page<RoomByContractListVo> getRoomByContract(PageParam pageParam, RoomQueryByContract roomQueryByContract) {
        // 分页对象
        Page<RoomByContractListVo> page = new Page<>(pageParam.getPageNum(), pageParam.getPageSize());

        // 条件构造器
        QueryWrapper<RoomByContractListVo> qw = Wrappers.query();
        // 搜索条件
        qw.like(StringUtils.isNotNull(roomQueryByContract.getRoomName()), "r.room_name", roomQueryByContract.getRoomName());
        qw.like(StringUtils.isNotNull(roomQueryByContract.getBuildingName()), "b.building_name", roomQueryByContract.getBuildingName());

        return roomMapper.getRoomByContract(page,qw);


    }

    @Override
    public Integer createRoom(RoomCreate create) {
        //根据楼宇id查询所属园区ToDo：校验楼层和楼宇是否一致
        LambdaQueryWrapper<Building> lqw = Wrappers.lambdaQuery();
        lqw.eq(Building::getBuildingId, create.getBuildingId());
        lqw.select(Building::getParkName);
        String parkName = buildingMapper.selectOne(lqw).getParkName();

        //Room实体
        Room newRoom = RoomMapping.INSTANCE.toEntity(create);
        newRoom.setParkName(parkName);

        return roomMapper.insert(newRoom);
    }

    @Override
    public RoomDetailVo getRoomInfo(Long roomId) {
        Room room = roomMapper.selectById(roomId);
        return RoomMapping.INSTANCE.toDetailVo(room);
    }

    @Override
    public Integer updateRoom(RoomUpdateQuery update) {
        // 房间名称唯一性校验
        LambdaQueryWrapper<Room> lqw = Wrappers.lambdaQuery();
        lqw.eq(Room::getRoomName, update.getRoomName());
        lqw.eq(Room::getBuildingId, update.getBuildingId()); // 同一楼宇下名称唯一
        Room exist = roomMapper.selectOne(lqw);

        if (StringUtils.isNotNull(exist) && !Objects.equals(exist.getRoomId(), update.getRoomId())) {
            throw new ServiceException("该楼宇下房间名称‘" + update.getRoomName() + "’已存在！");
        }

        return roomMapper.updateById(RoomMapping.INSTANCE.toEntity(update));
    }

    @Override
    public Integer deleteRoom(List<Long> roomIds) {
        //TODO：删除校验（例如：房间是否正在出租中）、是否要用事务
        return roomMapper.deleteBatchIds(roomIds);
    }

    @Override
    public Integer updateStatus(RoomStatusUpdateQuery query) {
        Room room = new Room();
        room.setRoomId(query.getRoomId());
        room.setStatus(query.getStatus());
        return roomMapper.updateById(room);
    }

    @Override
    public List<RoomRecordVo> getRoomRecordList(Long roomId) {
        //Todo：待审查
        return roomRecordMapper.selectRoomRecordList(roomId);
    }
}
