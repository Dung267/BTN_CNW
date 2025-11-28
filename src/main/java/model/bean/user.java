package model.bean; 

public class user {
    private int userId;           // int(11) - Khóa chính
    private String username;      // varchar(255) - Tên đăng nhập
    private String password;      // char(60) - Mật khẩu đã mã hóa
    private String fullname;      // varchar(255) - Họ và tên
    private int role;             // int(11) - Quyền hạn
    private boolean isActive;     // tinyint(1) được ánh xạ thành boolean
    private int actiontime;       // int(11) - Thời gian hoạt động (Timestamp)

    public user() {
    }
    
    
    public user(int userId, String username, String password, String fullname, int role, boolean isActive, int actiontime) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.fullname = fullname;
        this.role = role;
        this.isActive = isActive;
        this.actiontime = actiontime;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }
    
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }
    
    public int getRole() {
        return role;
    }

    public void setRole(int role) {
        this.role = role;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean isActive) {
        this.isActive = isActive;
    }

    public int getActiontime() {
        return actiontime;
    }

    public void setActiontime(int actiontime) {
        this.actiontime = actiontime;
    }

    @Override
    public String toString() {
        return "User{" +
               "userId=" + userId +
               ", username='" + username + '\'' +
               ", fullname='" + fullname + '\'' +
               ", role=" + role +
               ", isActive=" + isActive +
               ", actiontime=" + actiontime +
               '}';
    }
}