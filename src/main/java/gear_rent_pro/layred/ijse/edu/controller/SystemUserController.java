package gear_rent_pro.layred.ijse.edu.controller;

import java.util.ArrayList;

import gear_rent_pro.layred.ijse.edu.dto.BranchDto;
import gear_rent_pro.layred.ijse.edu.dto.SystemUserDto;
import gear_rent_pro.layred.ijse.edu.service.ServiceFactory;
import gear_rent_pro.layred.ijse.edu.service.custom.BranchService;
import gear_rent_pro.layred.ijse.edu.service.custom.SystemUserService;


public class SystemUserController {

    private final SystemUserService userService = (SystemUserService) ServiceFactory.getInstance().getService(ServiceFactory.ServiceType.SYSTEM_USER);
    private final BranchService branchService = (BranchService) ServiceFactory.getInstance().getService(ServiceFactory.ServiceType.BRANCH);

    public SystemUserController() throws Exception {

    }

    // --- User Management Operations ---

    public String saveUser(SystemUserDto dto) throws Exception {
        return userService.saveUser(dto);
    }

    public String updateUser(SystemUserDto dto) throws Exception {
        return userService.updateUser(dto);
    }

    public String deleteUser(String userId) throws Exception {
        return userService.deleteUser(userId);
    }

    public SystemUserDto searchUser(String userId) throws Exception {
        return userService.searchUser(userId);
    }

    public ArrayList<SystemUserDto> findAllUsers() throws Exception {
        return userService.getAll();
    }

    // --- Branch Lookup Operations ---

    /**
     * Used to populate a ComboBox or Dropdown in the User Management UI 
     * to assign a user to a specific branch.
     */
    public ArrayList<BranchDto> getAllBranches() throws Exception {
        return branchService.getAll();
    }
}