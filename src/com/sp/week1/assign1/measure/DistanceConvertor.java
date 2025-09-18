package com.sp.week1.assign1.measure;

import java.util.InputMismatchException;


import java.util.Scanner;

public class DistanceConvertor {
	private Scanner sc;
    double convertedMiles = 0;

    public DistanceConvertor(Scanner sc) {
        this.sc = sc;
    }

    public double kmsToMilesConvertor() {
        while (true) {
            try {
                System.out.println("Enter value in Kilometers => ");
                double kmValue = sc.nextDouble();

                if (kmValue < 0) {
                    System.out.println("Invalid Input. Value must be >= 0.");
                    continue;
                }

                convertedMiles = kmValue * 0.621371;
                sc.nextLine();
                break;
            } catch (InputMismatchException e) {
                System.out.println("Invalid Input. Please Enter Double value to proceed => ");
                sc.next();
            }
        }
        return convertedMiles;
    }

}
