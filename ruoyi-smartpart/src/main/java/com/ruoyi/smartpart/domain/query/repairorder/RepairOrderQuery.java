package com.ruoyi.smartpart.domain.query.repairorder;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "维修单查询参数")
public class RepairOrderQuery {

    @ApiModelProperty("维修单号")
    private String repairNum;

    @ApiModelProperty("维修单状态")
    private String status;
}
