package gear_rent_pro.layred.ijse.edu.service.custom;

import gear_rent_pro.layred.ijse.edu.dto.EquipmentDto;
import gear_rent_pro.layred.ijse.edu.service.SuperService;
import java.util.ArrayList;

public interface EquipmentService extends SuperService {

    public String saveEquipment(EquipmentDto equipmentDto) throws Exception;
    
    public String updateEquipment(EquipmentDto equipmentDto) throws Exception;
    
    public String deleteEquipment(String equipmentId) throws Exception;
    
    public EquipmentDto searchEquipment(String equipmentId) throws Exception;
    
    public ArrayList<EquipmentDto> getAll() throws Exception;
    
}
