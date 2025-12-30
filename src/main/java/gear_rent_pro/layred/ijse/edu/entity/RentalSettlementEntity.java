package gear_rent_pro.layred.ijse.edu.entity;

import java.math.BigDecimal;

public class RentalSettlementEntity {
    private Integer settlementId;
    private Integer rentalId;
    private BigDecimal lateFeeCharged;
    private String damageDescription;
    private BigDecimal damageCharge;
    private BigDecimal totalCharges;
    private BigDecimal depositUsed;
    private BigDecimal refundAmount;
    private BigDecimal amountDueByCustomer;
    
    public RentalSettlementEntity() {}

    // Full Parameterized Constructor
    public RentalSettlementEntity(Integer settlementId, Integer rentalId, BigDecimal lateFeeCharged, 
                                  String damageDescription, BigDecimal damageCharge, BigDecimal totalCharges, 
                                  BigDecimal depositUsed, BigDecimal refundAmount, BigDecimal amountDueByCustomer) {
        this.settlementId = settlementId;
        this.rentalId = rentalId;
        this.lateFeeCharged = lateFeeCharged;
        this.damageDescription = damageDescription;
        this.damageCharge = damageCharge;
        this.totalCharges = totalCharges;
        this.depositUsed = depositUsed;
        this.refundAmount = refundAmount;
        this.amountDueByCustomer = amountDueByCustomer;
    }

    // Getters
    public Integer getSettlementId() { return settlementId; }
    public Integer getRentalId() { return rentalId; }
    public BigDecimal getLateFeeCharged() { return lateFeeCharged; }
    public String getDamageDescription() { return damageDescription; }
    public BigDecimal getDamageCharge() { return damageCharge; }
    public BigDecimal getTotalCharges() { return totalCharges; }
    public BigDecimal getDepositUsed() { return depositUsed; }
    public BigDecimal getRefundAmount() { return refundAmount; }
    public BigDecimal getAmountDueByCustomer() { return amountDueByCustomer; }

    // Setters
    public void setSettlementId(Integer settlementId) { this.settlementId = settlementId; }
    public void setRentalId(Integer rentalId) { this.rentalId = rentalId; }
    public void setLateFeeCharged(BigDecimal lateFeeCharged) { this.lateFeeCharged = lateFeeCharged; }
    public void setDamageDescription(String damageDescription) { this.damageDescription = damageDescription; }
    public void setDamageCharge(BigDecimal damageCharge) { this.damageCharge = damageCharge; }
    public void setTotalCharges(BigDecimal totalCharges) { this.totalCharges = totalCharges; }
    public void setDepositUsed(BigDecimal depositUsed) { this.depositUsed = depositUsed; }
    public void setRefundAmount(BigDecimal refundAmount) { this.refundAmount = refundAmount; }
    public void setAmountDueByCustomer(BigDecimal amountDueByCustomer) { this.amountDueByCustomer = amountDueByCustomer; }

    // toString Method
    @Override
    public String toString() {
        return "RentalSettlementEntity{" +
                "settlementId=" + settlementId +
                ", rentalId=" + rentalId +
                ", lateFeeCharged=" + lateFeeCharged +
                ", damageDescription='" + damageDescription + '\'' +
                ", damageCharge=" + damageCharge +
                ", totalCharges=" + totalCharges +
                ", depositUsed=" + depositUsed +
                ", refundAmount=" + refundAmount +
                ", amountDueByCustomer=" + amountDueByCustomer +
                '}';
    }
}
