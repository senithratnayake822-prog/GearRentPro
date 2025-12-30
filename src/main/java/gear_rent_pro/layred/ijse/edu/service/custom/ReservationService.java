package gear_rent_pro.layred.ijse.edu.service.custom;

import gear_rent_pro.layred.ijse.edu.dto.ReservationDto;
import gear_rent_pro.layred.ijse.edu.service.SuperService;
import java.util.ArrayList;

public interface ReservationService extends SuperService {

    public String saveReservation(ReservationDto reservationDto) throws Exception;
    
    public String updateReservation(ReservationDto reservationDto) throws Exception;
    
    public String deleteReservation(String reservationId) throws Exception;
    
    public ReservationDto searchReservation(String reservationId) throws Exception;
    
    public ArrayList<ReservationDto> getAll() throws Exception;
    
}