package com.interfaces;

public class Harivardhan implements Car {

	@Override
	public void acclerate(int points) {
		if(points <=100 && points>=10) {
			System.out.println(" Fortuner Speed is:"+points);
		}
		
	}

	@Override
	public void turnDirection(String dir) {
		if(dir.equalsIgnoreCase("left")) {
			System.out.println("HArivardhan is turning left");
		}
		if(dir.equalsIgnoreCase("right")) {
			System.out.println("Harivardhan is turning right");
		}
		
	}

	@Override
	public void stop() {
		System.out.println("Harivardhan has stopped");
	}

	@Override
	public void sunroof() {
		System.out.println("Harivardhan looking out from sunroof");
		
	}

}
