package com.interfaces;


	public class Human implements Workable, Eatable, Sleepable {
		private String name;
		private boolean isAwake;
		private boolean isWorking ;
		private int eneryLevel;
		public Human(String name) {
			super();
			this.name = name;
			this.isAwake=true;
			this.isWorking=false;
			this.eneryLevel=100;
		}

		@Override
		public void sleep() {
			// TODO Auto-generated method stub
			isAwake=false;
			isWorking=false;
			eneryLevel=100;
			System.out.println(name+" is sleeping Energy restored to:"+eneryLevel);
		}

		@Override
		public void wakeUp() {
			// TODO Auto-generated method stub
			isAwake=true;
			System.out.println(name+" wakeup refreshed!");
		}

		@Override
		public void eat() {
			// TODO Auto-generated method stub
			eneryLevel+=30;
			if(eneryLevel>100) {
				eneryLevel=100;
				System.out.println(name+ " is eating. EneryLevel: "+eneryLevel);
			}else {
				
			}

		}

		@Override
		public void digest() {
			// TODO Auto-generated method stub
			System.out.println(name+ " is Digesting food");
		}

		@Override
		public void work() {
			// TODO Auto-generated method stub
			if(isAwake&&eneryLevel>20) {
				isWorking=true;
				eneryLevel-=20;
				System.out.println(name+" is working. Enery Level: "+eneryLevel);
			}else {
				System.out.println(name+" is too tired to work");
			}

		}

		@Override
		public void takeRest() {
			// TODO Auto-generated method stub
			if(isWorking) {
				isWorking=false;
				eneryLevel+=10;
				System.out.println(name+ " is taking break eneryLevel:"+eneryLevel);
			}
		}
		public void showStatus() {
			System.out.println("========="+name+"=========");
			System.out.println("Awake: "+isAwake);
			System.out.println("Working: "+isWorking);
			System.out.println("Enery Level: "+eneryLevel);
			System.out.println();
		}

	}


