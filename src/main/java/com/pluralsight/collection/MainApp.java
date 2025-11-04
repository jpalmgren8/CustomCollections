package com.pluralsight.collection;

import java.time.LocalDate;

public class MainApp {
    public static void main(String[] args) throws InterruptedException {

      FixedList<Integer> numbers = new FixedList<>(3);

        numbers.add(55);
        numbers.add(31);
        numbers.add(42);
        numbers.add(5);

        System.out.println("=====[NUMBERS]=====");
        System.out.println(numbers.getItems());
        System.out.println("Current number of items in list: " + numbers.getItems().size());

        // Thread sleep to allow each test to be more readable once printed
        Thread.sleep(10000);

        FixedList<LocalDate> dates = new FixedList<>(2);
        dates.add(LocalDate.now());
        dates.add(LocalDate.now());
        dates.add(LocalDate.now());

        // I cannot use .add with an integer, only accepts LocalDate datatype

        //        dates.add(15);

        System.out.println("=====[DATES]=====");
        System.out.println(dates.getItems());
        System.out.println("Current number of items in list: " + dates.getItems().size());

    }
}
