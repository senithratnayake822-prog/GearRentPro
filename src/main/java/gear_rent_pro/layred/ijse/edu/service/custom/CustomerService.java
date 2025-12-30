package gear_rent_pro.layred.ijse.edu.service.custom;

import gear_rent_pro.layred.ijse.edu.service.SuperService;
import gear_rent_pro.layred.ijse.edu.dto.CustomerDto;
import java.util.ArrayList;

public interface CustomerService extends SuperService {

    public String saveCustomer(CustomerDto customerDto) throws Exception;
    
    public String updateCustomer(CustomerDto customerDto) throws Exception;
    
    public String deleteCustomer(String customerId) throws Exception;
    
    public CustomerDto searchCustomer(String customerId) throws Exception;
    
    public ArrayList<CustomerDto> getAll() throws Exception;
    
}