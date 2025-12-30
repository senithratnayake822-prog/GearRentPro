package gear_rent_pro.layred.ijse.edu.service.custom;

import gear_rent_pro.layred.ijse.edu.dto.RentalDto;
import gear_rent_pro.layred.ijse.edu.service.SuperService;
import java.util.ArrayList;

public interface RentalService extends SuperService {

    public String saveRental(RentalDto rentalDto) throws Exception;
    
    public String updateRental(RentalDto rentalDto) throws Exception;
    
    public String deleteRental(String rentalId) throws Exception;
    
    public RentalDto searchRental(String rentalId) throws Exception;
    
    public ArrayList<RentalDto> getAll() throws Exception;
    
}
