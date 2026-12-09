package com.practice.JavaUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {
	
public int get_random_number() {
	Random ran = new Random();
	int random  = ran.nextInt(1000000);
	return random;
}

public String get_req_date() {
	Date d = new Date();
	SimpleDateFormat sim = new SimpleDateFormat("dd-MM-yyyy");
	return sim.format(d);
	}

public String get_calender() {
	Date d = new Date();
	SimpleDateFormat sim = new SimpleDateFormat("dd-MM-yyyy");
	String actdate=sim.format(d);
	System.out.println(actdate+" current date ");
	Calendar cal = sim.getCalendar();
cal.add(Calendar.DAY_OF_MONTH,+30);
String datereq= sim.format(cal.getTime());
return datereq +" after 30 days ";
	}
public String add_two_year() {
	Date d = new Date();
	SimpleDateFormat sim = new SimpleDateFormat("dd-MM-yyyy");
	String actdate = sim.format(d);
	System.out.println(actdate+" current date");
	Calendar cal = sim.getCalendar();
	cal.add(Calendar.YEAR, 2);
	String datereq =sim.format(cal.getTime());
	return datereq +" after 2 years ";
}
public static void main(String[] args) {
	JavaUtility j = new JavaUtility();
	System.out.println(j.get_calender());
	System.out.println(j.add_two_year());
}
}
