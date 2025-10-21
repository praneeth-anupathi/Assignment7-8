package com.codegnan.controlstatements;

import java.util.Scanner;

public class BasicIfDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
        System.out.println(" enter a number :");
        int amount = sc.nextInt();
        if(amount<=1000) {
        	System.out.println("remaining balance is: "+ (1000-amount));
        	
        }else {
        System.out.println("insufficient funds");
        }
        sc.close();
	}

}
