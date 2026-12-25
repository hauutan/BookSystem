/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bookmain;

/**
 *
 * @author acer
 */
public class Book {
    
    private String id;          
    private String name;           
    private int quantity;          

    // constructor with setter straight away inside
    public Book(String id, String name, int quantity) {
        this.id = id;              // setter
        this.name = name;          // setter
        this.quantity = quantity;  // setter
    }
    
    // setter (quantity)
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    
    // getter (id)
    public String getId() {
        return id;
    }

    // getter (name)
    public String getName() {
        return name;
    }

    // getter (quantity)
    public int getQuantity() {
        return quantity;
    }

}

    
