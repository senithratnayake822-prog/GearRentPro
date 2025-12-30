package gear_rent_pro.layred.ijse.edu.service.custom;

import gear_rent_pro.layred.ijse.edu.dto.BranchDto;
import gear_rent_pro.layred.ijse.edu.service.SuperService;  
import java.util.ArrayList;

public interface BranchService extends SuperService {
    
    public String saveBranch(BranchDto branchDto) throws Exception;
    public String updateBranch(BranchDto branchDto) throws Exception;
    public String deleteBranch(String branchId) throws Exception;
    public BranchDto searchBranch(String branchId) throws Exception;
    public ArrayList<BranchDto> getAll() throws Exception;
    
}
