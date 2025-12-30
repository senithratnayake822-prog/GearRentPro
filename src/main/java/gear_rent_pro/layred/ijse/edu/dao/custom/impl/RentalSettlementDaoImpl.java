package gear_rent_pro.layred.ijse.edu.dao.custom.impl;

import gear_rent_pro.layred.ijse.edu.dao.custom.RentalSettlementDao;
import gear_rent_pro.layred.ijse.edu.entity.RentalSettlementEntity;
import gear_rent_pro.layred.ijse.edu.util.CrudUtil;

import java.sql.ResultSet;
import java.util.ArrayList;


public class RentalSettlementDaoImpl {
    public class RentalSettlementDaoImpl implements RentalSettlementDao {

    @Override
    public boolean save(RentalSettlementEntity t) throws Exception {
        // settlement_id is AUTO_INCREMENT (0)
        return CrudUtil.executeUpdate("INSERT INTO RentalSettlement VALUES(?,?,?,?,?,?,?,?,?,?)",
                0, 
                t.getRentalId(), 
                t.getActualReturnDate(), 
                t.getLateFeeCharged(), 
                t.getDamageDescription(), 
                t.getDamageCharge(), 
                t.getTotalCharges(), 
                t.getDepositUsed(), 
                t.getRefundAmount(), 
                t.getAmountDueByCustomer());
    }

    @Override
    public boolean update(RentalSettlementEntity t) throws Exception {
        return CrudUtil.executeUpdate("UPDATE RentalSettlement SET actual_return_date = ?, "
                + "late_fee_charged = ?, damage_description = ?, damage_charge = ?, "
                + "total_charges = ?, deposit_used = ?, refund_amount = ?, "
                + "amount_due_by_customer = ? WHERE rental_id = ?",
                t.getActualReturnDate(), t.getLateFeeCharged(), t.getDamageDescription(), 
                t.getDamageCharge(), t.getTotalCharges(), t.getDepositUsed(), 
                t.getRefundAmount(), t.getAmountDueByCustomer(), t.getRentalId());
    }

    @Override
    public boolean delete(String id) throws Exception {
        // Deleting by rental_id as it is the unique link to the transaction
        return CrudUtil.executeUpdate("DELETE FROM RentalSettlement WHERE rental_id = ?", id);
    }

    @Override
    public RentalSettlementEntity search(String id) throws Exception {
        // Searched by rental_id because of the 1:1 relationship
        ResultSet rst = CrudUtil.executeQuery("SELECT * FROM RentalSettlement WHERE rental_id = ?", id);
        
        if (rst.next()) {
            return new RentalSettlementEntity(
                rst.getInt("settlement_id"),
                rst.getInt("rental_id"),
                rst.getString("actual_return_date"),
                rst.getDouble("late_fee_charged"),
                rst.getString("damage_description"),
                rst.getDouble("damage_charge"),
                rst.getDouble("total_charges"),
                rst.getDouble("deposit_used"),
                rst.getDouble("refund_amount"),
                rst.getDouble("amount_due_by_customer")
            );
        }
        return null;
    }

    @Override
    public ArrayList<RentalSettlementEntity> getAll() throws Exception {
        ResultSet rst = CrudUtil.executeQuery("SELECT * FROM RentalSettlement");
        ArrayList<RentalSettlementEntity> settlementList = new ArrayList<>();
        
        while (rst.next()) {
            settlementList.add(new RentalSettlementEntity(
                rst.getInt("settlement_id"),
                rst.getInt("rental_id"),
                rst.getString("actual_return_date"),
                rst.getDouble("late_fee_charged"),
                rst.getString("damage_description"),
                rst.getDouble("damage_charge"),
                rst.getDouble("total_charges"),
                rst.getDouble("deposit_used"),
                rst.getDouble("refund_amount"),
                rst.getDouble("amount_due_by_customer")
            ));
        }
        return settlementList;
    }
}
}
