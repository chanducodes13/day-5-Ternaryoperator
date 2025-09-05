package com.codegnan.javafundamentals;

import java.util.Scanner;

public class TernaryOperatorExample {

	public static void main(String[] args) {
		Scanner Scanner=new Scanner(System.in);
		System.out.println("enter your age:");
		int age = Scanner.nextInt();
		String result=age>=18?"major":"minor";
		System.out.println(result);
		
	    System.out.println("enter your number:");
	    int number = Scanner.nextInt();
	    String result1=number>0?"positive":"negative";
	    System.out.println(result1);
	    
	    System.out.println("enter your required number:");
	    int number1 = Scanner.nextInt();
	    String result2=number1%2==0?"even":"odd";
	    System.out.println(result2);
	    
	    System.out.println("enter your year:");
	    int year = Scanner.nextInt();
	    String result3=year%4==0?"leap year":"non leap year";
	    System.out.println(result3);
	    
	    System.out.println("enter your marks:");
	    int marks = Scanner.nextInt();
	    String result4=marks>35?"pass":"fail";
	    System.out.println(result4);
	    
	    System.out.println("enter your number x:");
	    int numx = Scanner.nextInt();
	    System.out.println("enter your number y:");
	    int numy = Scanner.nextInt();
	    int result5=numx>numy?numx:numy;
	    System.out.println("the greatest number:"+result5);
	    
	    System.out.println("enter your desired number:");
	    int numbera = Scanner.nextInt();
	    String result6 = (numbera%3==0 && numbera%5==0)?"divisible by 3 and 5":"not divisible by 3 and 5";
	    System.out.println(numbera +" is "+result6);
	    
	    System.out.println("enter your bill amount:");
	    int bill = Scanner.nextInt();
	    double result7 = bill>10000?bill-bill*0.10:bill;
	    System.out.println("the bill amount is:"+result7);
		Scanner.close();
		}
}



//eligible to vote
//positive or not
//leap year or not
//even or odd
//greatest of two number
//student pass or fail
//number divisible by both 3 and 5
//your shopping bills is more than 10k apply 10% discount
