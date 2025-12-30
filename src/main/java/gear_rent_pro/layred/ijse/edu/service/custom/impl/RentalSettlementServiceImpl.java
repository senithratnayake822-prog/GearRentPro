package gear_rent_pro.layred.ijse.edu.service.custom.impl;

import gear_rent_pro.layred.ijse.edu.dao.DaoFactory;
import gear_rent_pro.layred.ijse.edu.dao.custom.RentalSettlementDao;
import gear_rent_pro.layred.ijse.edu.dto.RentalSettlementDto;
import gear_rent_pro.layred.ijse.edu.entity.RentalSettlementEntity;
import gear_rent_pro.layred.ijse.edu.service.custom.RentalSettlementService;
import java.util.ArrayList;


public class RentalSettlementServiceImpl implements RentalSettlementService {

    private RentalSettlementDao settlementDao = (RentalSettlementDao) DaoFactory.getInstance().getDao(DaoFactory.DaoTypes.RENTAL_SETTLEMENT);

    @Override
    public String saveSettlement(RentalSettlementDto settlementDto) throws Exception {
        RentalSettlementEntity entity = getSettlementEntity(settlementDto);
        return settlementDao.save(entity) ? "Success" : "Fail";
    }

    @Override
    public String updateSettlement(RentalSettlementDto settlementDto) throws Exception {
        RentalSettlementEntity entity = getSettlementEntity(settlementDto);
        return settlementDao.update(entity) ? "Success" : "Fail";
    }

    @Override
    public String deleteSettlement(String settlementId) throws Exception {
        return settlementDao.delete(settlementId) ? "Success" : "Fail";
    }

    @Override
    public RentalSettlementDto searchSettlement(String settlementId) throws Exception {
        RentalSettlementEntity entity = settlementDao.search(settlementId);
        if (entity != null) {
            return getSettlementDto(entity);
        }
        return null;
    }

    @Override
    public ArrayList<RentalSettlementDto> getAll() throws Exception {
        ArrayList<RentalSettlementDto> dtos = new ArrayList<>();
        ArrayList<RentalSettlementEntity> entities = settlementDao.getAll();

        for (RentalSettlementEntity entity : entities) {
            dtos.add(getSettlementDto(entity));
        }

        return dtos;
    }

    /**
     * Converts DTO to Entity (Forward Mapping)
     */
    private RentalSettlementEntity getSettlementEntity(RentalSettlementDto dto) {
        return new RentalSettlementEntity(
                dto.getSettlementId(),
                dto.getRentalId(),
                dto.getActualReturnDate(),
                dto.getLateFeeCharged(),
                dto.getDamageDescription(),
                dto.getDamageCharge(),
                dto.getTotalCharges(),
                dto.getDepositUsed(),
                dto.getRefundAmount(),
                dto.getAmountDueByCustomer()
        );
    }

    /**
     * Converts Entity to DTO (Reverse Mapping)
     */
    private RentalSettlementDto getSettlementDto(RentalSettlementEntity entity) {
        return new RentalSettlementDto(
                entity.getSettlementId(),
                entity.getRentalId(),
                entity.getActualReturnDate(),
                entity.getLateFeeCharged(),
                entity.getDamageDescription(),
                entity.getDamageCharge(),
                entity.getTotalCharges(),
                entity.getDepositUsed(),
                entity.getRefundAmount(),
                entity.getAmountDueByCustomer()
        );
    }
}