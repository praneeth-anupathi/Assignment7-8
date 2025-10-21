package com.codegnan.controlstatements;

import java.util.Scanner;

public class Grouping {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc =new Scanner(System.in);
        System.out.print("Enter age :");
        int age = sc.nextInt();
        String res = (age<12)? "child":(age<=19)? "teenager":(age<65)? "adult":"senior";
        System.out.println(res);
        sc.close();
	}

}
