package com.ruoyi.smartpart.domain.entity;

import lombok.Data;

@Data
public class Contract {

  private long contractId;
  private long tenantId;
  private long roomId;
  private String contractName;
  private String contractNum;
  private String status;
  private String tenantType;
  private double tenantUnitPrice;
  private double tenantMoney;
  private String tenantMethod;
  private String manageMoneyType;
  private double manageUintPrice;
  private double manageMoney;
  private String manageMethod;
  private double mortgagePay;
  private long mortgageMonth;
  private java.sql.Timestamp overTime;
  private java.sql.Timestamp startTime;
  private String versionNum;
  private double dailyRent;
  private double monthRent;
  private double dailyFee;
  private double monthFee;
  private java.sql.Timestamp dateSign;
  private String createBy;
  private java.sql.Timestamp createTime;
  private String updateBy;
  private java.sql.Timestamp updateTime;
  private String remark;
  private long delFlag;


  public long getContractId() {
    return contractId;
  }

  public void setContractId(long contractId) {
    this.contractId = contractId;
  }


  public long getTenantId() {
    return tenantId;
  }

  public void setTenantId(long tenantId) {
    this.tenantId = tenantId;
  }


  public long getRoomId() {
    return roomId;
  }

  public void setRoomId(long roomId) {
    this.roomId = roomId;
  }


  public String getContractName() {
    return contractName;
  }

  public void setContractName(String contractName) {
    this.contractName = contractName;
  }


  public String getContractNum() {
    return contractNum;
  }

  public void setContractNum(String contractNum) {
    this.contractNum = contractNum;
  }


  public String getStatus() {
    return status;
  }

  public void setStatus(String status) {
    this.status = status;
  }


  public String getTenantType() {
    return tenantType;
  }

  public void setTenantType(String tenantType) {
    this.tenantType = tenantType;
  }


  public double getTenantUnitPrice() {
    return tenantUnitPrice;
  }

  public void setTenantUnitPrice(double tenantUnitPrice) {
    this.tenantUnitPrice = tenantUnitPrice;
  }


  public double getTenantMoney() {
    return tenantMoney;
  }

  public void setTenantMoney(double tenantMoney) {
    this.tenantMoney = tenantMoney;
  }


  public String getTenantMethod() {
    return tenantMethod;
  }

  public void setTenantMethod(String tenantMethod) {
    this.tenantMethod = tenantMethod;
  }


  public String getManageMoneyType() {
    return manageMoneyType;
  }

  public void setManageMoneyType(String manageMoneyType) {
    this.manageMoneyType = manageMoneyType;
  }


  public double getManageUintPrice() {
    return manageUintPrice;
  }

  public void setManageUintPrice(double manageUintPrice) {
    this.manageUintPrice = manageUintPrice;
  }


  public double getManageMoney() {
    return manageMoney;
  }

  public void setManageMoney(double manageMoney) {
    this.manageMoney = manageMoney;
  }


  public String getManageMethod() {
    return manageMethod;
  }

  public void setManageMethod(String manageMethod) {
    this.manageMethod = manageMethod;
  }


  public double getMortgagePay() {
    return mortgagePay;
  }

  public void setMortgagePay(double mortgagePay) {
    this.mortgagePay = mortgagePay;
  }


  public long getMortgageMonth() {
    return mortgageMonth;
  }

  public void setMortgageMonth(long mortgageMonth) {
    this.mortgageMonth = mortgageMonth;
  }


  public java.sql.Timestamp getOverTime() {
    return overTime;
  }

  public void setOverTime(java.sql.Timestamp overTime) {
    this.overTime = overTime;
  }


  public java.sql.Timestamp getStartTime() {
    return startTime;
  }

  public void setStartTime(java.sql.Timestamp startTime) {
    this.startTime = startTime;
  }


  public String getVersionNum() {
    return versionNum;
  }

  public void setVersionNum(String versionNum) {
    this.versionNum = versionNum;
  }


  public double getDailyRent() {
    return dailyRent;
  }

  public void setDailyRent(double dailyRent) {
    this.dailyRent = dailyRent;
  }


  public double getMonthRent() {
    return monthRent;
  }

  public void setMonthRent(double monthRent) {
    this.monthRent = monthRent;
  }


  public double getDailyFee() {
    return dailyFee;
  }

  public void setDailyFee(double dailyFee) {
    this.dailyFee = dailyFee;
  }


  public double getMonthFee() {
    return monthFee;
  }

  public void setMonthFee(double monthFee) {
    this.monthFee = monthFee;
  }


  public java.sql.Timestamp getDateSign() {
    return dateSign;
  }

  public void setDateSign(java.sql.Timestamp dateSign) {
    this.dateSign = dateSign;
  }


  public String getCreateBy() {
    return createBy;
  }

  public void setCreateBy(String createBy) {
    this.createBy = createBy;
  }


  public java.sql.Timestamp getCreateTime() {
    return createTime;
  }

  public void setCreateTime(java.sql.Timestamp createTime) {
    this.createTime = createTime;
  }


  public String getUpdateBy() {
    return updateBy;
  }

  public void setUpdateBy(String updateBy) {
    this.updateBy = updateBy;
  }


  public java.sql.Timestamp getUpdateTime() {
    return updateTime;
  }

  public void setUpdateTime(java.sql.Timestamp updateTime) {
    this.updateTime = updateTime;
  }


  public String getRemark() {
    return remark;
  }

  public void setRemark(String remark) {
    this.remark = remark;
  }


  public long getDelFlag() {
    return delFlag;
  }

  public void setDelFlag(long delFlag) {
    this.delFlag = delFlag;
  }

}
