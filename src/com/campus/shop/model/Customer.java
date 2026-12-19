package com.campus.shop.model;

public class Customer {
    private final int id;
    private final String name;
    private int points;

    private static int totalCustomers;
    public static final int MAX_POINTS = 1000;

    public String toString() {
        return "C" + id + " " + name + " (" + points + " pts)";
    }

    public Customer(String name, int points) {
        this.name = name;
        this.points = 0;
        totalCustomers++;
        this.id = totalCustomers;
        addPoints(points);
    }

    public Customer(String name) {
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
        if (p <= 0) {
            return;
        } else if (p >= 1000) {
            this.points = 1000;
        } else {
            this.points = points + p;
        }
    }

    public boolean usePoints(int p) {
        if ((0 >= p) || (p > points)) {
            return false;
        }
        this.points = points - p;
        return true;
    }
}
