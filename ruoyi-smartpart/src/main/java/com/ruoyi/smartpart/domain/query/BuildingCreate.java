package com.ruoyi.smartpart.domain.query;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@ApiModel("新增楼宇参数")
public class BuildingCreate implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("楼宇名称")
    @NotBlank(message = "楼宇名称不能为空")
    private String buildingName;

    @ApiModelProperty("备注")
    private String remark;

}
