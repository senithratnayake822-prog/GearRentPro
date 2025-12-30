package gear_rent_pro.layred.ijse.edu.controller;

import java.util.ArrayList;

import gear_rent_pro.layred.ijse.edu.dto.RentalDto;
import gear_rent_pro.layred.ijse.edu.service.ServiceFactory;
import gear_rent_pro.layred.ijse.edu.service.custom.RentalService;


public class RentalController {

    private final RentalService rentalService = (RentalService) ServiceFactory.getInstance().getService(ServiceFactory.ServiceType.RENTAL);

    public RentalController() throws Exception {

    }

    public String saveRental(RentalDto dto) throws Exception {
        return rentalService.saveRental(dto);
    }

    public String updateRental(RentalDto dto) throws Exception {
        return rentalService.updateRental(dto);
    }

    public String deleteRental(String rentalId) throws Exception {
        return rentalService.deleteRental(rentalId);
    }

    public RentalDto searchRental(String rentalId) throws Exception {
        return rentalService.searchRental(rentalId);
    }

    public ArrayList<RentalDto> findAllRentals() throws Exception {
        return rentalService.getAll();
    }
}