package com.hallsymphony.model;

public class Hall {
    private String hallName;
    private int capacity;
    private double price;

    public Hall(String hallName, int capacity, double price) {
        this.hallName = hallName;
        this.capacity = capacity;
        this.price = price;
    }

    public String getHallName() {
        return hallName;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getPrice() {
        return price;
    }

    public void setHallName(String hallName) {
        this.hallName = hallName;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}