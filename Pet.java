/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.petadoptionmanagementsystem;

/**
 *
 * @author arifm
 */
//Object Class(Encapsulation) to tores the data Privately
public class Pet {
    
    private String id;
    private String name;
    private String type;
    private String  age;

    public Pet(String id, String name, String type, String age) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.age = age;
    }
    @Override
    public String toString() {
        return id + "," + name + "," + type + "," + age;
    }
    public String getId() 
    {
        return id;
    }
    public String getName() {
    return name;
}

   public String getType() {
    return type;
}

  public String getAge() {
    return age;
}     
}

