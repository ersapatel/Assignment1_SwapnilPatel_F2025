package com.sp.week1.assign1.currency;


import java.util.InputMismatchException;
import java.util.Scanner;

public class CurrencyConvertor {
	
	private Scanner sc;
	
	public CurrencyConvertor(Scanner sc) {
		this.sc = sc;
	}
	
	public double CADtoUSDConvertor() {
		
		double convertedDollars = 0;
		
		while(true) {
			try {
				System.out.println("Enter Candaina Dollar Amount => ");
				double cadAmount = sc.nextDouble();
				
				System.out.println("Enter google exchange Rate for CAD to USD => ");
				double exchangeRate = sc.nextDouble();
				
				convertedDollars = cadAmount * exchangeRate;
				
				sc.nextLine();
				break;
			} catch (InputMismatchException e) {
			   System.out.println("Enter valid amount or Exchange Rate");
			   sc.next();
			}
		}
		
		return convertedDollars;
	}

}
