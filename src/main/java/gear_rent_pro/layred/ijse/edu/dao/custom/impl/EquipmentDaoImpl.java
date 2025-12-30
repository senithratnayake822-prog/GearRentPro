package gear_rent_pro.layred.ijse.edu.dao.custom.impl;


import gear_rent_pro.layred.ijse.edu.dao.custom.EquipmentDao;
import gear_rent_pro.layred.ijse.edu.entity.EquipmentEntity;
import gear_rent_pro.layred.ijse.edu.util.CrudUtil;
import java.sql.ResultSet;
import java.util.ArrayList;



public class EquipmentDaoImpl implements EquipmentDao {

    @Override
    public boolean save(EquipmentEntity t) throws Exception {
        return CrudUtil.executeUpdate("INSERT INTO Equipment VALUES(?,?,?,?,?,?,?,?,?)",
                t.getEquipmentId(), 
                t.getCategoryId(), 
                t.getBranchId(), 
                t.getBrand(), 
                t.getModel(), 
                t.getPurchaseYear(), 
                t.getDailyBasePrice(), 
                t.getSecurityDepositAmount(), 
                t.getCurrentStatus());
    }

    @Override
    public boolean update(EquipmentEntity t) throws Exception {
        return CrudUtil.executeUpdate("UPDATE Equipment SET category_id = ?, branch_id = ?, brand = ?, "
                + "model = ?, purchase_year = ?, daily_base_price = ?, security_deposit_amount = ?, "
                + "current_status = ? WHERE equipment_id = ?",
                t.getCategoryId(), t.getBranchId(), t.getBrand(), t.getModel(), 
                t.getPurchaseYear(), t.getDailyBasePrice(), t.getSecurityDepositAmount(), 
                t.getCurrentStatus(), t.getEquipmentId());
    }

    @Override
    public boolean delete(String id) throws Exception {
        return CrudUtil.executeUpdate("DELETE FROM Equipment WHERE equipment_id = ?", id);
    }

    @Override
    public EquipmentEntity search(String id) throws Exception {
        ResultSet rst = CrudUtil.executeQuery("SELECT * FROM Equipment WHERE equipment_id = ?", id);
        
        if (rst.next()) {
            return new EquipmentEntity(
                rst.getString("equipment_id"),
                rst.getInt("category_id"),
                rst.getInt("branch_id"),
                rst.getString("brand"),
                rst.getString("model"),
                rst.getInt("purchase_year"),
                rst.getDouble("daily_base_price"),
                rst.getDouble("security_deposit_amount"),
                rst.getString("current_status")
            );
        }
        return null;
    }

    @Override
    public ArrayList<EquipmentEntity> getAll() throws Exception {
        ResultSet rst = CrudUtil.executeQuery("SELECT * FROM Equipment");
        ArrayList<EquipmentEntity> equipmentEntities = new ArrayList<>();
        
        while (rst.next()) {
            equipmentEntities.add(new EquipmentEntity(
                rst.getString("equipment_id"),
                rst.getInt("category_id"),
                rst.getInt("branch_id"),
                rst.getString("brand"),
                rst.getString("model"),
                rst.getInt("purchase_year"),
                rst.getDouble("daily_base_price"),
                rst.getDouble("security_deposit_amount"),
                rst.getString("current_status")
            ));
        }
        return equipmentEntities;
    }
}
