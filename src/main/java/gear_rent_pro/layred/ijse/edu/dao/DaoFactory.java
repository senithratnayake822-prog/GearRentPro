package gear_rent_pro.layred.ijse.edu.dao;

import gear_rent_pro.layred.ijse.edu.dao.custom.impl.BranchDaoImpl;
import gear_rent_pro.layred.ijse.edu.dao.custom.impl.CustomerDaoImpl;
import gear_rent_pro.layred.ijse.edu.dao.custom.impl.EquipmentCategoryDaoImpl;
import gear_rent_pro.layred.ijse.edu.dao.custom.impl.EquipmentDaoImpl;
import gear_rent_pro.layred.ijse.edu.dao.custom.impl.MembershipConfigDaoImpl;
import gear_rent_pro.layred.ijse.edu.dao.custom.impl.RentalDaoImpl;
import gear_rent_pro.layred.ijse.edu.dao.custom.impl.ReservationDaoImpl;
import gear_rent_pro.layred.ijse.edu.dao.custom.impl.SystemUserDaoImpl;

public class DaoFactory {
    private static DaoFactory daoFactory;
    
    private DaoFactory(){
        
    }
    
    public static DaoFactory getInstance(){
        if(daoFactory == null){
            daoFactory = new DaoFactory();
        }
        return daoFactory;
    } 
    
    public SuperDao getDao(DaoTypes type){
        switch (type) {
            case CUSTOMER:
                return new CustomerDaoImpl();
            case BRANCH:
                return new BranchDaoImpl();
            case EQUIPMENT:
                return new EquipmentDaoImpl();
            case EQUIPMENT_CATEGORY:
                return new EquipmentCategoryDaoImpl();
            case MEMBERSHIP_CONFIG:
                return new MembershipConfigDaoImpl();
            case RESERVATION:
                return new ReservationDaoImpl();
            case RENTAL:
                return new RentalDaoImpl();
            case RENTAL_SETTLEMENT:
                return new RentalSettlementDaoImpl();
            case SYSTEM_USER:
                return new SystemUserDaoImpl();
            default:
                throw new AssertionError();
        }
    }
    
    public enum DaoTypes{
        CUSTOMER, BRANCH, EQUIPMENT, EQUIPMENT_CATEGORY, 
        MEMBERSHIP_CONFIG, RESERVATION, RENTAL, 
        RENTAL_SETTLEMENT, SYSTEM_USER
    }
}
