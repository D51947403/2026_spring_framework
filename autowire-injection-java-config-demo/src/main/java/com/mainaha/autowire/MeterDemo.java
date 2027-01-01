package com.mainaha.autowire;

public class MeterDemo {
	String meterName;

	public MeterDemo() {
		System.out.println("Meter demo default constructor");
	}

	public String getMeterName() {
		return meterName;
	}

	public void setMeterName(String meterName) {
		this.meterName = meterName;
	}

	public void printMeter() {
		System.out.println("hello meter : "+this.meterName);
	}

}
