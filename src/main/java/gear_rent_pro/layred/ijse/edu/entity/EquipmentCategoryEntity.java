package gear_rent_pro.layred.ijse.edu.entity;

import java.math.BigDecimal;

public class EquipmentCategoryEntity {
    private Integer categoryId;
    private String name;
    private BigDecimal basePriceFactor;
    private BigDecimal weekendMultiplier;
    private BigDecimal defaultLateFee;
    
    public EquipmentCategoryEntity() {}
    
    public EquipmentCategoryEntity(Integer categoryId, String name, BigDecimal basePriceFactor, 
                            BigDecimal weekendMultiplier, BigDecimal defaultLateFee) {
        this.categoryId = categoryId;
        this.name = name;
        this.basePriceFactor = basePriceFactor;
        this.weekendMultiplier = weekendMultiplier;
        this.defaultLateFee = defaultLateFee;
    }
    // Getters
    public Integer getCategoryId() {
        return categoryId;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getBasePriceFactor() {
        return basePriceFactor;
    }

    public BigDecimal getWeekendMultiplier() {
        return weekendMultiplier;
    }

    public BigDecimal getDefaultLateFee() {
        return defaultLateFee;
    }

    // Setters
    public void setCategoryId(Integer categoryId) {
        this.categoryId = categoryId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBasePriceFactor(BigDecimal basePriceFactor) {
        this.basePriceFactor = basePriceFactor;
    }

    public void setWeekendMultiplier(BigDecimal weekendMultiplier) {
        this.weekendMultiplier = weekendMultiplier;
    }

    public void setDefaultLateFee(BigDecimal defaultLateFee) {
        this.defaultLateFee = defaultLateFee;
    }

    // toString Method
    @Override
    public String toString() {
        return "EquipmentCategoryEntity{" +
                "categoryId=" + categoryId +
                ", name='" + name + '\'' +
                ", basePriceFactor=" + basePriceFactor +
                ", weekendMultiplier=" + weekendMultiplier +
                ", defaultLateFee=" + defaultLateFee +
                '}';
    }
}
