package com.interfaces;


	public class Robot implements Workable {
		private String model;
		private int batteryLevel;
		private boolean isWorking;
		Robot(String model){
			this.model=model;
			this.batteryLevel=100;
			this.isWorking=false;
		}
		@Override
		public void work() {
			// TODO Auto-generated method stub
			if(batteryLevel>10) {
				isWorking=true;
				batteryLevel-=15;
				System.out.println("Robot "+model+ " is working. battery"+batteryLevel);
			}else {
				System.out.println("Robot "+model+ " needs Charging");
			}
		}

		@Override
		public void takeRest() {
			// TODO Auto-generated method stub
			isWorking=false;
			System.out.println("Robot "+model+ " is in ideal mode");
			
		}
		public void charge() {
			batteryLevel=100;
			System.out.println("Robot "+model+" is fully charged");
		}

	}


