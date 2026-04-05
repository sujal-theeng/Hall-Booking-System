package com.hallsymphony.model;

import java.util.Date;

public class Booking {
    private String bookingId;
    private Customer customer;
    private Hall hall;
    private Date bookingDate;
    private String status;

    public Booking(String bookingId, Customer customer, Hall hall, Date bookingDate, String status) {
        this.bookingId = bookingId;
        this.customer = customer;
        this.hall = hall;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public String getBookingId() {
        return bookingId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Hall getHall() {
        return hall;
    }

    public Date getBookingDate() {
        return bookingDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}