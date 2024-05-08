package bank_app;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;


// This class will be used to represent dates.
// This will be used to implement Observer pattern.
// Everyone will watch the date to update their information.
public class CurDate extends Date {

    private int day;
    private int month;
    private int year;

    List<DateObserver> observers = new ArrayList<>();

    private CurDate(int day, int month, int year) {
        super(day, month, year);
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

    public static CurDate getInstance() {
        return new CurDate(1, 1, 2020);
    }

    public void addObserver(DateObserver observer) {
        observers.add(observer);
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

    public void incrementDay() {
        day++;
        if (day > 31) {
            day = 1;
            month++;
            if (month > 12) {
                month = 1;
                year++;
            }
        }
        for (DateObserver observer : observers) {
            observer.updateDate();
        }
    }
    
}
