
package com.example.g11_project.g11_project.hafsa_2530458.model_class.user;

import java.io.Serializable;

public abstract class User implements Serializable {

    private final int id;
    private final String nid;
    private String name;
    private String phoneNo;
    private String email;
    private String password;
    private boolean active;


    public int getId() {
        return id;
    }

    public User(int id, long nid, String name, String phoneNo, String email, String password, boolean active) {
        this.id = id;
        this.name = name;
        this.phoneNo = phoneNo;
        this.email = email;
        this.password = password;
        this.active = active;
    }

    public String getNid() {
        return nid;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public String getEmail() {
        return email;
    }

    public boolean isActive() {
        return active;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", nid='" + nid + '\'' +
                ", name='" + name + '\'' +
                ", phoneNo='" + phoneNo + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", active=" + active +
                '}';
    }
}


