package com.mainaha.autowire;

import jakarta.annotation.Resource;

public class CarDemo {
	private String carModel;
	private String color;

	// Auto wiring by name
	@Resource(name = "carEngineBean")
	private EngineDemo engineBean;

	public CarDemo() {
		System.out.println("Car demo default constructor");
	}

	public String getCarModel() {
		return carModel;
	}

	public void setCarModel(String carModel) {
		this.carModel = carModel;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public EngineDemo getEngineBean() {
		return engineBean;
	}

	public void setEngineBean(EngineDemo engineBean) {
		this.engineBean = engineBean;
	}

	void printCar() {
		System.out.println("hello car : "+this.carModel+" "+this.color);
	}

	void display() {
		printCar();
		engineBean.printEngine();
	}

}
