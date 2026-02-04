package org.example;

public class Main {
    public static void main(String[] args) {

        MyTime t = new MyTime(14, 1, 9);

        System.out.println("Boshlang'ich vaqt: " + t);

        System.out.println("Next second: " + t.nextSecond());
        System.out.println("Next second: " + t.nextSecond());

        System.out.println("Next minute: " + t.nextMinute());
        System.out.println("Next hour:   " + t.nextHour());

        System.out.println("Previous second: " + t.previousSecond());
        System.out.println("Previous minute: " + t.previousMinute());
        System.out.println("Previous hour:   " + t.previousHour());

        // Noto'g'ri qiymat testi
        t.setTime(25, 70, 90); // xato chiqarishi kerak
    }
}
