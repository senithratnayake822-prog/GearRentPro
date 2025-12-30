package gear_rent_pro.layred.ijse.edu.entity;

import java.math.BigDecimal;

public class EquipmentEntity {
     private Integer equipmentId;
    private Integer categoryId;
    private Integer branchId;
    private String brand;
    private String model;
    private Integer purchaseYear;
    private BigDecimal dailyBasePrice;
    private BigDecimal securityDepositAmount;
    private String currentStatus; // Available, Reserved, Rented, Under Maintenance
    
    public EquipmentEntity() {}
    
    public EquipmentEntity(Integer equipmentId, Integer categoryId, Integer branchId, String brand, 
                    String model, Integer purchaseYear, BigDecimal dailyBasePrice, 
                    BigDecimal securityDepositAmount, String currentStatus) {
        this.equipmentId = equipmentId;
        this.categoryId = categoryId;
        this.branchId = branchId;
        this.brand = brand;
        this.model = model;
        this.purchaseYear = purchaseYear;
        this.dailyBasePrice = dailyBasePrice;
        this.securityDepositAmount = securityDepositAmount;
        this.currentStatus = currentStatus;
    }
    // Getters
    public Integer getEquipmentId() {
        return equipmentId;
    }

    public Integer getCategoryId() {
        return categoryId;
    }

    public Integer getBranchId() {
        return branchId;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public Integer getPurchaseYear() {
        return purchaseYear;
    }

    public BigDecimal getDailyBasePrice() {
        return dailyBasePrice;
    }

    public BigDecimal getSecurityDepositAmount() {
        return securityDepositAmount;
    }

    public String getCurrentStatus() {
        return currentStatus;
    }

    // Setters
    public void setEquipmentId(Integer equipmentId) {
        this.equipmentId = equipmentId;
    }

    public void setCategoryId(Integer categoryId) {
        this.categoryId = categoryId;
    }

    public void setBranchId(Integer branchId) {
        this.branchId = branchId;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setPurchaseYear(Integer purchaseYear) {
        this.purchaseYear = purchaseYear;
    }

    public void setDailyBasePrice(BigDecimal dailyBasePrice) {
        this.dailyBasePrice = dailyBasePrice;
    }

    public void setSecurityDepositAmount(BigDecimal securityDepositAmount) {
        this.securityDepositAmount = securityDepositAmount;
    }

    public void setCurrentStatus(String currentStatus) {
        this.currentStatus = currentStatus;
    }

    // toString Method
    @Override
    public String toString() {
        return "Equipment{" +
                "equipmentId=" + equipmentId +
                ", categoryId=" + categoryId +
                ", branchId=" + branchId +
                ", brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", purchaseYear=" + purchaseYear +
                ", dailyBasePrice=" + dailyBasePrice +
                ", securityDepositAmount=" + securityDepositAmount +
                ", currentStatus='" + currentStatus + '\'' +
                '}';
    }
}
