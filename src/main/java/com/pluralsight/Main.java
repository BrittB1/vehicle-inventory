package com.pluralsight;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //creating an array thats ready to hold 20 vehicles
        Vehicle [] inventory = new Vehicle[20];
        int vehicleCount = 0;

        // creating a new vehicle using constructor and sttores it in a slot within the array. increments counter
        inventory[0] = new Vehicle(12345,"Toyota Corolla","Corolla","purple",24000,13500);
        vehicleCount++;

        inventory[1] = new Vehicle(12347,"Ford ","Explorer","pink",9870,11000);
        vehicleCount++;

        inventory[2] = new Vehicle(12340,"Dodge Charger","Charger","yellow",3500,12000);
        vehicleCount++;

        inventory[3] = new Vehicle(12367,"Mystery","Machine","orange",5000,1500);
        vehicleCount++;

        inventory[4] = new Vehicle(12789,"Honda","Accord","blue",12000,6500);
        vehicleCount++;

        inventory[5] = new Vehicle(12457,"Jeep","Cherokee","green",7000,7689);
        vehicleCount++;


        boolean running = true;

        Scanner keyboard = new Scanner(System.in);


        do {
            System.out.println("Welcome to the Sunshine State Dealership! Please select an option by number: ");
            String option = keyboard.nextLine();

            switch (option) {
                case "1":
                    System.out.println("List all Vehicles");
                    break;
                case "2":
                    System.out.println("Search by Make/Model");
                    break;
                case "3":
                    System.out.println("Search by Price Range");
                    break;
                case "4":
                    System.out.println("Search by Color");
                    break;
                case "5":
                    System.out.println("Add a Vehicle");
                    break;
                case "6":
                    running = false;
                    System.out.println("Quit");
                    break;
            }
        }
        while (running);
    }
}
