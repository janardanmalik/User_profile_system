package com.example.demo.model;
import jakarta.persistence.*;

@Entity
@Table(name="users")
public class User{
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int id;
    private String name;
    private String email;
    boolean isActive;


    public User() {
    }

    public User(int id,String name,String email){
        this.id=id;
        this.name=name;
        this.email=email;
        isActive=true;
    }
    //getter methods
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getEmail(){
        return email;
    }
    public void setId(int id){
    this.id=id;
    }
    public void setEmail(String email){
        this.email=email;
    }
    public void setName(String name){
        this.name=name;
    }
    public boolean setIsDeActive(){
    isActive=false;
    return isActive;
    }

}

