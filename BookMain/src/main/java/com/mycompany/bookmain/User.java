/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bookmain;

/**
 *
 * @author acer
 */
public class User {
    
    private String userID;         
    private String password;       

    // constructor
    public User(String userID, String password) {
        this.userID = userID;      // setter
        this.password = password;  // setter
    }

    // returns true or false
    public boolean login(String id, String pass) {

        // compare stored values with user input
        return userID.equals(id) && password.equals(pass);  // equals() = "==" in c++

        /* own notes
         && -->  examine (id) first, if correct, proceed with (pass)
        */
    }
}
