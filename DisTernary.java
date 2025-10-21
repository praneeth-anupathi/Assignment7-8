package com.codegnan.controlstatements;

import java.util.Scanner;

public class DisTernary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner (System.in);
		System.out.println("enter amount ");
		int amount=sc.nextInt();
		double discount=(amount>=1000)? amount*0.8:(amount>500)? amount*0.9:amount;
		System.out.println(discount);
		sc.close();
	}

}
