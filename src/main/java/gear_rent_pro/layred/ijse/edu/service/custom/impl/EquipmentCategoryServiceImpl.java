package gear_rent_pro.layred.ijse.edu.service.custom.impl;

import gear_rent_pro.layred.ijse.edu.dao.DaoFactory;
import gear_rent_pro.layred.ijse.edu.dao.custom.EquipmentCategoryDao;
import gear_rent_pro.layred.ijse.edu.dto.EquipmentCategoryDto;
import gear_rent_pro.layred.ijse.edu.entity.EquipmentCategoryEntity;
import gear_rent_pro.layred.ijse.edu.service.custom.EquipmentCategoryService;
import java.util.ArrayList;


public class EquipmentCategoryServiceImpl implements EquipmentCategoryService {

    private EquipmentCategoryDao categoryDao = (EquipmentCategoryDao) DaoFactory.getInstance().getDao(DaoFactory.DaoTypes.EQUIPMENT_CATEGORY);

    @Override
    public String saveCategory(EquipmentCategoryDto categoryDto) throws Exception {
        EquipmentCategoryEntity entity = getCategoryEntity(categoryDto);
        return categoryDao.save(entity) ? "Success" : "Fail";
    }

    @Override
    public String updateCategory(EquipmentCategoryDto categoryDto) throws Exception {
        EquipmentCategoryEntity entity = getCategoryEntity(categoryDto);
        return categoryDao.update(entity) ? "Success" : "Fail";
    }

    @Override
    public String deleteCategory(String categoryId) throws Exception {
        return categoryDao.delete(categoryId) ? "Success" : "Fail";
    }

    @Override
    public EquipmentCategoryDto searchCategory(String categoryId) throws Exception {
        EquipmentCategoryEntity entity = categoryDao.search(categoryId);
        if (entity != null) {
            return getCategoryDto(entity);
        }
        return null;
    }

    @Override
    public ArrayList<EquipmentCategoryDto> getAll() throws Exception {
        ArrayList<EquipmentCategoryDto> dtos = new ArrayList<>();
        ArrayList<EquipmentCategoryEntity> entities = categoryDao.getAll();

        for (EquipmentCategoryEntity entity : entities) {
            dtos.add(getCategoryDto(entity));
        }

        return dtos;
    }

    private EquipmentCategoryEntity getCategoryEntity(EquipmentCategoryDto dto) {
        return new EquipmentCategoryEntity(
                dto.getCategoryId(),
                dto.getName(),
                dto.getDescription(),
                dto.getBasePriceFactor(),
                dto.getWeekendMultiplier(),
                dto.getDefaultLateFee()
        );
    }

    private EquipmentCategoryDto getCategoryDto(EquipmentCategoryEntity entity) {
        return new EquipmentCategoryDto(
                entity.getCategoryId(),
                entity.getName(),
                entity.getDescription(),
                entity.getBasePriceFactor(),
                entity.getWeekendMultiplier(),
                entity.getDefaultLateFee()
        );
    }
}