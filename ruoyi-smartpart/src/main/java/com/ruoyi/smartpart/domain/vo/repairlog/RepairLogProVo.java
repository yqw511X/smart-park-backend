package com.ruoyi.smartpart.domain.vo.repairlog;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@ApiModel("维修进度vo")
public class RepairLogProVo {
    @ApiModelProperty("维修日志状态")
    private String status;

    @ApiModelProperty("操作时间")
    private LocalDateTime operationTime;

    @ApiModelProperty("human")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String human;

}
