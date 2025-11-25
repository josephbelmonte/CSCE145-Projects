// Joseph Belmonte Algorithmic design 1 


package lab03;

import java.util.Scanner;

public class Lab03tempAverager {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		double[] temps = new double[10];
		
		System.out.println("Enter the temperatures for 10 days:");
		for (int i = 0; i < temps.length; i++) { 
			System.out.println("Day " + (i+1) + ": ");
			temps[i] = sc.nextDouble();
		}
		double sum = 0;
		for (int i = 0; i < temps.length; i++) { 
			sum += temps[i];
		}
		
		double average = sum / temps.length;
		
		System.out.println("\nAverage temperature: " + average);
		System.out.println("\nTemperatures strictly below average:");
		boolean foundBelow = false;
		
		for (int i = 0; i < temps.length; i++) { 
			if (temps[i] < average) { 
				System.out.println("Day " +  (i + 1) + ": " + temps[i]);
				foundBelow = true;
			}
		}
		if (!foundBelow) { 
			System.out.println("None of the days were below average.");
		}
		
		sc.close();
	}

}
