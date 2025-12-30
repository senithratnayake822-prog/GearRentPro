package gear_rent_pro.layred.ijse.edu.service.custom.impl;

import gear_rent_pro.layred.ijse.edu.dao.DaoFactory;
import gear_rent_pro.layred.ijse.edu.dao.custom.MembershipConfigDao;
import gear_rent_pro.layred.ijse.edu.dto.MembershipConfigDto;
import gear_rent_pro.layred.ijse.edu.entity.MembershipConfigEntity;
import gear_rent_pro.layred.ijse.edu.service.custom.MembershipConfigService;
import java.util.ArrayList;


public class MembershipConfigServiceImpl implements MembershipConfigService {

    private MembershipConfigDao membershipConfigDao = (MembershipConfigDao) DaoFactory.getInstance().getDao(DaoFactory.DaoTypes.MEMBERSHIP_CONFIG);

    @Override
    public String saveMembershipConfig(MembershipConfigDto membershipConfigDto) throws Exception {
        MembershipConfigEntity entity = getMembershipConfigEntity(membershipConfigDto);
        return membershipConfigDao.save(entity) ? "Success" : "Fail";
    }

    @Override
    public String updateMembershipConfig(MembershipConfigDto membershipConfigDto) throws Exception {
        MembershipConfigEntity entity = getMembershipConfigEntity(membershipConfigDto);
        return membershipConfigDao.update(entity) ? "Success" : "Fail";
    }

    @Override
    public String deleteMembershipConfig(String levelId) throws Exception {
        return membershipConfigDao.delete(levelId) ? "Success" : "Fail";
    }

    @Override
    public MembershipConfigDto searchMembershipConfig(String levelId) throws Exception {
        MembershipConfigEntity entity = membershipConfigDao.search(levelId);
        if (entity != null) {
            return getMembershipConfigDto(entity);
        }
        return null;
    }

    @Override
    public ArrayList<MembershipConfigDto> getAll() throws Exception {
        ArrayList<MembershipConfigDto> dtos = new ArrayList<>();
        ArrayList<MembershipConfigEntity> entities = membershipConfigDao.getAll();

        for (MembershipConfigEntity entity : entities) {
            dtos.add(getMembershipConfigDto(entity));
        }

        return dtos;
    }

    private MembershipConfigEntity getMembershipConfigEntity(MembershipConfigDto dto) {
        return new MembershipConfigEntity(
                dto.getLevelId(),
                dto.getLevelName(),
                dto.getDiscountPercentage()
        );
    }

    private MembershipConfigDto getMembershipConfigDto(MembershipConfigEntity entity) {
        return new MembershipConfigDto(
                entity.getLevelId(),
                entity.getLevelName(),
                entity.getDiscountPercentage()
        );
    }
}