package com.auction.client.model;

import com.auction.client.Enum.SystemRole;
import com.auction.client.Enum.AccountStatus;

public class User extends BaseEntity {
    private String username;
    private String passwordHash;
    private String email;
    private SystemRole systemRole;
    private AccountStatus accountStatus;

    public User(Long id, String username, String passwordHash, String email, SystemRole systemRole) {
        //super(id);
        this.username = username;
        this.passwordHash = passwordHash;
        this.email = email;
        this.systemRole = systemRole;
        this.accountStatus = accountStatus;
    }

    //GETTER
    public String getUsername() {
        return this.username;
    }

    public String getPasswordHash() {
        return this.passwordHash;
    }

    public String getEmail() {
        return this.email;
    }

    public SystemRole getSystemRole() {
        return this.systemRole;
    }

    public AccountStatus getAccountStatus() {
        return this.accountStatus;
    }

    //SETTER
    public void setUsername(String username) {
        this.username = username;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setSystemRole(SystemRole systemRole) {
        this.systemRole = systemRole;
    }

    public void setAccountStatus(AccountStatus accountStatus) {
        this.accountStatus = accountStatus;
    }

    public void login() {
        if (this.accountStatus == AccountStatus.BANNED) {
            System.out.println("Tài khoản '" + username + "' đã bị khoá. Không thể đăng nhập!");
        } else {
            System.out.println("Người dùng '" + username + "' đăng nhập thành công.");
        }
    }

    public void logout() {
        System.out.println("Người dùng '" + username + "' đã đăng xuất.");
    }

    // Kiểm tra xem người dùng có quyền quản trị không (ADMIN -> true, ngược lại false)
    public boolean isAdmin() {
        boolean check = false;
        if (this.systemRole == SystemRole.ADMIN) {
            check = true;
        }
        return check;
    }
}
