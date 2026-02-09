package com.klu;

public class Student {
 
	Course c1;
	public void setC1(Course c1) {
		this.c1 = c1;
	}
	public void display () {
		System.out.println("CourseName Is: "+c1.getCoursename());
	}

}
