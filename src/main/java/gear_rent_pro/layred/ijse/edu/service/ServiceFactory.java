package gear_rent_pro.layred.ijse.edu.service;

import gear_rent_pro.layred.ijse.edu.service.custom.impl.BranchServiceImpl;
import gear_rent_pro.layred.ijse.edu.service.custom.impl.CustomerServiceImpl;
import gear_rent_pro.layred.ijse.edu.service.custom.impl.EquipmentCategoryServiceImpl;
import gear_rent_pro.layred.ijse.edu.service.custom.impl.EquipmentServiceImpl;
import gear_rent_pro.layred.ijse.edu.service.custom.impl.MembershipConfigServiceImpl;
import gear_rent_pro.layred.ijse.edu.service.custom.impl.RentalServiceImpl;
import gear_rent_pro.layred.ijse.edu.service.custom.impl.RentalSettlementServiceImpl;
import gear_rent_pro.layred.ijse.edu.service.custom.impl.ReservationServiceImpl;
import gear_rent_pro.layred.ijse.edu.service.custom.impl.SystemUserServiceImpl;

public class ServiceFactory {
        private static ServiceFactory serviceFactory;
    
    private ServiceFactory(){}

    public static ServiceFactory getInstance(){
        if(serviceFactory == null){
            serviceFactory = new ServiceFactory();
        }
        return serviceFactory;
    }
    
    public SuperService getService(ServiceType type){
        switch (type) {
            case CUSTOMER:
                return new CustomerServiceImpl();
            case BRANCH:
                return new BranchServiceImpl();
            case EQUIPMENT:
                return new EquipmentServiceImpl();
            case EQUIPMENT_CATEGORY:
                return new EquipmentCategoryServiceImpl();
            case MEMBERSHIP_CONFIG:
                return new MembershipConfigServiceImpl();
            case RESERVATION:
                return new ReservationServiceImpl();
            case RENTAL:
                return new RentalServiceImpl();
            case RENTAL_SETTLEMENT:
                return new RentalSettlementServiceImpl();
            case SYSTEM_USER:
                return new SystemUserServiceImpl();
            default:
                return null;
        }
    }
    
    public enum ServiceType{
        CUSTOMER, BRANCH, EQUIPMENT, EQUIPMENT_CATEGORY, 
        MEMBERSHIP_CONFIG, RESERVATION, RENTAL, 
        RENTAL_SETTLEMENT, SYSTEM_USER
    }
}
