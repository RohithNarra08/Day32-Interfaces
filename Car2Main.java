package com.interfaces;

import java.util.Scanner;

public class Car2Main {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		String cmd=sc.nextLine();
		Car2 car=new Car2(cmd);
		
		if (cmd.equalsIgnoreCase("move")) {
            System.out.println(car.move());
        } else if (cmd.equalsIgnoreCase("stop")) {
            System.out.println(car.stop());
        }

	}

}
