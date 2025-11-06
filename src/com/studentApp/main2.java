package com.studentApp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class main2 {
	private static List<student> ListOfstudent = new ArrayList<student>();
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
	//	s1.printStudentInfo();		
		student s2 = new student("Mahy s", 28, "S-2");
		//	s1.printStudentInfo();			
			s2.enrollCourse("DES");			
			student s3 = new student("AAnany s", 25, "S-3");
			//	s1.printStudentInfo();
				s3.enrollCourse("java");				
				ListOfstudent.add(s1);
				ListOfstudent.add(s2);
				ListOfstudent.add(s3);				
				//	System.out.println(ListOfstudent);
				//	student res = findStrudentID("S-11");
			//		System.out.println(res);
					SoringNames();				
	}
	
	//want t send strudwnt ID and check the data of student and throuw an error if it not found
	public static student findStrudentID(String studentID) {
		//local variable never intialized implicitly and initialized explicitly
		student result =null ;
		//Exception handling is always between Try-Catch and throw keywords and try catch is more used and more good
		
		try {
		 result =	ListOfstudent.stream().filter(x -> x.getStudentId().equalsIgnoreCase(studentID))
					.findFirst()
					.orElseThrow(() -> new RuntimeException("No data found!!"));
		}
		catch(RuntimeException e) {
			System.err.println("No data found " + studentID);
		}
		
		return result;
	}
	
	public static void SoringNames() {
		Comparator<student> ComperatorSorting = new Comparator<student>() {

			@Override
			public int compare(student o1, student o2) {
				// TODO Auto-generated method stub
				return o1.getName().compareTo(o2.getName());
			}
			
		};
		
		Collections.sort(ListOfstudent,ComperatorSorting );
		System.out.println(ListOfstudent);
	}
}
