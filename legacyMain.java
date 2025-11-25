package com.interfaces;

import java.util.Scanner;

public class legacyMain {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String message=sc.next();
		
		LegacyPrinter legacy=new LegacyPrinter();
		ModernPrinter printer=new PrinterAdapter(legacy);
		
		printer .printModern(message);

	}

}
