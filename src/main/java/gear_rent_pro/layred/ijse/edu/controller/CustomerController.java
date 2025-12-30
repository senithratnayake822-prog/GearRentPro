package gear_rent_pro.layred.ijse.edu.controller;

import java.util.ArrayList;

import gear_rent_pro.layred.ijse.edu.dto.CustomerDto;
import gear_rent_pro.layred.ijse.edu.dto.MembershipConfigDto; // Added import
import gear_rent_pro.layred.ijse.edu.service.ServiceFactory;
import gear_rent_pro.layred.ijse.edu.service.custom.CustomerService;
import gear_rent_pro.layred.ijse.edu.service.custom.MembershipConfigService; // Added import

public class CustomerController {
    
    // Injected Services
    private final CustomerService customerService = (CustomerService) ServiceFactory.getInstance().getService(ServiceFactory.ServiceType.CUSTOMER);
    private final MembershipConfigService membershipConfigService = (MembershipConfigService) ServiceFactory.getInstance().getService(ServiceFactory.ServiceType.MEMBERSHIP_CONFIG);
    
    public CustomerController() throws Exception {
        
    }

    // --- Customer Management Methods ---
   
    public String saveCustomer(CustomerDto dto) throws Exception {
        return customerService.saveCustomer(dto);
    }
    
    public String updateCustomer(CustomerDto dto) throws Exception {
        return customerService.updateCustomer(dto);
    }
    
    public String deleteCustomer(String customerId) throws Exception {
        return customerService.deleteCustomer(customerId);
    }
    
    public CustomerDto searchCustomer(String customerId) throws Exception {
        return customerService.searchCustomer(customerId);
    }
    
    public ArrayList<CustomerDto> findAllCustomer() throws Exception {
        return customerService.getAll();
    }

    // --- Membership Configuration Methods (Added) ---

    /**
     * Used to populate membership selection in the Customer registration form
     */
    public ArrayList<MembershipConfigDto> getAllMembershipLevels() throws Exception {
        return membershipConfigService.getAll();
    }

    public MembershipConfigDto searchMembership(String levelId) throws Exception {
        return membershipConfigService.searchMembershipConfig(levelId);
    }
}