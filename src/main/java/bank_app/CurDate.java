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

    private boolean startedTime = false;

    private List<DateObserver> observers = new ArrayList<>();

    private static CurDate curDateInstance = null;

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

    public void startTime() {
        if (!startedTime) {
            startedTime = true;
            System.out.println("Starting time");
            // Create a new thread to increment the day
            new Thread(() -> {
                while (true) {
                    try {
                        Thread.sleep(Constants.DATE_THREAD_SLEEP_TIME);
                        CurDate.getInstance().incrementDay();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }).start();

        }
    }

    public static CurDate getInstance() {
        if (curDateInstance == null) {
            curDateInstance = new CurDate(1, 1, 2020);
        }
        return curDateInstance;
    }

    public void addObserver(DateObserver observer) {
        System.out.println("Adding observer");
        this.observers.add(observer);
        int length = this.observers.size();
        System.out.println("Observers: " + length);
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
        System.out.println("Incrementing day");
        int length = this.observers.size();
        System.out.println("Observers: " + length);
        day++;
        if (day > 31) {
            day = 1;
            month++;
            if (month > 12) {
                month = 1;
                year++;
            }
        }
        for (DateObserver observer : this.observers) {
            observer.updateDate();
        }
    }
    
}
