// Rachit Sanjel
// DateAndTimeTester 

import java.util.Scanner;

public class DateAndTimeTester {

    // It asks the user for input and shows whether it's valid.
    public void run() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a date and time in the format MM/DD hh:mm");
        String input = scanner.nextLine();

        if (isValid(input)) {
            System.out.println(input + " is a valid date and time.");
        } else {
            System.out.println(input + " is NOT a valid date and time.");
        }
    }

    // Checks if a full date and time string is valid.
    public boolean isValid(String dateTime) {
        String[] parts = dateTime.split(" ");
        if (parts.length != 2) {
            return false; 
        }

        String date = parts[0];
        String time = parts[1];

        return isValidDate(date) && isValidTime(time);
    }

    // Checks if a date string (MM/DD) is valid using if-else conditions.
    public boolean isValidDate(String date) {
        int month = getMonth(date);
        int day = getDay(date);

        // Month must be 1–12
        if (month < 1 || month > 12) {
            return false;
        }

        int maxDays;

        // Decide the number of days in the month
        if (month == 1 || month == 3 || month == 5 || month == 7 ||
            month == 8 || month == 10 || month == 12) {
            maxDays = 31; 
        } else if (month == 4 || month == 6 || month == 9 || month == 11) {
            maxDays = 30; 
        } else {
            maxDays = 28;
        }

        // Day must be valid for the given month
        return day >= 1 && day <= maxDays;
    }

    // Checks if a time string ("hh:mm") is valid.
    public boolean isValidTime(String time) {
        int hour = getHour(time);
        int minute = getMinute(time);
        return (hour >= 1 && hour <= 12) && (minute >= 0 && minute <= 59);
    }

    // Extracts the month from "MM/DD".
    public int getMonth(String date) {
        return Integer.parseInt(date.split("/")[0]);
    }

    // Extracts the day from "MM/DD".
    public int getDay(String date) {
        return Integer.parseInt(date.split("/")[1]);
    }

    // Extracts the hour from "hh:mm".
    public int getHour(String time) {
        return Integer.parseInt(time.split(":")[0]);
    }

    // Extracts the minute from "hh:mm".
    public int getMinute(String time) {
        return Integer.parseInt(time.split(":")[1]);
    }
}
