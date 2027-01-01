package com.mainaha.autowire;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class BikeDemo {
	private String bikeModel;
	private int price;

	// Auto wiring by type
	@Autowired
	private MeterDemo meterObj;
	// using @Qualifier because there are more than one EngineDemo objects
	@Autowired
	@Qualifier("bikeEngineBean")
	private EngineDemo engineObj;

	public BikeDemo() {
		System.out.println("Bike demo default constructor");
	}

	public String getBikeModel() {
		return bikeModel;
	}

	public void setBikeModel(String bikeModel) {
		this.bikeModel = bikeModel;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public MeterDemo getMeterObj() {
		return meterObj;
	}

	public void setMeterObj(MeterDemo meterObj) {
		this.meterObj = meterObj;
	}

	public EngineDemo getEngineObj() {
		return engineObj;
	}

	public void setEngineObj(EngineDemo engineObj) {
		this.engineObj = engineObj;
	}

	void printBike() {
		System.out.println("hello bike : " + this.bikeModel + " - " + this.price);
	}

	void display() {
		printBike();
		engineObj.printEngine();
		meterObj.printMeter();
	}

}
