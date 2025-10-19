package com.cinema.Model;

import java.time.LocalDate;

public class ShowtimeSeatPrice {
    private double price;
    private String currency;
    private LocalDate effectiveFrom;
    private Seat seat;
    private Showtime st;

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public LocalDate getEffectiveFrom() {
        return effectiveFrom;
    }

    public void setEffectiveFrom(LocalDate effectiveFrom) {
        this.effectiveFrom = effectiveFrom;
    }

    public Seat getSeat() {
        return seat;
    }

    public void setSeat(Seat seat) {
        this.seat = seat;
    }

    public Showtime getSt() {
        return st;
    }

    public void setSt(Showtime st) {
        this.st = st;
    }
}


