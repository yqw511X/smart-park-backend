package com.ruoyi.smartpart.service;

import com.ruoyi.smartpart.domain.entity.Bill;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.smartpart.domain.query.Bill.BillInsertQuery;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 345项目团队
 * @since 2026-01-15
 */
public interface BillService extends IService<Bill> {

    int insert(BillInsertQuery billInsertQuery);
}
