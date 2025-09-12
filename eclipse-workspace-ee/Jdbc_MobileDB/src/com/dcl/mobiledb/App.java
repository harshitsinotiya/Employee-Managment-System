package com.dcl.mobiledb;

import java.util.Scanner;

import com.dcl.mobiledb.dao.MobileDao;

public class App {

	public static void main(String[] args) {
	

				        try {
		            Scanner sc = new Scanner(System.in);
		            int choice;  
		            MobileDao M1 = new  MobileDao();

		            do {
		                System.out.println("\n--- Mobie_db ---");
		                System.out.println("1. add_mobile");
		                System.out.println("2. find mobile by id");
		                System.out.println("3. find all mobile by brand  ");
		                System.out.println("4. update price by id");
		                System.out.println("5 delete mobile by model");
		                System.out.println("6 Exits");
		                System.out.print("Enter your choice: ");
		                choice = sc.nextInt();

		                switch (choice) {
		                    case 1:
		                    	M1.addMobile();
		                    	
		                        break;

		                    case 2:
		                    	M1.findMobileById();
		                     
		                        break;

		                    case 3:
		                           M1.findAllMobileByBrand();
		                        break;

		                    case 4:
		                            M1.updatedMobileById();
		                        break;
		                    case 5:
		                           M1.deleteMobileByModel();
		                        break;
		                    case 6:
		                    	System.out.println("exits the methods");
		                    	MobileDao.closeScanner();
		                    	break;

		                    default:
		                        System.out.println("Invalid choice! Please enter 1-4.");
		                }
		            } while (choice != 6);

		            sc.close();
		        } catch (Exception e) {
		            System.out.print(e.getMessage());
		        }
		    }
		}



