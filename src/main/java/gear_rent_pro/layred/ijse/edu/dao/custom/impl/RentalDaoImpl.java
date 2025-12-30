package gear_rent_pro.layred.ijse.edu.dao.custom.impl;

import gear_rent_pro.layred.ijse.edu.dao.custom.RentalDao;
import gear_rent_pro.layred.ijse.edu.entity.RentalEntity;
import gear_rent_pro.layred.ijse.edu.util.CrudUtil;
import java.sql.ResultSet;
import java.util.ArrayList;


public class RentalDaoImpl implements RentalDao {

    @Override
    public boolean save(RentalEntity t) throws Exception {
        // rental_id is AUTO_INCREMENT (0)
        // rental_date is TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        String sql = "INSERT INTO Rental (rental_id, equipment_id, customer_id, branch_id, start_date, " +
                     "expected_end_date, calculated_rental_amount, security_deposit, membership_discount, " +
                     "long_rental_discount, final_payable_amount, payment_status, rental_status) " +
                     "VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?)";
        
        return CrudUtil.executeUpdate(sql,
                0, 
                t.getEquipmentId(), 
                t.getCustomerId(), 
                t.getBranchId(), 
                t.getStartDate(), 
                t.getExpectedEndDate(), 
                t.getCalculatedRentalAmount(), 
                t.getSecurityDeposit(), 
                t.getMembershipDiscount(), 
                t.getLongRentalDiscount(), 
                t.getFinalPayableAmount(), 
                t.getPaymentStatus(), 
                t.getRentalStatus());
    }

    @Override
    public boolean update(RentalEntity t) throws Exception {
        String sql = "UPDATE Rental SET equipment_id = ?, customer_id = ?, branch_id = ?, " +
                     "start_date = ?, expected_end_date = ?, calculated_rental_amount = ?, " +
                     "security_deposit = ?, membership_discount = ?, long_rental_discount = ?, " +
                     "final_payable_amount = ?, payment_status = ?, rental_status = ? " +
                     "WHERE rental_id = ?";
        
        return CrudUtil.executeUpdate(sql,
                t.getEquipmentId(), t.getCustomerId(), t.getBranchId(), 
                t.getStartDate(), t.getExpectedEndDate(), t.getCalculatedRentalAmount(), 
                t.getSecurityDeposit(), t.getMembershipDiscount(), t.getLongRentalDiscount(), 
                t.getFinalPayableAmount(), t.getPaymentStatus(), t.getRentalStatus(), 
                t.getRentalId());
    }

    @Override
    public boolean delete(String id) throws Exception {
        return CrudUtil.executeUpdate("DELETE FROM Rental WHERE rental_id = ?", id);
    }

    @Override
    public RentalEntity search(String id) throws Exception {
        ResultSet rst = CrudUtil.executeQuery("SELECT * FROM Rental WHERE rental_id = ?", id);
        
        if (rst.next()) {
            return extractRentalEntity(rst);
        }
        return null;
    }

    @Override
    public ArrayList<RentalEntity> getAll() throws Exception {
        ResultSet rst = CrudUtil.executeQuery("SELECT * FROM Rental");
        ArrayList<RentalEntity> rentalList = new ArrayList<>();
        
        while (rst.next()) {
            rentalList.add(extractRentalEntity(rst));
        }
        return rentalList;
    }

    // Helper method to map ResultSet to Entity
    private RentalEntity extractRentalEntity(ResultSet rst) throws Exception {
        return new RentalEntity(
            rst.getInt("rental_id"),
            rst.getString("equipment_id"),
            rst.getInt("customer_id"),
            rst.getInt("branch_id"),
            rst.getString("start_date"),
            rst.getString("expected_end_date"),
            rst.getString("rental_date"),
            rst.getDouble("calculated_rental_amount"),
            rst.getDouble("security_deposit"),
            rst.getDouble("membership_discount"),
            rst.getDouble("long_rental_discount"),
            rst.getDouble("final_payable_amount"),
            rst.getString("payment_status"),
            rst.getString("rental_status")
        );
    }
}
