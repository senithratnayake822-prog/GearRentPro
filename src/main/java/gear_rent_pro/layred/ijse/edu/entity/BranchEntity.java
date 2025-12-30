package gear_rent_pro.layred.ijse.edu.entity;

public class BranchEntity {
    private Integer branchId;
    private String name;
    private String address;
    private String contactNo;
    
    public BranchEntity() {}
    
    public BranchEntity(Integer branchId, String name, String address, String contactNo) {
        this.branchId = branchId;
        this.name = name;
        this.address = address;
        this.contactNo = contactNo;
    }
    // Getters
    public Integer getBranchId() {
        return branchId;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getContactNo() {
        return contactNo;
    }

    // Setters
    public void setBranchId(Integer branchId) {
        this.branchId = branchId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setContactNo(String contactNo) {
        this.contactNo = contactNo;
    }

    // toString Method
    @Override
    public String toString() {
        return "Branch{" +
                "branchId=" + branchId +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", contactNo='" + contactNo + '\'' +
                '}';
    }
}
