package com.interfaces;

public class ChargingAdapter implements IphoneCharger{
	AndroidCharger androidcharger;
	
	ChargingAdapter( AndroidCharger androidcharger){
		this.androidcharger=androidcharger;
	}

	public void chargeIphone() {
		
		System.out.println("Converting android to iphone charger");
		// TODO Auto-generated method stub
		androidcharger.chargeandroid();
	}

}
