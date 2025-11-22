package com.interfaces;

public class Checker implements PassworChecker {

	@Override
	public String checklength(String password) {
		return("length"+password.length());
		
	}

	@Override
	public String checkcomplexity(String password) {
		if(password.length()<8) {
			return "Weak";
		}else {
			if(password.length()==8) {
				return "Medium";
		}else {
			return "Strong";
			
		}
			
		}
		
	}

}