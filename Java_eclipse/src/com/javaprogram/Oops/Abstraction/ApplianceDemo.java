package com.javaprogram.Oops.Abstraction;

abstract class Appliance{
	
	void powerStatus() {
		System.out.println("Application is ON");
	}
	
	abstract void function();
	
	abstract void details();
}

class WashingMachine extends Appliance{
	void function() {
		System.out.println("WashingMachine started... ");
		
	}

	@Override 
	void details() {
		System.out.println("Details of WashingMachine... ");
		
	}
}

class Microwave extends Appliance{
	void function() {
		System.out.println("Microwave started... ");
		
	}

	@Override
	void details() {
		System.out.println("Details of MicroWave... ");
		
	}
}

public class ApplianceDemo {

	public static void main(String[] args) {
		Appliance wm = new WashingMachine();
        wm.powerStatus();
        wm.function();
        wm.details();
        
		
        Appliance mw = new Microwave();
        mw.powerStatus();
        mw.function();
        wm.details();
	}

}
