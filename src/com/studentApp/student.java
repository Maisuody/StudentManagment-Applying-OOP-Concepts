package com.studentApp;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class student {

	//all instance that have no static should be private
    private String name;
    private int age;
    private String studentId;
    private List<String> courses;
    
	public student(String name, int age, String studentId) {
		super();
	if(	validateAge(age) && validateName(name) && studentIDValidate(studentId)){
		this.name = name;
		this.age = age;
		this.studentId = studentId;
		}
		courses = new ArrayList<String>();
	}

	

	public void enrollCourse(String course) {
		if (CoursesValidate(course)) {
		if(!courses.contains(course))
		{
			courses.add(course);
			System.out.println("=========================The couses ADDed===========================");
		
		}
		else {
			System.err.println("The student is already rolled on this couse"+ course);
			}
		}
	}
	
	public void printStudentInfo() {
		System.out.println("Student Name:" + name);
		System.out.println("Student age:" + age);
		System.out.println("Student studentName:" + studentId);
		System.out.println("Student Courses:" + courses);
	}
	public boolean validateAge(int age) {
		if(age>=19 && age<=35 ) {
			return true;
		}
		else {
			System.err.println("the age should be between 19 and 35");
			return false;
		}
	}
	
	public boolean validateName(String name) {
		//^ means the string start with a-zA-Z alphapet smaal or capital
		// \\s means the spaces allowed and + rpeate allowed and $ this is the end of regx
		String namerregex = "^[a-zA-Z\\s]+$";
		//to retun regx into pattern object
		Pattern namePattern = Pattern.compile(namerregex);
		//invoke series of char sepuence
		Matcher nameMatcher = namePattern.matcher(name);
		if (nameMatcher.matches()) {
			return true;
		}
		else {
			System.err.println("The Name should have alphabetic only");
			return false;
		}
		
	}
	
	private boolean studentIDValidate(String studentId2) {
		String StrudentID = "S-\\d+$"; // S-123344
		Pattern StrudentIDPattern = Pattern.compile(StrudentID);
		Matcher StrudentIDMatcher = StrudentIDPattern.matcher(studentId2);
		if (StrudentIDMatcher.matches()) {
			return true;
		}
		else {
			System.err.println("Wrong Student ID !!");
			return false;
		}
		
	}
	
	private boolean CoursesValidate(String cousre) {
		if (cousre.equalsIgnoreCase("Java")|| cousre.equalsIgnoreCase("DES")|| cousre.equalsIgnoreCase("DevOps") )
		{
			return true;
		}
		else {
			System.err.println("the courses should has Java, DES, and DevOps");
			return false;
		}
	}
	@Override
	public String toString() {
		return "student [name=" + name + ", age=" + age + ", studentId=" + studentId + ", courses=" + courses + "]";
	}



	public String getName() {
		return name;
	}



	public int getAge() {
		return age;
	}



	public String getStudentId() {
		return studentId;
	}



	public List<String> getCourses() {
		return courses;
	}
    
    
	 
}
