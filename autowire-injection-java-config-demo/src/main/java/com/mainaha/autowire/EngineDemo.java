package com.mainaha.autowire;

public class EngineDemo {
    private String engineType;
    
	public EngineDemo() {
		System.out.println("Engine demo default constructor");
	}
	
	
	public String getEngineType() {
		return engineType;
	}


	public void setEngineType(String engineType) {
		this.engineType = engineType;
	}


	void printEngine(){System.out.println("hello engine: "+this.engineType);}  
}
