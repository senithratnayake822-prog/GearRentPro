package gear_rent_pro.layred.ijse.edu.service.custom;

import gear_rent_pro.layred.ijse.edu.service.SuperService;
import gear_rent_pro.layred.ijse.edu.dto.MembershipConfigDto;
import java.util.ArrayList;


public interface MembershipConfigService extends SuperService {

    public String saveMembershipConfig(MembershipConfigDto membershipConfigDto) throws Exception;
    
    public String updateMembershipConfig(MembershipConfigDto membershipConfigDto) throws Exception;
    
    public String deleteMembershipConfig(String levelId) throws Exception;
    
    public MembershipConfigDto searchMembershipConfig(String levelId) throws Exception;
    
    public ArrayList<MembershipConfigDto> getAll() throws Exception;
    
}
