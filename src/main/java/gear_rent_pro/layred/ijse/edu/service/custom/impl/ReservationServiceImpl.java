package gear_rent_pro.layred.ijse.edu.service.custom.impl;

import gear_rent_pro.layred.ijse.edu.dao.DaoFactory;
import gear_rent_pro.layred.ijse.edu.dao.custom.ReservationDao;
import gear_rent_pro.layred.ijse.edu.dto.ReservationDto;
import gear_rent_pro.layred.ijse.edu.entity.ReservationEntity;
import gear_rent_pro.layred.ijse.edu.service.custom.ReservationService;
import java.util.ArrayList;


public class ReservationServiceImpl implements ReservationService {

    private ReservationDao reservationDao = (ReservationDao) DaoFactory.getInstance().getDao(DaoFactory.DaoTypes.RESERVATION);

    @Override
    public String saveReservation(ReservationDto reservationDto) throws Exception {
        ReservationEntity entity = getReservationEntity(reservationDto);
        return reservationDao.save(entity) ? "Success" : "Fail";
    }

    @Override
    public String updateReservation(ReservationDto reservationDto) throws Exception {
        ReservationEntity entity = getReservationEntity(reservationDto);
        return reservationDao.update(entity) ? "Success" : "Fail";
    }

    @Override
    public String deleteReservation(String reservationId) throws Exception {
        return reservationDao.delete(reservationId) ? "Success" : "Fail";
    }

    @Override
    public ReservationDto searchReservation(String reservationId) throws Exception {
        ReservationEntity entity = reservationDao.search(reservationId);
        if (entity != null) {
            return getReservationDto(entity);
        }
        return null;
    }

    @Override
    public ArrayList<ReservationDto> getAll() throws Exception {
        ArrayList<ReservationDto> dtos = new ArrayList<>();
        ArrayList<ReservationEntity> entities = reservationDao.getAll();

        for (ReservationEntity entity : entities) {
            dtos.add(getReservationDto(entity));
        }

        return dtos;
    }

    /**
     * Converts DTO to Entity (Forward Mapping)
     */
    private ReservationEntity getReservationEntity(ReservationDto dto) {
        return new ReservationEntity(
                dto.getReservationId(),
                dto.getEquipmentId(),
                dto.getCustomerId(),
                dto.getBranchId(),
                dto.getStartDate(),
                dto.getEndDate(),
                dto.getReservationDate(),
                dto.getStatus()
        );
    }

    /**
     * Converts Entity to DTO (Reverse Mapping)
     */
    private ReservationDto getReservationDto(ReservationEntity entity) {
        return new ReservationDto(
                entity.getReservationId(),
                entity.getEquipmentId(),
                entity.getCustomerId(),
                entity.getBranchId(),
                entity.getStartDate(),
                entity.getEndDate(),
                entity.getReservationDate(),
                entity.getStatus()
        );
    }
}
