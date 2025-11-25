package com.interfaces;

public class Car2 implements Movable, Stoppable {
	String carName;
	Car2(String carName){
		super();
		this.carName=carName;
	}

	@Override
	public String stop() {

		return "Stopped";		
	}

	@Override
	public String move() {
		return "Moving";
		
	}

}
