package gear_rent_pro.layred.ijse.edu.controller;

import java.util.ArrayList;

import gear_rent_pro.layred.ijse.edu.dto.EquipmentDto;
import gear_rent_pro.layred.ijse.edu.service.ServiceFactory;
import gear_rent_pro.layred.ijse.edu.service.custom.EquipmentService;


public class EquipmentController {

    private final EquipmentService equipmentService = (EquipmentService) ServiceFactory.getInstance().getService(ServiceFactory.ServiceType.EQUIPMENT);

    public EquipmentController() throws Exception {

    }

    public String saveEquipment(EquipmentDto dto) throws Exception {
        return equipmentService.saveEquipment(dto);
    }

    public String updateEquipment(EquipmentDto dto) throws Exception {
        return equipmentService.updateEquipment(dto);
    }

    public String deleteEquipment(String equipmentId) throws Exception {
        return equipmentService.deleteEquipment(equipmentId);
    }

    public EquipmentDto searchEquipment(String equipmentId) throws Exception {
        return equipmentService.searchEquipment(equipmentId);
    }

    public ArrayList<EquipmentDto> findAllEquipment() throws Exception {
        return equipmentService.getAll();
    }
}