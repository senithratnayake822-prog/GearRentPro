package gear_rent_pro.layred.ijse.edu.entity;

import java.time.LocalDate;

public class ReservationEntity {
    private Integer reservationId;
    private Integer equipmentId;
    private Integer customerId;
    private Integer branchId;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status; // Pending, Converted, Cancelled
    
    public ReservationEntity() {}
    
    public ReservationEntity(Integer reservationId, Integer equipmentId, Integer customerId, 
                      Integer branchId, LocalDate startDate, LocalDate endDate, String status) {
        this.reservationId = reservationId;
        this.equipmentId = equipmentId;
        this.customerId = customerId;
        this.branchId = branchId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
    }

    // Getters
    public Integer getReservationId() {
        return reservationId;
    }

    public Integer getEquipmentId() {
        return equipmentId;
    }

    public Integer getCustomerId() {
        return customerId;
    }

    public Integer getBranchId() {
        return branchId;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public String getStatus() {
        return status;
    }

    // Setters
    public void setReservationId(Integer reservationId) {
        this.reservationId = reservationId;
    }

    public void setEquipmentId(Integer equipmentId) {
        this.equipmentId = equipmentId;
    }

    public void setCustomerId(Integer customerId) {
        this.customerId = customerId;
    }

    public void setBranchId(Integer branchId) {
        this.branchId = branchId;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // toString Method
    @Override
    public String toString() {
        return "Reservation{" +
                "reservationId=" + reservationId +
                ", equipmentId=" + equipmentId +
                ", customerId=" + customerId +
                ", branchId=" + branchId +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", status='" + status + '\'' +
                '}';
    }
}
