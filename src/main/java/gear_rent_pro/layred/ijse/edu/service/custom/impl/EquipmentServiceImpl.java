package gear_rent_pro.layred.ijse.edu.service.custom.impl;

import gear_rent_pro.layred.ijse.edu.dao.DaoFactory;
import gear_rent_pro.layred.ijse.edu.dao.custom.EquipmentDao;
import gear_rent_pro.layred.ijse.edu.dto.EquipmentDto;
import gear_rent_pro.layred.ijse.edu.entity.EquipmentEntity;
import gear_rent_pro.layred.ijse.edu.service.custom.EquipmentService;
import java.util.ArrayList;


public class EquipmentServiceImpl implements EquipmentService {

    private EquipmentDao equipmentDao = (EquipmentDao) DaoFactory.getInstance().getDao(DaoFactory.DaoTypes.EQUIPMENT);

    @Override
    public String saveEquipment(EquipmentDto equipmentDto) throws Exception {
        EquipmentEntity entity = getEquipmentEntity(equipmentDto);
        return equipmentDao.save(entity) ? "Success" : "Fail";
    }

    @Override
    public String updateEquipment(EquipmentDto equipmentDto) throws Exception {
        EquipmentEntity entity = getEquipmentEntity(equipmentDto);
        return equipmentDao.update(entity) ? "Success" : "Fail";
    }

    @Override
    public String deleteEquipment(String equipmentId) throws Exception {
        return equipmentDao.delete(equipmentId) ? "Success" : "Fail";
    }

    @Override
    public EquipmentDto searchEquipment(String equipmentId) throws Exception {
        EquipmentEntity equipmentEntity = equipmentDao.search(equipmentId);
        if (equipmentEntity != null) {
            return getEquipmentDto(equipmentEntity);
        }
        return null;
    }

    @Override
    public ArrayList<EquipmentDto> getAll() throws Exception {
        ArrayList<EquipmentDto> dtos = new ArrayList<>();
        ArrayList<EquipmentEntity> equipmentEntities = equipmentDao.getAll();

        for (EquipmentEntity entity : equipmentEntities) {
            dtos.add(getEquipmentDto(entity));
        }

        return dtos;
    }

    private EquipmentEntity getEquipmentEntity(EquipmentDto dto) {
        return new EquipmentEntity(
                dto.getEquipmentId(),
                dto.getCategoryId(),
                dto.getBranchId(),
                dto.getBrand(),
                dto.getModel(),
                dto.getPurchaseYear(),
                dto.getDailyBasePrice(),
                dto.getSecurityDepositAmount(),
                dto.getCurrentStatus()
        );
    }

    private EquipmentDto getEquipmentDto(EquipmentEntity entity) {
        return new EquipmentDto(
                entity.getEquipmentId(),
                entity.getCategoryId(),
                entity.getBranchId(),
                entity.getBrand(),
                entity.getModel(),
                entity.getPurchaseYear(),
                entity.getDailyBasePrice(),
                entity.getSecurityDepositAmount(),
                entity.getCurrentStatus()
        );
    }
}    
