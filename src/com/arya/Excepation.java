package com.arya;

import java.util.Scanner;

public class Excepation {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
		
		try {
		System.out.println("enter the first number:");
	                 int num1 = sc . nextInt();
	              System.out.println("Enter the secound number:");
	                 int num2 = sc.nextInt();
	                 
	                 int result = num1 / num2;
	                 //print the result
	    System.out.println("Result:" + result);
		} catch (ArithmeticException e)
	{		
	    System.out.println("Error Division by zero is not allowed.");
	    } catch ( Exception e) {
	    	 }
           
}

	
	}
