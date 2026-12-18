package com.constructor.injection;

public class Address {
	private String city;
	private String state;
	private String country;

	public Address(String city, String state, String country) {
		super();
		this.city = city;
		this.state = state;
		this.country = country;
	}

	void showCutomer() {
		System.out.println(this.city + " " + this.state+" "+this.country );
	}
}
