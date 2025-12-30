package gear_rent_pro.layred.ijse.edu.service.custom.impl;

import gear_rent_pro.layred.ijse.edu.dao.DaoFactory;
import gear_rent_pro.layred.ijse.edu.dao.custom.CustomerDao;
import gear_rent_pro.layred.ijse.edu.dto.CustomerDto;
import gear_rent_pro.layred.ijse.edu.entity.CustomerEntity;
import gear_rent_pro.layred.ijse.edu.service.custom.CustomerService;
import java.util.ArrayList;



public class CustomerServiceImpl implements CustomerService {

    private CustomerDao customerDao = (CustomerDao) DaoFactory.getInstance().getDao(DaoFactory.DaoTypes.CUSTOMER);

    @Override
    public String saveCustomer(CustomerDto customerDto) throws Exception {
        CustomerEntity entity = getCustomerEntity(customerDto);
        return customerDao.save(entity) ? "Success" : "Fail";
    }

    @Override
    public String updateCustomer(CustomerDto customerDto) throws Exception {
        CustomerEntity entity = getCustomerEntity(customerDto);
        return customerDao.update(entity) ? "Success" : "Fail";
    }

    @Override
    public String deleteCustomer(String customerId) throws Exception {
        return customerDao.delete(customerId) ? "Success" : "Fail";
    }

    @Override
    public CustomerDto searchCustomer(String customerId) throws Exception {
        CustomerEntity customerEntity = customerDao.search(customerId);
        if (customerEntity != null) {
            return getCustomerDto(customerEntity);
        }
        return null;
    }

    @Override
    public ArrayList<CustomerDto> getAll() throws Exception {
        ArrayList<CustomerDto> dtos = new ArrayList<>();
        ArrayList<CustomerEntity> customerEntities = customerDao.getAll();

        for (CustomerEntity entity : customerEntities) {
            dtos.add(getCustomerDto(entity));
        }

        return dtos;
    }

    /**
     * Converts DTO to Entity (Forward Mapping)
     */
    private CustomerEntity getCustomerEntity(CustomerDto dto) {
        return new CustomerEntity(
                dto.getCustomerId(),
                dto.getName(),
                dto.getNicPassport(),
                dto.getContactNo(),
                dto.getEmail(),
                dto.getAddress(),
                dto.getMembershipLevelId()
        );
    }

    /**
     * Converts Entity to DTO (Reverse Mapping)
     */
    private CustomerDto getCustomerDto(CustomerEntity entity) {
        return new CustomerDto(
                entity.getCustomerId(),
                entity.getName(),
                entity.getNicPassport(),
                entity.getContactNo(),
                entity.getEmail(),
                entity.getAddress(),
                entity.getMembershipLevelId()
        );
    }
}