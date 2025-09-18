package com.sp.week1.assign1.volume;

import java.util.InputMismatchException;

import java.util.Scanner;

public class VolumeConvertor {
    private static final double US_GALLONS_PER_LITER = 0.264172;
    private Scanner sc;

    public VolumeConvertor(Scanner sc) {
        this.sc = sc;
    }

    public double litersToGallonsConvertor() {
    	
        while (true) {
            try {
                System.out.print("Enter value in Liters for conversion => ");
                double liters = sc.nextDouble();

                if (liters < 0) {
                    System.out.println("Invalid Input. Value must be >= 0.");
                    continue;
                }

                double literToGallon = liters * US_GALLONS_PER_LITER;
                
                sc.nextLine();
                
                return literToGallon;
                
            } catch (InputMismatchException e) {
                System.out.println("Invalid Input. Please Enter Double value to proceed => ");
                sc.next();
            }
        }
    }
}
