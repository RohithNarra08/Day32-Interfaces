package com.interfaces;

public class MultipleInterfaceDemo {

	public static void main(String[] args) {
		Human h=new Human("Rohith");
		Robot R=new Robot("R2D2");
		System.out.println("==============Human daily routine=====================");
		h.showStatus();
		h.work();
		h.work();
		h.takeRest();
		h.eat();
		h.work();
		h.sleep();
		h.wakeUp();
		h.showStatus();
		System.out.println("================Robot daily routine==================");
		R.work();
		R.work();
		R.work();
		R.work();
		R.work();
		R.work();
		R.takeRest();
		R.charge();
		
	}

}
