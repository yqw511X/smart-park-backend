package com.ruoyi.smartpart.mapping;

import com.ruoyi.smartpart.domain.entity.Bill;
import com.ruoyi.smartpart.domain.query.Bill.BillInsertQuery;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface BillMapping {

    BillMapping INSTANCE = Mappers.getMapper(BillMapping.class);

    Bill toInsert(BillInsertQuery billInsertQuery);

}
