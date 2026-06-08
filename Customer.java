/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.petadoptionmanagementsystem;

/**
 *
 * @author arifm
 */
public class Customer {
    private String custID;
    private String name;
    private String phone;
   
    public Customer(String custID, String name, String phone) {
        this.custID = custID;
        this.name = name;
        this.phone = phone;
    }
    @Override
    public String toString() {
        return custID + "," + name + "," + phone;
    }
    public String getCustID() 
    { 
        return custID;
    }
    public String getName() 
    {
        return name; 
    }
    public String getPhone()
    { 
        return phone;
    }
}
