package gear_rent_pro.layred.ijse.edu.dao.custom.impl;

import gear_rent_pro.layred.ijse.edu.dao.custom.BranchDao;
import gear_rent_pro.layred.ijse.edu.entity.BranchEntity;
import gear_rent_pro.layred.ijse.edu.util.CrudUtil;
import java.sql.ResultSet;
import java.util.ArrayList;


public class BranchDaoImpl implements BranchDao {

    @Override
    public boolean save(BranchEntity t) throws Exception {
        // Since branch_id is AUTO_INCREMENT, we pass 0 or NULL for the first column
        return CrudUtil.executeUpdate("INSERT INTO Branch VALUES(?,?,?,?)", 
                0, t.getName(), t.getAddress(), t.getContactNo());
    }

    @Override
    public boolean update(BranchEntity t) throws Exception {
        return CrudUtil.executeUpdate("UPDATE Branch SET name = ?, address = ?, contact_no = ? WHERE branch_id = ?", 
                t.getName(), t.getAddress(), t.getContactNo(), t.getBranchId());
    }

    @Override
    public boolean delete(String id) throws Exception {
        return CrudUtil.executeUpdate("DELETE FROM Branch WHERE branch_id = ?", id);
    }

    @Override
    public BranchEntity search(String id) throws Exception {
        ResultSet rst = CrudUtil.executeQuery("SELECT * FROM Branch WHERE branch_id = ?", id);
        
        if(rst.next()){
            return new BranchEntity(
                    rst.getInt("branch_id"),
                    rst.getString("name"),
                    rst.getString("address"),
                    rst.getString("contact_no")
            );
        }
        return null;
    }

    @Override
    public ArrayList<BranchEntity> getAll() throws Exception {
        ResultSet rst = CrudUtil.executeQuery("SELECT * FROM Branch");
        ArrayList<BranchEntity> branchEntities = new ArrayList<>();
        
        while(rst.next()){
            branchEntities.add(new BranchEntity(
                    rst.getInt("branch_id"),
                    rst.getString("name"),
                    rst.getString("address"),
                    rst.getString("contact_no")
            ));
        }
        return branchEntities;
    }
}
