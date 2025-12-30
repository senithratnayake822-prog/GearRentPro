package gear_rent_pro.layred.ijse.edu.entity;

public class CustomerEntity {
    private Integer customerId;
    private String name;
    private String nicPassport;
    private String contactNo;
    private String email;
    private String address;
    private Integer membershipLevelId;
    
    public CustomerEntity() {}
    
    public CustomerEntity(Integer customerId, String name, String nicPassport, String contactNo, 
                   String email, String address, Integer membershipLevelId) {
        this.customerId = customerId;
        this.name = name;
        this.nicPassport = nicPassport;
        this.contactNo = contactNo;
        this.email = email;
        this.address = address;
        this.membershipLevelId = membershipLevelId;
    }
    // Getters
    public Integer getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getNicPassport() {
        return nicPassport;
    }

    public String getContactNo() {
        return contactNo;
    }

    public String getEmail() {
        return email;
    }

    public String getAddress() {
        return address;
    }

    public Integer getMembershipLevelId() {
        return membershipLevelId;
    }

    // Setters
    public void setCustomerId(Integer customerId) {
        this.customerId = customerId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNicPassport(String nicPassport) {
        this.nicPassport = nicPassport;
    }

    public void setContactNo(String contactNo) {
        this.contactNo = contactNo;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setMembershipLevelId(Integer membershipLevelId) {
        this.membershipLevelId = membershipLevelId;
    }

    // toString Method
    @Override
    public String toString() {
        return "Customer{" +
                "customerId=" + customerId +
                ", name='" + name + '\'' +
                ", nicPassport='" + nicPassport + '\'' +
                ", contactNo='" + contactNo + '\'' +
                ", email='" + email + '\'' +
                ", address='" + address + '\'' +
                ", membershipLevelId=" + membershipLevelId +
                '}';
    }
}
