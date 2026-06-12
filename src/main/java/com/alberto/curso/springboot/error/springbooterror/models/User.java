package com.alberto.curso.springboot.error.springbooterror.models;

public class User {

    private int id;
    private String name;
    private String lastname;

    private Role role;


    public User() {
    }

    public User(int id, String name, String lastname) {
        this.id=id;
        this.name = name;
        this.lastname = lastname;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Role getRole() {
        return role;
    }

//    public String getRoleName() {
//        if (role != null) {
//            return role.getName();
//        }
//        return null;
//    }

    public void setRole(Role role) {
        this.role = role;
    }
}
