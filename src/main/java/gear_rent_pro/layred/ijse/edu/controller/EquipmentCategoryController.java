package gear_rent_pro.layred.ijse.edu.controller;

import java.util.ArrayList;

import gear_rent_pro.layred.ijse.edu.dto.EquipmentCategoryDto;
import gear_rent_pro.layred.ijse.edu.service.ServiceFactory;
import gear_rent_pro.layred.ijse.edu.service.custom.EquipmentCategoryService;


public class EquipmentCategoryController {

    private final EquipmentCategoryService categoryService = (EquipmentCategoryService) ServiceFactory.getInstance().getService(ServiceFactory.ServiceType.EQUIPMENT_CATEGORY);

    public EquipmentCategoryController() throws Exception {

    }

    public String saveCategory(EquipmentCategoryDto dto) throws Exception {
        return categoryService.saveCategory(dto);
    }

    public String updateCategory(EquipmentCategoryDto dto) throws Exception {
        return categoryService.updateCategory(dto);
    }

    public String deleteCategory(String categoryId) throws Exception {
        return categoryService.deleteCategory(categoryId);
    }

    public EquipmentCategoryDto searchCategory(String categoryId) throws Exception {
        return categoryService.searchCategory(categoryId);
    }

    public ArrayList<EquipmentCategoryDto> findAllCategories() throws Exception {
        return categoryService.getAll();
    }
}
