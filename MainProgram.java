package com.codegnan.javaapp12022026.program;
import java.util.Scanner;
import java.time.*;

public class MainProgram {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String monthInWords=null;
		
		System.out.println("Enter the date of birth :");
		System.out.println("in the format of dd-mm-yyyy");
		String Dob = sc.nextLine();
		if(Dob.length()>10&&Dob.length()>10) {
			System.out.println("enter the dob in given format");
			
		}
		System.out.println(Dob.length());
		String sDay=Dob.substring(0, 2);
		String sMonth=Dob.substring(3, 5);
		String sYear=Dob.substring(6);
		
		int day = Integer.parseInt(sDay);
		int month=Integer.parseInt(sMonth);
		int year=Integer.parseInt(sYear);
		
		String[] months= {"January","February","March","April","May","June","July","August","September","October","November","December"};
		
		LocalDate obj =  LocalDate.now();
		int presentDay=obj.getDayOfMonth();
		int presentMonth=obj.getMonthValue();
		int presentYear=obj.getYear();
		
		int days = presentDay-day+31;
		int monthss=presentMonth-month-1+12;
		int years=presentYear-year-1;
		
		if(days==31) {
			days=0;
			monthss+=1;
		}
		if(monthss==12) {
			monthss=0;
			years+=1;
		}
		
		System.out.println("date of birth of person is "+months[month-1]+" "+day+","+year);
		
		System.out.println("age of the person :"+years+" years"+","+monthss+" months"+","+days+" days");
		}
	
}
