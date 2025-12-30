package gear_rent_pro.layred.ijse.edu.service.custom;

import gear_rent_pro.layred.ijse.edu.dto.SystemUserDto;
import gear_rent_pro.layred.ijse.edu.service.SuperService;
import java.util.ArrayList;


public interface SystemUserService extends SuperService {

    public String saveUser(SystemUserDto systemUserDto) throws Exception;
    
    public String updateUser(SystemUserDto systemUserDto) throws Exception;
    
    public String deleteUser(String userId) throws Exception;
    
    public SystemUserDto searchUser(String userId) throws Exception;
    
    public ArrayList<SystemUserDto> getAll() throws Exception;
    
}
