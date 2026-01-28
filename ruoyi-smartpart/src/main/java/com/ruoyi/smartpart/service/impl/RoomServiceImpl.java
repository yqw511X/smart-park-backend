package com.ruoyi.smartpart.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.constant.SqlConstants;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.smartpart.domain.entity.Building;
import com.ruoyi.smartpart.domain.entity.Room;
import com.ruoyi.smartpart.domain.query.room.RoomCreate;
import com.ruoyi.smartpart.domain.query.room.RoomQuery;
import com.ruoyi.smartpart.domain.vo.room.RoomListVo;
import com.ruoyi.smartpart.mapper.BuildingMapper;
import com.ruoyi.smartpart.mapper.RoomMapper;
import com.ruoyi.smartpart.mapping.RoomMapping;
import com.ruoyi.smartpart.service.RoomService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.smartpart.utils.PageParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
}
