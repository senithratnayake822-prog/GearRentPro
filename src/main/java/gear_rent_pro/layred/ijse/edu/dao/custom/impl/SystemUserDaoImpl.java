package gear_rent_pro.layred.ijse.edu.dao.custom.impl;

import gear_rent_pro.layred.ijse.edu.dao.custom.SystemUserDao;
import gear_rent_pro.layred.ijse.edu.entity.SystemUserEntity;
import gear_rent_pro.layred.ijse.edu.util.CrudUtil;
import java.sql.ResultSet;
import java.util.ArrayList;


public class SystemUserDaoImpl implements SystemUserDao {

    @Override
    public boolean save(SystemUserEntity t) throws Exception {
        // user_id is AUTO_INCREMENT (0)
        return CrudUtil.executeUpdate("INSERT INTO SystemUser VALUES(?,?,?,?,?)",
                0, 
                t.getUsername(), 
                t.getPasswordHash(), 
                t.getRole(), 
                t.getBranchId() == 0 ? null : t.getBranchId());
    }

    @Override
    public boolean update(SystemUserEntity t) throws Exception {
        return CrudUtil.executeUpdate("UPDATE SystemUser SET username = ?, password_hash = ?, "
                + "role = ?, branch_id = ? WHERE user_id = ?",
                t.getUsername(), 
                t.getPasswordHash(), 
                t.getRole(), 
                t.getBranchId() == 0 ? null : t.getBranchId(), 
                t.getUserId());
    }

    @Override
    public boolean delete(String id) throws Exception {
        return CrudUtil.executeUpdate("DELETE FROM SystemUser WHERE user_id = ?", id);
    }

    @Override
    public SystemUserEntity search(String id) throws Exception {
        ResultSet rst = CrudUtil.executeQuery("SELECT * FROM SystemUser WHERE user_id = ?", id);
        
        if (rst.next()) {
            return new SystemUserEntity(
                rst.getInt("user_id"),
                rst.getString("username"),
                rst.getString("password_hash"),
                rst.getString("role"),
                rst.getInt("branch_id")
            );
        }
        return null;
    }

    @Override
    public ArrayList<SystemUserEntity> getAll() throws Exception {
        ResultSet rst = CrudUtil.executeQuery("SELECT * FROM SystemUser");
        ArrayList<SystemUserEntity> userList = new ArrayList<>();
        
        while (rst.next()) {
            userList.add(new SystemUserEntity(
                rst.getInt("user_id"),
                rst.getString("username"),
                rst.getString("password_hash"),
                rst.getString("role"),
                rst.getInt("branch_id")
            ));
        }
        return userList;
    }
}