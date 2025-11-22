package com.interfaces;

public class VehicleApp {

	public static void main(String[] args) {
		Car c1=new Harivardhan();
		c1.acclerate(15);
		c1.acclerate(50);
		c1.acclerate(120);
		c1.acclerate(60);
		c1.acclerate(10);
		c1.turnDirection("left");
		c1.acclerate(40);
		c1.acclerate(100);
		c1.turnDirection("right");
		c1.stop();
		c1.sunroof();
	}

}
