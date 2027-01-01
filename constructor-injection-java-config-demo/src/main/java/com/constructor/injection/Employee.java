package com.constructor.injection;

public class Employee {
	private int id;
	private String name;
	private Customer customer;
	private Address address;// Aggregation

//  Constructor 1
	public Employee() {
		System.out.println("def cons");
	}

//  Constructor 2
	public Employee(int id) {
		this.id = id;
	}

//  Constructor 3
	public Employee(String name) {
		this.name = name;
	}

//  Constructor 4
	public Employee(int id, String name) {
		this.id = id;
		this.name = name;
	}

	// Constructor 5
	public Employee(Customer customer) {
		super();
		this.customer = customer;
	}

// Constructor 6
	public Employee(int id, String name, Address address) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
	}

	void show() {
		System.out.println(id + " " + name);
	}

	void displayCustomer() {
		this.customer.showCutomer();
	}
	
	void displayAddress() {
		this.address.showAddress();
	}
}
