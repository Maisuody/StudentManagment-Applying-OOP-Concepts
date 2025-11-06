package com.studentApp;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("=========================Strudent Program===========================");
		System.out.println("=========================Welcome===========================");
		student s1 = new student("Mai s", 27, "S-1");
	//	s1.printStudentInfo();
		s1.enrollCourse("java");
		s1.enrollCourse("DES");
		s1.enrollCourse("jjjjj");
		s1.enrollCourse("C#");
		
		//System.out.println(s1);
		s1.printStudentInfo();
	}

}
