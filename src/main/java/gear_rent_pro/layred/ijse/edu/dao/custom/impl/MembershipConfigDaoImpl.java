package gear_rent_pro.layred.ijse.edu.dao.custom.impl;

import gear_rent_pro.layred.ijse.edu.dao.custom.MembershipConfigDao;
import gear_rent_pro.layred.ijse.edu.entity.MembershipConfigEntity;
import gear_rent_pro.layred.ijse.edu.util.CrudUtil;
import java.sql.ResultSet;
import java.util.ArrayList;


public class MembershipConfigDaoImpl implements MembershipConfigDao {

    @Override
    public boolean save(MembershipConfigEntity t) throws Exception {
        // level_id is AUTO_INCREMENT, so we pass 0 for the first column
        return CrudUtil.executeUpdate("INSERT INTO MembershipConfig VALUES(?,?,?)",
                0, 
                t.getLevelName(), 
                t.getDiscountPercentage());
    }

    @Override
    public boolean update(MembershipConfigEntity t) throws Exception {
        return CrudUtil.executeUpdate("UPDATE MembershipConfig SET level_name = ?, "
                + "discount_percentage = ? WHERE level_id = ?",
                t.getLevelName(), 
                t.getDiscountPercentage(), 
                t.getLevelId());
    }

    @Override
    public boolean delete(String id) throws Exception {
        return CrudUtil.executeUpdate("DELETE FROM MembershipConfig WHERE level_id = ?", id);
    }

    @Override
    public MembershipConfigEntity search(String id) throws Exception {
        ResultSet rst = CrudUtil.executeQuery("SELECT * FROM MembershipConfig WHERE level_id = ?", id);
        
        if (rst.next()) {
            return new MembershipConfigEntity(
                rst.getInt("level_id"),
                rst.getString("level_name"),
                rst.getDouble("discount_percentage")
            );
        }
        return null;
    }

    @Override
    public ArrayList<MembershipConfigEntity> getAll() throws Exception {
        ResultSet rst = CrudUtil.executeQuery("SELECT * FROM MembershipConfig");
        ArrayList<MembershipConfigEntity> configEntities = new ArrayList<>();
        
        while (rst.next()) {
            configEntities.add(new MembershipConfigEntity(
                rst.getInt("level_id"),
                rst.getString("level_name"),
                rst.getDouble("discount_percentage")
            ));
        }
        return configEntities;
    }
}
