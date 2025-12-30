package gear_rent_pro.layred.ijse.edu.dao.custom.impl;

import gear_rent_pro.layred.ijse.edu.dao.custom.ReservationDao;
import gear_rent_pro.layred.ijse.edu.entity.ReservationEntity;
import gear_rent_pro.layred.ijse.edu.util.CrudUtil;
import java.sql.ResultSet;
import java.util.ArrayList;


public class ReservationDaoImpl implements ReservationDao {

    @Override
    public boolean save(ReservationEntity t) throws Exception {
        // reservation_id is AUTO_INCREMENT (0)
        // reservation_date uses CURRENT_TIMESTAMP in SQL, so we can omit it or pass null
        return CrudUtil.executeUpdate("INSERT INTO Reservation (reservation_id, equipment_id, customer_id, branch_id, start_date, end_date, status) VALUES(?,?,?,?,?,?,?)",
                0, 
                t.getEquipmentId(), 
                t.getCustomerId(), 
                t.getBranchId(), 
                t.getStartDate(), 
                t.getEndDate(), 
                t.getStatus());
    }

    @Override
    public boolean update(ReservationEntity t) throws Exception {
        return CrudUtil.executeUpdate("UPDATE Reservation SET equipment_id = ?, customer_id = ?, "
                + "branch_id = ?, start_date = ?, end_date = ?, status = ? "
                + "WHERE reservation_id = ?",
                t.getEquipmentId(), t.getCustomerId(), t.getBranchId(), 
                t.getStartDate(), t.getEndDate(), t.getStatus(), t.getReservationId());
    }

    @Override
    public boolean delete(String id) throws Exception {
        return CrudUtil.executeUpdate("DELETE FROM Reservation WHERE reservation_id = ?", id);
    }

    @Override
    public ReservationEntity search(String id) throws Exception {
        ResultSet rst = CrudUtil.executeQuery("SELECT * FROM Reservation WHERE reservation_id = ?", id);
        
        if (rst.next()) {
            return new ReservationEntity(
                rst.getInt("reservation_id"),
                rst.getString("equipment_id"),
                rst.getInt("customer_id"),
                rst.getInt("branch_id"),
                rst.getString("start_date"), // Assuming String for simplified date handling
                rst.getString("end_date"),
                rst.getString("reservation_date"),
                rst.getString("status")
            );
        }
        return null;
    }

    @Override
    public ArrayList<ReservationEntity> getAll() throws Exception {
        ResultSet rst = CrudUtil.executeQuery("SELECT * FROM Reservation");
        ArrayList<ReservationEntity> reservationEntities = new ArrayList<>();
        
        while (rst.next()) {
            reservationEntities.add(new ReservationEntity(
                rst.getInt("reservation_id"),
                rst.getString("equipment_id"),
                rst.getInt("customer_id"),
                rst.getInt("branch_id"),
                rst.getString("start_date"),
                rst.getString("end_date"),
                rst.getString("reservation_date"),
                rst.getString("status")
            ));
        }
        return reservationEntities;
    }
}
