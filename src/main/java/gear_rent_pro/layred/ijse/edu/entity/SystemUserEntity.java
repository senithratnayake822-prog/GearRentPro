package gear_rent_pro.layred.ijse.edu.entity;

public class SystemUserEntity {
    private Integer userId;
    private String username;
    private String passwordHash;
    private String role; // Admin, Branch Manager, Staff
    private Integer branchId; // NULL for Admin
    
    public SystemUserEntity() {}
    
    public SystemUserEntity(Integer userId, String username, String passwordHash, String role, Integer branchId) {
        this.userId = userId;
        this.username = username;
        this.passwordHash = passwordHash;
        this.role = role;
        this.branchId = branchId;
    }
    // Getters
    public Integer getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public String getRole() {
        return role;
    }

    public Integer getBranchId() {
        return branchId;
    }

    // Setters
    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setBranchId(Integer branchId) {
        this.branchId = branchId;
    }

    // toString Method
    @Override
    public String toString() {
        return "SystemUserEntity{" +
                "userId=" + userId +
                ", username='" + username + '\'' +
                ", passwordHash='[PROTECTED]'" + 
                ", role='" + role + '\'' +
                ", branchId=" + branchId +
                '}';
    }

}
