/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bookmain;

/**
 *
 * @author acer 
 */

import java.util.ArrayList;        
import java.util.Scanner;        

public class BookMain {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);   // create scanner for input

        // create admin as an object under User Class, so later on, more users can be created if needed
        User admin = new User("chzehau", "1234");

        ///////////////////////////
        // LOGIN SYSTEM
        //////////////////////////
        System.out.print("Enter User ID: ");
        String id = sc.nextLine();             // read user input and stores it

        System.out.print("Enter Password: ");
        String pass = sc.nextLine();           // read user input and stores it

        // check login
        if (admin.login(id, pass)) {           // login returns true/false

            System.out.println("Login Successful!");

            ////////////////////////////
            // INVENTORY STORAGE
            ////////////////////////////
            ArrayList<Book> books = new ArrayList<>();
            // this stores multiple Book objects

            int choice;

            do {
                ////////////////////////////
                // MENU
                ////////////////////////////
                System.out.println("\n1. Add Book");
                System.out.println("2. View Books");
                System.out.println("3. Update Quantity");
                System.out.println("4. Delete Book");
                System.out.println("5. Exit");

                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine();                              // read current line and move to next line to clear buffer
                
                switch (choice) {

                    ////////////////////////////
                    // ADD BOOK
                    ////////////////////////////
                    case 1 :

                        System.out.print("Enter ID\t : ");
                        String bid = sc.nextLine();

                        System.out.print("Enter Name\t : ");
                        String bname = sc.nextLine();

                        System.out.print("Enter Quantity\t : ");
                        int qty = sc.nextInt();

                        books.add(new Book(bid, bname, qty));  // create new Book class object

                        System.out.println("Book added!");
                        
                        break;

                
                    ////////////////////////////
                    // VIEW BOOKS
                    ////////////////////////////
                    case 2:
                    
                        //.size() to get the array size and .get(i) to access each element
                        for (int i = 0; i < books.size(); i++) {
                            Book b = books.get(i);
                            System.out.println(
                                "Book ID\t\t : " + b.getId() + "\n" +
                                "Book Name\t : " + b.getName() + "\n" +
                                "Quantity\t : " + b.getQuantity()
                            );
                        }
                    break;

                    ////////////////////////////
                    // UPDATE QUANTITY
                    ////////////////////////////
                    case 3:

                        System.out.print("Enter Book ID\t\t : ");
                        String searchID = sc.nextLine();

                        //.size() to get the array size and .get(i) to access each element
                        for (int i = 0; i < books.size(); i++) {
                            Book b = books.get(i);
                            if (b.getId().equals(searchID)) {               // similar to if (b.getId() == searchID)

                                System.out.print("Enter new quantity\t : ");
                                int newQty = sc.nextInt();

                                b.setQuantity(newQty);   // use setter to update value
                                System.out.println("Updated!");
                            }
                        }
                        
                    break;
                

                    ////////////////////////////
                    // DELETE BOOK
                    ////////////////////////////
                    case 4:

                        System.out.print("Enter Book ID: ");
                        String deleteID = sc.nextLine();

                        //removeIf: a built-in function of ArrayList (remove book if ID matches by equals() )
                        //-> separates the variable from the action or condition to be performed
                        //A loop is ran inside .removeIf alrd, so (b -> b.getId().equals(deleteID)) automatically scan the whole arraly list
                        books.removeIf(b -> b.getId().equals(deleteID)); 
                        /*
                        same with:
                        for(int i=0 ; i < books.size() ; i++) {
                            Book b = books.get(i) ;
                            if(b.getId().equals(deleteID)) {
                                books.remove(i) ;   // Removes object at index i
                                i-- ;               // Adjust index because now all indexes beyond the deleted object decrease by 1
                        */
                        System.out.println("Deleted!");
                        
                    break;
                    
                    
                    case 5:
                        System.out.println("Exiting system!");
                    break;
                    
                    
                    default:
                        System.out.println("Invalid choice!");
                }

            } while (choice != 5); // true >> "do" again , false(choice==5) >> then exit loop

        } 
        
        else {
            System.out.println("Login Failed!");
        }

    sc.close();   // always close scanner only at the end
        
    }
    
    
}