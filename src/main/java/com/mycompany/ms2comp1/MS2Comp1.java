/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ms2comp1;

import java.util.Scanner;
import java.io.*;
public class MS2Comp1 {
  static void print(String word){
    System.out.print(word);}
    static void println(String word){
    System.out.println(word);}
    static void print(int num1){
    System.out.print(num1);}
    public static void main(String[] args) {
        
        String empFile = "_MotorPH_Employee Data - Employee Details.csv";
        
        
        
        Scanner s = new Scanner(System.in);
        boolean runMain = true; 
        
        while (runMain) {
            print("Enter Username: ");
            String Username = s.nextLine();
            
            print("Enter Password: ");
            String Password = s.nextLine();
            println("----------------");
            
            switch (Username + Password) {
                case "employee12345": {
                  
                    boolean runSub = true;
                    while (runSub) {
                        println("1 Enter Employee No.");
                        println("2 Exit the program.");
                        print("Choose Options: ");
                        String Options = s.nextLine();
                        switch(Options){
                            case "1" : 
                                println("----------------");
                                print("Enter EmployeeNo: ");
                                String Userinput = s.nextLine();
                                String empNo = "";
                                String firstName = "";
                                String lastName = "";
                                String birthday = "";
                                boolean found = false;
                                try (BufferedReader br = new BufferedReader(new FileReader(empFile))) {

                                    br.readLine();
                                    String line;

                                    while ((line = br.readLine()) != null) {
                                        String[] values = line.split(",");

                                        if (values[0].equals(Userinput)) {
                                            empNo = values[0];
                                            firstName = values[1];
                                            lastName = values[2];
                                            birthday = values[3];
                                            found = true;
                                            break;
                                        }
                                    }

                                } catch (IOException e) {
                                    System.out.println("Error reading file.");
                                }

                                if (found) {
                                    println("----------------------------------");
                                    println("Employee # : " + empNo);
                                    println("Employee Name : " + lastName + ", " + firstName);
                                    println("Birthday : " + birthday);
                                    println("----------------------------------");
                                    runSub = false;
                                    
                                    break;
                                } 

                                 else {
                                    println("Employee not found.");
                                } 
                                break;
                                
                           case "2":
                               runSub = false;
                               println("----------------");
                               break;
                           default:
                               println("----------------");
                            
                               
                           
                            
                        
                        }   
                           
                    } 
                    
                        
                        
                    
                 
                    break;
                } 
                case "payroll_staff12345": {
                    boolean runSub2 = true;
                    while (runSub2){
                        println("===Options=== ");
                        println(" 1 One Employee ");
                        println(" 2 All Employee ");
                        println(" 3 Exit Program ");
                        print("Choose Option: ");
                        String Userinput = s.nextLine();
                        
                        switch(Userinput){
                            
                            case "1" :
                                boolean runsub3 = true;
                                while (runsub3){
                                    print(" Enter employee No: ");
                                    String EID = s.nextLine();
                                    
                                    switch(EID) {
                                        default: 
                                            println("Under Maintenance");
                                            println("----------------");
                                    }
                                    
                                }
                                break;
                            case "2" :
                                println("under Maintenace");
                                break;
                            case "3": 
                                runSub2 = false;
                                
                                println("----------------");
                                break;
                            default:
                                println("----------------");
                              
                            
                            
                        }
                    
                    }
                
                }break;
                default:
                     println("Invalid Username or Password!");
                        println("----------------");
            }
        } s.close();
    }   
    
}    