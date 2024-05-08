package bank_app;

import java.io.Serializable;


// This class will be used to represent dates.
// This will be used to implement Observer pattern.
// Everyone will watch the date to update their information.
public class Date implements Serializable, Prototype<Date> {

    private int day;
    private int month;
    private int year;

    public Date(int day, int month, int year) {
        if (day < 1 || day > 31) {
            throw new IllegalArgumentException("Invalid day");
        }
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Invalid month");
        }
        if (year < 0) {
            throw new IllegalArgumentException("Invalid year");
        }
        this.day = day;
        this.month = month;
        this.year = year;
    }

    public Date(Date date) {
        this.day = date.day;
        this.month = date.month;
        this.year = date.year;
    }

    public Date clone(Date date) {
        Date dateOut = new Date(date.day, date.month, date.year);
        return dateOut;
    }

    public int getDay() {
        return day;
    }

    public int getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }

    @Override
    public String toString() {
        return day + "/" + month + "/" + year;
    }

    public static Date fromString(String date) {
        String[] dateParts = date.split("/");
        return new Date(Integer.parseInt(dateParts[0]), Integer.parseInt(dateParts[1]), Integer.parseInt(dateParts[2]));
    }
    
}
