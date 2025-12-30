package gear_rent_pro.layred.ijse.edu.service.custom;

import gear_rent_pro.layred.ijse.edu.dto.RentalSettlementDto;
import gear_rent_pro.layred.ijse.edu.service.SuperService;
import java.util.ArrayList;


public interface RentalSettlementService extends SuperService {

    public String saveSettlement(RentalSettlementDto settlementDto) throws Exception;
    
    public String updateSettlement(RentalSettlementDto settlementDto) throws Exception;
    
    public String deleteSettlement(String settlementId) throws Exception;
    
    public RentalSettlementDto searchSettlement(String settlementId) throws Exception;
    
    public ArrayList<RentalSettlementDto> getAll() throws Exception;
    
}
