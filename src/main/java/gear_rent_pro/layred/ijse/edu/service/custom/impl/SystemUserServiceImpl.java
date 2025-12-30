package gear_rent_pro.layred.ijse.edu.service.custom.impl;

import gear_rent_pro.layred.ijse.edu.dao.DaoFactory;
import gear_rent_pro.layred.ijse.edu.dao.custom.SystemUserDao;
import gear_rent_pro.layred.ijse.edu.dto.SystemUserDto;
import gear_rent_pro.layred.ijse.edu.entity.SystemUserEntity;
import gear_rent_pro.layred.ijse.edu.service.custom.SystemUserService;
import java.util.ArrayList;


public class SystemUserServiceImpl implements SystemUserService {

    private SystemUserDao systemUserDao = (SystemUserDao) DaoFactory.getInstance().getDao(DaoFactory.DaoTypes.SYSTEM_USER);

    @Override
    public String saveUser(SystemUserDto systemUserDto) throws Exception {
        SystemUserEntity entity = getSystemUserEntity(systemUserDto);
        return systemUserDao.save(entity) ? "Success" : "Fail";
    }

    @Override
    public String updateUser(SystemUserDto systemUserDto) throws Exception {
        SystemUserEntity entity = getSystemUserEntity(systemUserDto);
        return systemUserDao.update(entity) ? "Success" : "Fail";
    }

    @Override
    public String deleteUser(String userId) throws Exception {
        return systemUserDao.delete(userId) ? "Success" : "Fail";
    }

    @Override
    public SystemUserDto searchUser(String userId) throws Exception {
        SystemUserEntity entity = systemUserDao.search(userId);
        if (entity != null) {
            return getSystemUserDto(entity);
        }
        return null;
    }

    @Override
    public ArrayList<SystemUserDto> getAll() throws Exception {
        ArrayList<SystemUserDto> dtos = new ArrayList<>();
        ArrayList<SystemUserEntity> entities = systemUserDao.getAll();

        for (SystemUserEntity entity : entities) {
            dtos.add(getSystemUserDto(entity));
        }

        return dtos;
    }

    /**
     * Converts DTO to Entity (Forward Mapping)
     */
    private SystemUserEntity getSystemUserEntity(SystemUserDto dto) {
        return new SystemUserEntity(
                dto.getUserId(),
                dto.getUsername(),
                dto.getPasswordHash(),
                dto.getRole(),
                dto.getBranchId()
        );
    }

    /**
     * Converts Entity to DTO (Reverse Mapping)
     */
    private SystemUserDto getSystemUserDto(SystemUserEntity entity) {
        return new SystemUserDto(
                entity.getUserId(),
                entity.getUsername(),
                entity.getPasswordHash(),
                entity.getRole(),
                entity.getBranchId()
        );
    }
}
