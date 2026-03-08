package com.ruoyi.smartpart.mapping;

import com.ruoyi.smartpart.domain.entity.Bill;
import com.ruoyi.smartpart.domain.query.Bill.BillInsertQuery;
import com.ruoyi.smartpart.domain.query.Bill.TenantBillQuery;
import com.ruoyi.smartpart.domain.query.Bill.TenantBillQueryById;
import com.ruoyi.smartpart.domain.vo.Bill.BillDetailVo;
import com.ruoyi.smartpart.domain.vo.workbench.BillStatisticsVo;
import com.ruoyi.smartpart.domain.vo.workbench.WorkbenchOverviewVo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface BillMapping {

    BillMapping INSTANCE = Mappers.getMapper(BillMapping.class);

    Bill toInsert(BillInsertQuery billInsertQuery);

    BillDetailVo toDetail(Bill bill);
    //租户端的查询需求对象
    TenantBillQueryById tenantBillBody(TenantBillQuery tenantBillQuery);

    default WorkbenchOverviewVo toWorkbenchOverview(List<Bill> monthBills) {
        WorkbenchOverviewVo overview = new WorkbenchOverviewVo();

        BillStatisticsVo totalStats = new BillStatisticsVo();
        BillStatisticsVo propertyStats = new BillStatisticsVo();
        BillStatisticsVo rentStats = new BillStatisticsVo();
        BillStatisticsVo utilityStats = new BillStatisticsVo(); // 暂无水电费字段，占位

        for (Bill bill : monthBills) {
            boolean isPaid = "1".equals(bill.getStatus());
            double totalPay = bill.getTotalPay();
            double manageFee = bill.getManageFee() != null ? bill.getManageFee() : 0.0;
            double tenantMoney = bill.getTenantMoney() != null ? bill.getTenantMoney() : 0.0;

            // 本月总应收
            totalStats.setTotal(totalStats.getTotal() + totalPay);
            if (isPaid) {
                totalStats.setPaid(totalStats.getPaid() + totalPay);
            } else {
                totalStats.setUnpaid(totalStats.getUnpaid() + totalPay);
            }

            // 物业费
            propertyStats.setTotal(propertyStats.getTotal() + manageFee);
            if (isPaid) {
                propertyStats.setPaid(propertyStats.getPaid() + manageFee);
            } else {
                propertyStats.setUnpaid(propertyStats.getUnpaid() + manageFee);
            }

            // 租金
            rentStats.setTotal(rentStats.getTotal() + tenantMoney);
            if (isPaid) {
                rentStats.setPaid(rentStats.getPaid() + tenantMoney);
            } else {
                rentStats.setUnpaid(rentStats.getUnpaid() + tenantMoney);
            }
        }

        overview.setTotalBill(totalStats);
        overview.setPropertyBill(propertyStats);
        overview.setRentBill(rentStats);
        overview.setUtilityBill(utilityStats);

        return overview;
    }
}
