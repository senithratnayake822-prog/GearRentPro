package gear_rent_pro.layred.ijse.edu.controller;

import java.util.ArrayList;

import gear_rent_pro.layred.ijse.edu.dto.RentalDto;
import gear_rent_pro.layred.ijse.edu.dto.RentalSettlementDto; // Added import
import gear_rent_pro.layred.ijse.edu.service.ServiceFactory;
import gear_rent_pro.layred.ijse.edu.service.custom.RentalService;
import gear_rent_pro.layred.ijse.edu.service.custom.RentalSettlementService; // Added import

/**
 * Handles the return process and final payment reconciliation.
 */
public class RentalSettlementController {

    private final RentalSettlementService settlementService = (RentalSettlementService) ServiceFactory.getInstance().getService(ServiceFactory.ServiceType.RENTAL_SETTLEMENT);
    private final RentalService rentalService = (RentalService) ServiceFactory.getInstance().getService(ServiceFactory.ServiceType.RENTAL);

    public RentalSettlementController() throws Exception {

    }

    // --- Settlement Operations ---

    public String saveSettlement(RentalSettlementDto dto) throws Exception {
        return settlementService.saveSettlement(dto);
    }

    public String updateSettlement(RentalSettlementDto dto) throws Exception {
        return settlementService.updateSettlement(dto);
    }

    public String deleteSettlement(String settlementId) throws Exception {
        return settlementService.deleteSettlement(settlementId);
    }

    public RentalSettlementDto searchSettlement(String settlementId) throws Exception {
        return settlementService.searchSettlement(settlementId);
    }

    public ArrayList<RentalSettlementDto> findAllSettlements() throws Exception {
        return settlementService.getAll();
    }

    // --- Related Lookup Operations ---

    /**
     * Used to fetch rental details (like expected return date and deposit) 
     * before performing a settlement.
     */
    public RentalDto getRentalDetails(String rentalId) throws Exception {
        return rentalService.searchRental(rentalId);
    }
}