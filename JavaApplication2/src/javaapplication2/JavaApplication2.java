/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication2;
import java.util.Scanner;
/**
 *
 * @author HP
 */
public class JavaApplication2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter the temperature in Celsius: ");
            double celsius = input.nextDouble();
            
            System.out.println("1. Convert to Kelvin");
            System.out.println("2. Convert to Fahrenheit");
            System.out.print("Enter your choice: ");
            int choice = input.nextInt();
            
            switch (choice) {
                case 1:
                    double kelvin = celsius + 273.15;
                    System.out.println("Temperature in Kelvin: " + kelvin);
                    break;
                case 2:
                    double fahrenheit = (celsius * 9 / 5) + 32;
                    System.out.println("Temperature in Fahrenheit: " + fahrenheit);
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}