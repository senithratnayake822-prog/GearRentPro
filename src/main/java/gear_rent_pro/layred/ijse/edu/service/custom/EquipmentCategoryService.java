package gear_rent_pro.layred.ijse.edu.service.custom;

import gear_rent_pro.layred.ijse.edu.dto.EquipmentCategoryDto;
import gear_rent_pro.layred.ijse.edu.service.SuperService;  
import java.util.ArrayList;

public interface EquipmentCategoryService extends SuperService {

    public String saveCategory(EquipmentCategoryDto categoryDto) throws Exception;
    
    public String updateCategory(EquipmentCategoryDto categoryDto) throws Exception;
    
    public String deleteCategory(String categoryId) throws Exception;
    
    public EquipmentCategoryDto searchCategory(String categoryId) throws Exception;
    
    public ArrayList<EquipmentCategoryDto> getAll() throws Exception;
}