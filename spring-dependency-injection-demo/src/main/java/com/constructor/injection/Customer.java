package com.constructor.injection;

public class Customer {
	private String custName;
	private int custAge;

	public Customer(String custName, int custAge) {
		super();
		this.custName = custName;
		this.custAge = custAge;
	}

	void showCutomer() {
		System.out.println(this.custName + " " + this.custAge);
	}
	
	
}
