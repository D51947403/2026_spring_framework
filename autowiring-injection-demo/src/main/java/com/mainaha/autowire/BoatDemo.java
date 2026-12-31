package com.mainaha.autowire;

public class BoatDemo {
	private String boatType;

	protected EngineDemo engineDemo;
	
	// this is not in use in case of constructor auto wiring 
	 public BoatDemo(String boatType) {
		super();
		this.boatType = boatType;
	}

	 // auto wiring by Constructor Injection

	public BoatDemo(String boatType,EngineDemo engineDemo) {
		super();
		this.boatType = boatType;
		this.engineDemo = engineDemo;
	}

	public void printBoat() {
		System.out.println("hello boat : "+this.boatType);
		this.engineDemo.printEngine();
	}
	
}
