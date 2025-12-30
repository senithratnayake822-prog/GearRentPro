package gear_rent_pro.layred.ijse.edu.controller;

import java.math.BigDecimal;
import java.util.ArrayList;

import gear_rent_pro.layred.ijse.edu.dto.RentalDto;
import gear_rent_pro.layred.ijse.edu.dto.RentalSettlementDto;
import gear_rent_pro.layred.ijse.edu.service.ServiceFactory;
import gear_rent_pro.layred.ijse.edu.service.ServiceFactory.ServiceType;
import gear_rent_pro.layred.ijse.edu.service.custom.RentalService;
import gear_rent_pro.layred.ijse.edu.service.custom.RentalSettlementService;

/**
 * Controller responsible for generating financial and operational reports
 * using high-precision BigDecimal for monetary calculations.
 */
public class ReportController {

    private final RentalService rentalService;
    private final RentalSettlementService settlementService;

    public ReportController() throws Exception {
        this.rentalService = (RentalService) ServiceFactory.getInstance()
                .getService(ServiceType.RENTAL);
        this.settlementService = (RentalSettlementService) ServiceFactory.getInstance()
                .getService(ServiceType.RENTAL_SETTLEMENT);
    }

    /**
     * Calculates the total revenue from all rentals (Sales Report).
     */
    public BigDecimal getTotalSalesRevenue() throws Exception {
        ArrayList<RentalDto> rentals = rentalService.getAll();
        BigDecimal total = BigDecimal.ZERO;

        if (rentals != null) {
            for (RentalDto dto : rentals) {
                if (dto.getFinalPayableAmount() != null) {
                    // BigDecimal is immutable; you must reassign the result of .add()
                    total = total.add(dto.getFinalPayableAmount());
                }
            }
        }
        return total;
    }

    /**
     * Calculates total income specifically from damage charges.
     */
    public BigDecimal getTotalDamageCharges() throws Exception {
        ArrayList<RentalSettlementDto> settlements = settlementService.getAll();
        BigDecimal totalDamagePrice = BigDecimal.ZERO;

        if (settlements != null) {
            for (RentalSettlementDto dto : settlements) {
                if (dto.getDamageCharge() != null) {
                    totalDamagePrice = totalDamagePrice.add(dto.getDamageCharge());
                }
            }
        }
        return totalDamagePrice;
    }

    /**
     * Retrieves all rental transactions for detailed reporting.
     */
    public ArrayList<RentalDto> getAllRentalReport() throws Exception {
        return rentalService.getAll();
    }

    /**
     * Retrieves all return settlements for detailed reporting.
     */
    public ArrayList<RentalSettlementDto> getAllReturnReport() throws Exception {
        return settlementService.getAll();
    }

    /**
     * Filters settlements to show only those where damages were recorded.
     */
    public ArrayList<RentalSettlementDto> getDamageReports() throws Exception {
        ArrayList<RentalSettlementDto> allSettlements = settlementService.getAll();
        ArrayList<RentalSettlementDto> damageReports = new ArrayList<>();

        if (allSettlements != null) {
            for (RentalSettlementDto dto : allSettlements) {
                // Using compareTo because equals() with BigDecimal can be tricky with scales
                if (dto.getDamageCharge() != null && dto.getDamageCharge().compareTo(BigDecimal.ZERO) > 0) {
                    damageReports.add(dto);
                }
            }
        }
        return damageReports;
    }
}