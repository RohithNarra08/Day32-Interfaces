package com.interfaces;

import java.util.Scanner;

public class MainCharger {

	public  static void main(String[] args) {
		
		AndroidCharger samsung=new SamsugCharger();
		IphoneCharger iphonecharger=new ChargingAdapter(samsung);
		
		iphonecharger.chargeIphone();

	}

}
