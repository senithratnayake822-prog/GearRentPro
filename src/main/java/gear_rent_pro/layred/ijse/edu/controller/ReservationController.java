package gear_rent_pro.layred.ijse.edu.controller;

import java.util.ArrayList;

import gear_rent_pro.layred.ijse.edu.dto.ReservationDto;
import gear_rent_pro.layred.ijse.edu.service.ServiceFactory;
import gear_rent_pro.layred.ijse.edu.service.custom.ReservationService;


public class ReservationController {

    private final ReservationService reservationService = (ReservationService) ServiceFactory.getInstance().getService(ServiceFactory.ServiceType.RESERVATION);

    public ReservationController() throws Exception {

    }

    public String saveReservation(ReservationDto dto) throws Exception {
        return reservationService.saveReservation(dto);
    }

    public String updateReservation(ReservationDto dto) throws Exception {
        return reservationService.updateReservation(dto);
    }

    public String deleteReservation(String reservationId) throws Exception {
        return reservationService.deleteReservation(reservationId);
    }

    public ReservationDto searchReservation(String reservationId) throws Exception {
        return reservationService.searchReservation(reservationId);
    }

    public ArrayList<ReservationDto> findAllReservations() throws Exception {
        return reservationService.getAll();
    }
}