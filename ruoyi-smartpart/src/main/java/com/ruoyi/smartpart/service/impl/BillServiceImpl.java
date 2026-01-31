package com.ruoyi.smartpart.service.impl;

import com.ruoyi.smartpart.domain.entity.Bill;
import com.ruoyi.smartpart.domain.query.Bill.BillInsertQuery;
import com.ruoyi.smartpart.mapper.BillMapper;
import com.ruoyi.smartpart.mapping.BillMapping;
import com.ruoyi.smartpart.service.BillService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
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
public class BillServiceImpl extends ServiceImpl<BillMapper, Bill> implements BillService {

    @Autowired
    private BillMapper billMapper;
    @Override
    public int insert(BillInsertQuery billInsertQuery) {
        Bill insert = BillMapping.INSTANCE.toInsert(billInsertQuery);

        return billMapper.insert(insert);
    }
}
