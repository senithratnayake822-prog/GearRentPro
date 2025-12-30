package gear_rent_pro.layred.ijse.edu.dao.custom.impl;

import gear_rent_pro.layred.ijse.edu.dao.custom.CustomerDao;
import gear_rent_pro.layred.ijse.edu.entity.CustomerEntity; 
import gear_rent_pro.layred.ijse.edu.util.CrudUtil;
import java.sql.ResultSet;
import java.util.ArrayList;


public class CustomerDaoImpl implements CustomerDao {

    @Override
    public boolean save(CustomerEntity t) throws Exception {
        // customer_id is AUTO_INCREMENT, so we pass 0
        return CrudUtil.executeUpdate("INSERT INTO Customer VALUES(?,?,?,?,?,?,?)",
                0, 
                t.getName(), 
                t.getNicPassport(), 
                t.getContactNo(), 
                t.getEmail(), 
                t.getAddress(), 
                t.getMembershipLevelId());
    }

    @Override
    public boolean update(CustomerEntity t) throws Exception {
        return CrudUtil.executeUpdate("UPDATE Customer SET name = ?, nic_passport = ?, "
                + "contact_no = ?, email = ?, address = ?, membership_level_id = ? "
                + "WHERE customer_id = ?",
                t.getName(), 
                t.getNicPassport(), 
                t.getContactNo(), 
                t.getEmail(), 
                t.getAddress(), 
                t.getMembershipLevelId(), 
                t.getCustomerId());
    }

    @Override
    public boolean delete(String id) throws Exception {
        return CrudUtil.executeUpdate("DELETE FROM Customer WHERE customer_id = ?", id);
    }

    @Override
    public CustomerEntity search(String id) throws Exception {
        ResultSet rst = CrudUtil.executeQuery("SELECT * FROM Customer WHERE customer_id = ?", id);
        
        if (rst.next()) {
            return new CustomerEntity(
                rst.getInt("customer_id"),
                rst.getString("name"),
                rst.getString("nic_passport"),
                rst.getString("contact_no"),
                rst.getString("email"),
                rst.getString("address"),
                rst.getInt("membership_level_id")
            );
        }
        return null;
    }

    @Override
    public ArrayList<CustomerEntity> getAll() throws Exception {
        ResultSet rst = CrudUtil.executeQuery("SELECT * FROM Customer");
        ArrayList<CustomerEntity> customerEntities = new ArrayList<>();
        
        while (rst.next()) {
            customerEntities.add(new CustomerEntity(
                rst.getInt("customer_id"),
                rst.getString("name"),
                rst.getString("nic_passport"),
                rst.getString("contact_no"),
                rst.getString("email"),
                rst.getString("address"),
                rst.getInt("membership_level_id")
            ));
        }
        return customerEntities;
    }
}
