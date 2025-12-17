package com.example.demo.model;

public class UpdateUserRequest {
String name;
String email;
Integer id;    
public String getName(){
    return name;
}
public void setName(String name){
    this.name=name;
}
public String getEmail(){
    return email;
}
public void setEmail(String email){
    this.email=email;
}
public Integer getId(){
    return id;
}
public void setId(Integer id){
    this.id=id;
}
}
