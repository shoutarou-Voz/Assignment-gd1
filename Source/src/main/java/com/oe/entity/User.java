package com.oe.entity;

import java.io.Serializable;

/**
 * Entity: User
 * Ánh xạ với bảng User trong CSDL
 * Dùng cho cả khách hàng và nhân viên quản trị
 */
public class User implements Serializable {

    private String id;        // UUID
    private String username;
    private String password;
    private String email;
    private String fullname;
    private boolean admin;    // true = Admin, false = Customer
    private boolean active;

    public User() {}

    public User(String id, String username, String password,
                String email, String fullname, boolean admin, boolean active) {
        this.id       = id;
        this.username = username;
        this.password = password;
        this.email    = email;
        this.fullname = fullname;
        this.admin    = admin;
        this.active   = active;
    }

    // ---- Getters & Setters ----

    public String getId()                   { return id; }
    public void   setId(String id)          { this.id = id; }

    public String getUsername()             { return username; }
    public void   setUsername(String u)     { this.username = u; }

    public String getPassword()             { return password; }
    public void   setPassword(String p)     { this.password = p; }

    public String getEmail()                { return email; }
    public void   setEmail(String e)        { this.email = e; }

    public String getFullname()             { return fullname; }
    public void   setFullname(String f)     { this.fullname = f; }

    public boolean isAdmin()                { return admin; }
    public void    setAdmin(boolean a)      { this.admin = a; }

    public boolean isActive()               { return active; }
    public void    setActive(boolean a)     { this.active = a; }

    @Override
    public String toString() {
        return "User{id='" + id + "', username='" + username + "', admin=" + admin + "}";
    }
}
