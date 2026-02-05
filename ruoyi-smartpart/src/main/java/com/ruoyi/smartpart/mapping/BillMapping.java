package com.ruoyi.smartpart.mapping;

import com.ruoyi.smartpart.domain.entity.Bill;
import com.ruoyi.smartpart.domain.query.Bill.BillInsertQuery;
import com.ruoyi.smartpart.domain.query.Bill.TenantBillQuery;
import com.ruoyi.smartpart.domain.query.Bill.TenantBillQueryById;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface BillMapping {

    BillMapping INSTANCE = Mappers.getMapper(BillMapping.class);

    Bill toInsert(BillInsertQuery billInsertQuery);

    //租户端的查询需求对象
    TenantBillQueryById tenantBillBody(TenantBillQuery tenantBillQuery);
}
