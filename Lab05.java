/** 
 * Author: Joseph belmonte 
 */


package J;

import java.util.Scanner;

public class Lab05 {

	  public void run() {
	        Scanner input = new Scanner(System.in);
	        System.out.print("Enter a date and time (MM/DD hh:mm): ");
	        String dateTime = input.nextLine();

	        if (isValid(dateTime)) {
	            System.out.println("The date and time is valid.");
	        } else {
	            System.out.println("The date and/or time is invalid.");
	        }
	    }

	   
	    public boolean isValid(String dateTime) {
	        String[] parts = dateTime.trim().split(" ");
	        if (parts.length != 2) return false;

	        String datePart = parts[0];
	        String timePart = parts[1];

	        return isValidDate(datePart) && isValidTime(timePart);
	    }

	    // validates the dates 
	    public boolean isValidDate(String datePart) {
	        int month = getMonth(datePart);
	        int day = getDay(datePart);

	        // Check month range
	        if (month < 1 || month > 12) return false;

	        // Days in each month
	        int[] daysInMonth = {
	            0, 31, 28, 31, 30, 31, 30,
	            31, 31, 30, 31, 30, 31
	        };

	        return day >= 1 && day <= daysInMonth[month];
	    }

	    // checks time and validates it 
	    public boolean isValidTime(String timePart) {
	        int hour = getHour(timePart);
	        int minute = getMinute(timePart);

	        return hour >= 1 && hour <= 12 && minute >= 0 && minute <= 59;
	    }

	    // takes out the month and puts it as an integer
	    public int getMonth(String datePart) {
	        int slashIndex = datePart.indexOf('/');
	        if (slashIndex == -1) return -1;

	        try {
	            return Integer.parseInt(datePart.substring(0, slashIndex).trim());
	        } catch (NumberFormatException e) {
	            return -1;
	        }
	    }

	    
	    public int getDay(String datePart) {
	        int slashIndex = datePart.indexOf('/');
	        if (slashIndex == -1) return -1;

	        try {
	            return Integer.parseInt(datePart.substring(slashIndex + 1).trim());
	        } catch (NumberFormatException e) {
	            return -1;
	        }
	    }

	    
	    public int getHour(String timePart) {
	        int colonIndex = timePart.indexOf(':');
	        if (colonIndex == -1) return -1;

	        try {
	            return Integer.parseInt(timePart.substring(0, colonIndex).trim());
	        } catch (NumberFormatException e) {
	            return -1;
	        }
	    }

	    // takes the minute and puts it as an integer 
	    public int getMinute(String timePart) {
	        int colonIndex = timePart.indexOf(':');
	        if (colonIndex == -1) return -1;

	        try {
	            return Integer.parseInt(timePart.substring(colonIndex + 1).trim());
	        } catch (NumberFormatException e) {
	            return -1;
	        }
	    }
	}
