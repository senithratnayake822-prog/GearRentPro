package gear_rent_pro.layred.ijse.edu.service.custom.impl;

import gear_rent_pro.layred.ijse.edu.dao.DaoFactory;
import gear_rent_pro.layred.ijse.edu.dao.custom.BranchDao;
import gear_rent_pro.layred.ijse.edu.dto.BranchDto;
import gear_rent_pro.layred.ijse.edu.entity.BranchEntity;
import gear_rent_pro.layred.ijse.edu.service.custom.BranchService;
import java.util.ArrayList;


public class BranchServiceImpl implements BranchService {

    private BranchDao branchDao = (BranchDao) DaoFactory.getInstance().getDao(DaoFactory.DaoTypes.BRANCH);

    @Override
    public String saveBranch(BranchDto branchDto) throws Exception {
        BranchEntity entity = getBranchEntity(branchDto);
        return branchDao.save(entity) ? "Success" : "Fail";
    }

    @Override
    public String updateBranch(BranchDto branchDto) throws Exception {
        BranchEntity entity = getBranchEntity(branchDto);
        return branchDao.update(entity) ? "Success" : "Fail";
    }

    @Override
    public String deleteBranch(String branchId) throws Exception {
        return branchDao.delete(branchId) ? "Success" : "Fail";
    }

    @Override
    public BranchDto searchBranch(String branchId) throws Exception {
        BranchEntity branchEntity = branchDao.search(branchId);
        if (branchEntity != null) {
            return getBranchDto(branchEntity);
        }
        return null;
    }

    @Override
    public ArrayList<BranchDto> getAll() throws Exception {
        ArrayList<BranchDto> dtos = new ArrayList<>();
        ArrayList<BranchEntity> branchEntities = branchDao.getAll();

        for (BranchEntity entity : branchEntities) {
            dtos.add(getBranchDto(entity));
        }

        return dtos;
    }

    private BranchEntity getBranchEntity(BranchDto dto) {
        return new BranchEntity(
                dto.getBranchId(),
                dto.getName(),
                dto.getAddress(),
                dto.getContactNo()
        );
    }

    private BranchDto getBranchDto(BranchEntity entity) {
        return new BranchDto(
                entity.getBranchId(),
                entity.getName(),
                entity.getAddress(),
                entity.getContactNo()
        );
    }
}
