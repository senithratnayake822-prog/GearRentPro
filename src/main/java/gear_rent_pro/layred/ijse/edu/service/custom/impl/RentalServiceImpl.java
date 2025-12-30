package gear_rent_pro.layred.ijse.edu.service.custom.impl;

import gear_rent_pro.layred.ijse.edu.dao.DaoFactory;
import gear_rent_pro.layred.ijse.edu.dao.custom.RentalDao;
import gear_rent_pro.layred.ijse.edu.dto.RentalDto;
import gear_rent_pro.layred.ijse.edu.entity.RentalEntity;
import gear_rent_pro.layred.ijse.edu.service.custom.RentalService;
import java.util.ArrayList;


public class RentalServiceImpl implements RentalService {

    private RentalDao rentalDao = (RentalDao) DaoFactory.getInstance().getDao(DaoFactory.DaoTypes.RENTAL);

    @Override
    public String saveRental(RentalDto rentalDto) throws Exception {
        RentalEntity entity = getRentalEntity(rentalDto);
        return rentalDao.save(entity) ? "Success" : "Fail";
    }

    @Override
    public String updateRental(RentalDto rentalDto) throws Exception {
        RentalEntity entity = getRentalEntity(rentalDto);
        return rentalDao.update(entity) ? "Success" : "Fail";
    }

    @Override
    public String deleteRental(String rentalId) throws Exception {
        return rentalDao.delete(rentalId) ? "Success" : "Fail";
    }

    @Override
    public RentalDto searchRental(String rentalId) throws Exception {
        RentalEntity entity = rentalDao.search(rentalId);
        if (entity != null) {
            return getRentalDto(entity);
        }
        return null;
    }

    @Override
    public ArrayList<RentalDto> getAll() throws Exception {
        ArrayList<RentalDto> dtos = new ArrayList<>();
        ArrayList<RentalEntity> entities = rentalDao.getAll();

        for (RentalEntity entity : entities) {
            dtos.add(getRentalDto(entity));
        }

        return dtos;
    }

    /**
     * Converts DTO to Entity (Forward Mapping)
     */
    private RentalEntity getRentalEntity(RentalDto dto) {
        return new RentalEntity(
                dto.getRentalId(),
                dto.getEquipmentId(),
                dto.getCustomerId(),
                dto.getBranchId(),
                dto.getStartDate(),
                dto.getExpectedEndDate(),
                dto.getRentalDate(),
                dto.getCalculatedRentalAmount(),
                dto.getSecurityDeposit(),
                dto.getMembershipDiscount(),
                dto.getLongRentalDiscount(),
                dto.getFinalPayableAmount(),
                dto.getPaymentStatus(),
                dto.getRentalStatus()
        );
    }

    /**
     * Converts Entity to DTO (Reverse Mapping)
     */
    private RentalDto getRentalDto(RentalEntity entity) {
        return new RentalDto(
                entity.getRentalId(),
                entity.getEquipmentId(),
                entity.getCustomerId(),
                entity.getBranchId(),
                entity.getStartDate(),
                entity.getExpectedEndDate(),
                entity.getRentalDate(),
                entity.getCalculatedRentalAmount(),
                entity.getSecurityDeposit(),
                entity.getMembershipDiscount(),
                entity.getLongRentalDiscount(),
                entity.getFinalPayableAmount(),
                entity.getPaymentStatus(),
                entity.getRentalStatus()
        );
    }
}
