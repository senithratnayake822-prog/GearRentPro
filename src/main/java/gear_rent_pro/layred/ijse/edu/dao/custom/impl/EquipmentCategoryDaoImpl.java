package gear_rent_pro.layred.ijse.edu.dao.custom.impl;

import gear_rent_pro.layred.ijse.edu.dao.custom.EquipmentCategoryDao;
import gear_rent_pro.layred.ijse.edu.entity.EquipmentCategoryEntity;    
import gear_rent_pro.layred.ijse.edu.util.CrudUtil;
import java.sql.ResultSet;
import java.util.ArrayList;

public class EquipmentCategoryDaoImpl implements EquipmentCategoryDao {

    @Override
    public boolean save(EquipmentCategoryEntity t) throws Exception {
        // category_id is AUTO_INCREMENT, so we pass 0
        return CrudUtil.executeUpdate("INSERT INTO EquipmentCategory VALUES(?,?,?,?,?)", 
                0,
                t.getName(), 
                t.getDescription(), 
                t.getBasePriceFactor(), 
                t.getWeekendMultiplier(), 
                t.getDefaultLateFee());
    }

    @Override
    public boolean update(EquipmentCategoryEntity t) throws Exception {
        return CrudUtil.executeUpdate("UPDATE EquipmentCategory SET name = ?, description = ?, "
                + "base_price_factor = ?, weekend_multiplier = ?, default_late_fee = ? "
                + "WHERE category_id = ?",
                t.getName(), 
                t.getDescription(), 
                t.getBasePriceFactor(), 
                t.getWeekendMultiplier(), 
                t.getDefaultLateFee(), 
                t.getCategoryId());
    }

    @Override
    public boolean delete(String id) throws Exception {
        return CrudUtil.executeUpdate("DELETE FROM EquipmentCategory WHERE category_id = ?", id);
    }

    @Override
    public EquipmentCategoryEntity search(String id) throws Exception {
        ResultSet rst = CrudUtil.executeQuery("SELECT * FROM EquipmentCategory WHERE category_id = ?", id);
        
        if (rst.next()) {
            return new EquipmentCategoryEntity(
                rst.getInt("category_id"),
                rst.getString("name"),
                rst.getString("description"),
                rst.getDouble("base_price_factor"),
                rst.getDouble("weekend_multiplier"),
                rst.getDouble("default_late_fee")
            );
        }
        return null;
    }

    @Override
    public ArrayList<EquipmentCategoryEntity> getAll() throws Exception {
        ResultSet rst = CrudUtil.executeQuery("SELECT * FROM EquipmentCategory");
        ArrayList<EquipmentCategoryEntity> categoryEntities = new ArrayList<>();
        
        while (rst.next()) {
            categoryEntities.add(new EquipmentCategoryEntity(
                rst.getInt("category_id"),
                rst.getString("name"),
                rst.getString("description"),
                rst.getDouble("base_price_factor"),
                rst.getDouble("weekend_multiplier"),
                rst.getDouble("default_late_fee")
            ));
        }
        return categoryEntities;
    }
}
