package gear_rent_pro.layred.ijse.edu.entity;

import java.math.BigDecimal;

public class MembershipConfigEntity {
     private Integer levelId;
    private String levelName; // Regular, Silver, Gold
    private BigDecimal discountPercentage;
    
    public MembershipConfigEntity() {}
    
    public MembershipConfigEntity(Integer levelId, String levelName, BigDecimal discountPercentage) {
        this.levelId = levelId;
        this.levelName = levelName;
        this.discountPercentage = discountPercentage;
    }
    // Getters
    public Integer getLevelId() {
        return levelId;
    }

    public String getLevelName() {
        return levelName;
    }

    public BigDecimal getDiscountPercentage() {
        return discountPercentage;
    }

    // Setters
    public void setLevelId(Integer levelId) {
        this.levelId = levelId;
    }

    public void setLevelName(String levelName) {
        this.levelName = levelName;
    }

    public void setDiscountPercentage(BigDecimal discountPercentage) {
        this.discountPercentage = discountPercentage;
    }

    // toString Method
    @Override
    public String toString() {
        return "MembershipConfig{" +
                "levelId=" + levelId +
                ", levelName='" + levelName + '\'' +
                ", discountPercentage=" + discountPercentage +
                '}';
    }

}
