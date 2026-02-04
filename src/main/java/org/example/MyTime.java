package org.example;

public class MyTime {

    private int hour = 0;
    private int minute = 0;
    private int second = 0;

    // Bo'sh konstruktor
    public MyTime() {
    }

    // Parametrli konstruktor
    public MyTime(int hour, int minute, int second) {
        setTime(hour, minute, second);
    }

    // ---------------- SET TIME ----------------
    public void setTime(int hour, int minute, int second) {
        if (isValid(hour, minute, second)) {
            this.hour = hour;
            this.minute = minute;
            this.second = second;
        } else {
            System.out.println("Yaroqsiz soat, daqiqa yoki soniya!");
        }
    }

    // Tekshiruvchi yordamchi metod
    private boolean isValid(int h, int m, int s) {
        return (h >= 0 && h <= 23) &&
                (m >= 0 && m <= 59) &&
                (s >= 0 && s <= 59);
    }

    // ---------------- GETTERS ----------------
    public int getHour() {
        return hour;
    }

    public int getMinute() {
        return minute;
    }

    public int getSecond() {
        return second;
    }

    // ---------------- SETTERS ----------------
    public void setHour(int hour) {
        if (hour >= 0 && hour <= 23) {
            this.hour = hour;
        } else {
            System.out.println("Yaroqsiz soat!");
        }
    }

    public void setMinute(int minute) {
        if (minute >= 0 && minute <= 59) {
            this.minute = minute;
        } else {
            System.out.println("Yaroqsiz daqiqa!");
        }
    }

    public void setSecond(int second) {
        if (second >= 0 && second <= 59) {
            this.second = second;
        } else {
            System.out.println("Yaroqsiz soniya!");
        }
    }

    // ---------------- toString ----------------
    @Override
    public String toString() {
        return String.format("%02d:%02d:%02d", hour, minute, second);
    }

    // ---------------- NEXT METHODS ----------------

    public MyTime nextSecond() {
        second++;

        if (second == 60) {
            second = 0;
            nextMinute();
        }
        return this;
    }

    public MyTime nextMinute() {
        minute++;

        if (minute == 60) {
            minute = 0;
            nextHour();
        }
        return this;
    }

    public MyTime nextHour() {
        hour++;

        if (hour == 24) {
            hour = 0;
        }
        return this;
    }

    // ---------------- PREVIOUS METHODS ----------------

    public MyTime previousSecond() {
        second--;

        if (second < 0) {
            second = 59;
            previousMinute();
        }
        return this;
    }

    public MyTime previousMinute() {
        minute--;

        if (minute < 0) {
            minute = 59;
            previousHour();
        }
        return this;
    }

    public MyTime previousHour() {
        hour--;

        if (hour < 0) {
            hour = 23;
        }
        return this;
    }
}
