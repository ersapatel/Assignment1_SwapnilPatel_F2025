package com.sp.week1.assign1.Driver;

import java.util.Scanner;

import com.sp.week1.assign1.grade.GradeCalculation;

import com.sp.week1.assign1.measure.DistanceConvertor;

import com.sp.week1.assign1.volume.VolumeConvertor;

import com.sp.week1.assign1.currency.CurrencyConvertor;


public class DriverMain {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		
		// Part A for Grade Calculation
		GradeCalculation gradeCalculation = new GradeCalculation(sc);
		System.out.println("Your overall grade for the subjects entered is: " + gradeCalculation.GradeCalc());
		
		// Part B for Distance converter Miles to Kilometer
		DistanceConvertor distanceConvertor = new DistanceConvertor(sc);
		System.out.println("Your output miles are =>>  " + distanceConvertor.kmsToMilesConvertor());
		
		// Part C for liters to Gallon
		VolumeConvertor volumeConvertor = new VolumeConvertor(sc);
		System.out.println("Converted Gallon Amount =>  " + volumeConvertor.litersToGallonsConvertor());
		
		// Part D for Currency Conversion from CAD to USD
		CurrencyConvertor conv = new CurrencyConvertor(sc);
		System.out.printf("Converted USD Amount =>  "+ conv.CADtoUSDConvertor());
		
		sc.close();

	}

}
