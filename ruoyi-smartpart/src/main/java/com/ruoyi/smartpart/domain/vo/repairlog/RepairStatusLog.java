package com.ruoyi.smartpart.domain.vo.repairlog;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel
public class RepairStatusLog {

    @ApiModelProperty("人员信息")
    private List<RepairLogProVo> optionList;

    @ApiModelProperty("维修单状态")
    private String finalStatus;
}
