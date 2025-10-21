package com.codegnan.controlstatements;

import java.util.Scanner;

public class Ticketpricing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter passenger");
		String passenger=sc.next();
		System.out.println("Enter time");
		String time=sc.next();
		System.out.println("membership");
		boolean isMember=true;
		double baseprice=5000;
		if(passenger.equalsIgnoreCase("child")) {
			baseprice *=0.5;
		}else {
			if(passenger.equalsIgnoreCase("senior")) {
				baseprice *=0.8;
			}else {
				if(passenger.equalsIgnoreCase("adult")) {
				}else {
					System.out.println("Invalid passenger type");
				}
			}
		}
		if(time.equalsIgnoreCase("early")) {
			baseprice*=0.9;
		}else {
			if(time.equalsIgnoreCase("normal")) {
				baseprice*=1;
			}else {
				if(time.equalsIgnoreCase("last-min")) {
					baseprice*=1.2;
				}else {
					System.out.println("Invalid booking time");
				}
			}
		}
        if(isMember) {
        	baseprice*=0.95;
        }
        System.out.println(baseprice);
        sc.close();
	}

}
