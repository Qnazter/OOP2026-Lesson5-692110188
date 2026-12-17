package com.campus.shop.model;

public class Customer {
    private int id;
    final String name;
    int points;
    private static int totalCustomers;
    public static final int MAX_POINTS = 1000;

    public String toString() {
        return "C" + id + " " + name + " (" + points + " pts)" ;
    }

    Customer(String name, int points) {
        this.name = name;
        this.points = points;
    }

    Customer(String name) {
        this(name, 0);
    }

    public static int getTotalCustomers() {
        return totalCustomers;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPoints() {
        return points;
    }

    public void addPoints(int p) {
        if (!(p <= 0) || !(p > MAX_POINTS)) {
            this.points = p;
        }
    }
}
