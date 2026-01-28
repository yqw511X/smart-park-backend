package com.ruoyi.smartpart.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.smartpart.domain.entity.Room;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.smartpart.domain.query.room.RoomCreate;
import com.ruoyi.smartpart.domain.query.room.RoomQuery;
import com.ruoyi.smartpart.domain.vo.room.RoomListVo;
import com.ruoyi.smartpart.utils.PageParam;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 345项目团队
 * @since 2026-01-15
 */
public interface RoomService extends IService<Room> {
    /**
     * 获取分页列表
     * @param query 查询参数
     * @param pageParam 分页参数
     * @return 分页数据
     */
    Page<RoomListVo> getPageList(RoomQuery query, PageParam pageParam);

    /**
     * 新增房间
     * @param create 房间
     * @return 影响行数
     */
    Integer createRoom(RoomCreate create);
}
