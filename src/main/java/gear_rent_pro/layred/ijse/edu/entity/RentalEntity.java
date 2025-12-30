package gear_rent_pro.layred.ijse.edu.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

public class RentalEntity {
    private Integer rentalId;
    private Integer equipmentId;
    private Integer customerId;
    private Integer branchId;
    private LocalDate startDate;
    private LocalDate expectedEndDate;
    private LocalDate actualReturnDate;
    private BigDecimal calculatedRentalAmount;
    private BigDecimal securityDeposit;
    private BigDecimal membershipDiscount;
    private BigDecimal longRentalDiscount;
    private BigDecimal finalPayableAmount;
    private String paymentStatus; // Paid, Partially Paid, Unpaid
    private String rentalStatus; // Active, Returned, Overdue, Cancelled
    
    public RentalEntity() {}

    public RentalEntity(Integer rentalId, Integer equipmentId, Integer customerId, Integer branchId, 
              LocalDate startDate, LocalDate expectedEndDate, BigDecimal calculatedRentalAmount, 
              BigDecimal securityDeposit, BigDecimal membershipDiscount, BigDecimal longRentalDiscount, 
              BigDecimal finalPayableAmount, String paymentStatus, String rentalStatus) {
    this.rentalId = rentalId;
    this.equipmentId = equipmentId;
    this.customerId = customerId;
    this.branchId = branchId;
    this.startDate = startDate;
    this.expectedEndDate = expectedEndDate;
    this.calculatedRentalAmount = calculatedRentalAmount;
    this.securityDeposit = securityDeposit;
    this.membershipDiscount = membershipDiscount;
    this.longRentalDiscount = longRentalDiscount;
    this.finalPayableAmount = finalPayableAmount;
    this.paymentStatus = paymentStatus;
    this.rentalStatus = rentalStatus;
}

// Getters
    public Integer getRentalId() { return rentalId; }
    public Integer getEquipmentId() { return equipmentId; }
    public Integer getCustomerId() { return customerId; }
    public Integer getBranchId() { return branchId; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getExpectedEndDate() { return expectedEndDate; }
    public LocalDate getActualReturnDate() { return actualReturnDate; }
    public BigDecimal getCalculatedRentalAmount() { return calculatedRentalAmount; }
    public BigDecimal getSecurityDeposit() { return securityDeposit; }
    public BigDecimal getMembershipDiscount() { return membershipDiscount; }
    public BigDecimal getLongRentalDiscount() { return longRentalDiscount; }
    public BigDecimal getFinalPayableAmount() { return finalPayableAmount; }
    public String getPaymentStatus() { return paymentStatus; }
    public String getRentalStatus() { return rentalStatus; }

    // Setters
    public void setRentalId(Integer rentalId) { this.rentalId = rentalId; }
    public void setEquipmentId(Integer equipmentId) { this.equipmentId = equipmentId; }
    public void setCustomerId(Integer customerId) { this.customerId = customerId; }
    public void setBranchId(Integer branchId) { this.branchId = branchId; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public void setExpectedEndDate(LocalDate expectedEndDate) { this.expectedEndDate = expectedEndDate; }
    public void setActualReturnDate(LocalDate actualReturnDate) { this.actualReturnDate = actualReturnDate; }
    public void setCalculatedRentalAmount(BigDecimal calculatedRentalAmount) { this.calculatedRentalAmount = calculatedRentalAmount; }
    public void setSecurityDeposit(BigDecimal securityDeposit) { this.securityDeposit = securityDeposit; }
    public void setMembershipDiscount(BigDecimal membershipDiscount) { this.membershipDiscount = membershipDiscount; }
    public void setLongRentalDiscount(BigDecimal longRentalDiscount) { this.longRentalDiscount = longRentalDiscount; }
    public void setFinalPayableAmount(BigDecimal finalPayableAmount) { this.finalPayableAmount = finalPayableAmount; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }
    public void setRentalStatus(String rentalStatus) { this.rentalStatus = rentalStatus; }

    // toString Method
    @Override
    public String toString() {
        return "Rental{" +
                "rentalId=" + rentalId +
                ", equipmentId=" + equipmentId +
                ", customerId=" + customerId +
                ", branchId=" + branchId +
                ", startDate=" + startDate +
                ", expectedEndDate=" + expectedEndDate +
                ", actualReturnDate=" + actualReturnDate +
                ", calculatedRentalAmount=" + calculatedRentalAmount +
                ", securityDeposit=" + securityDeposit +
                ", membershipDiscount=" + membershipDiscount +
                ", longRentalDiscount=" + longRentalDiscount +
                ", finalPayableAmount=" + finalPayableAmount +
                ", paymentStatus='" + paymentStatus + '\'' +
                ", rentalStatus='" + rentalStatus + '\'' +
                '}';
    }
}
