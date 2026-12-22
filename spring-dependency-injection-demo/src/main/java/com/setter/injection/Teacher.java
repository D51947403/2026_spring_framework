package com.setter.injection;

public class Teacher {
	private int id;
	private String name;
	private String city;
	private TeacherAddress teacherAddress;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public TeacherAddress getTeacherAddress() {
		return teacherAddress;
	}

	public void setTeacherAddress(TeacherAddress teacherAddress) {
		this.teacherAddress = teacherAddress;
	}

	void displayTeacher() {
		System.out.println(id + " " + name + " " + city);
	}

}
