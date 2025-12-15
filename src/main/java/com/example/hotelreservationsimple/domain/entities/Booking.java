package com.example.hotelreservationsimple.domain.entities;

import com.example.hotelreservationsimple.domain.enums.RoomType;

import java.util.Calendar;
import java.util.Date;

public class Booking {

    private static int bookingCounter = 0;
    private int bookingId;

    // User info at booking time (snapshot)
    private int userId;
    private int userBalanceAtBooking;

    // Room info at booking time (snapshot)
    private int roomNumber;
    private RoomType roomTypeAtBooking;
    private int pricePerNightAtBooking;

    // Booking details
    private Date checkIn;
    private Date checkOut;
    private int totalCost;

    public Booking(User user, Room room, Date checkIn, Date checkOut, int totalCost) {
        this.bookingId = ++bookingCounter;

        // Store user snapshot
        this.userId = user.getUserId();
        this.userBalanceAtBooking = user.getBalance();

        // Store room snapshot
        this.roomNumber = room.getRoomNumber();
        this.roomTypeAtBooking = room.getRoomType();
        this.pricePerNightAtBooking = room.getPricePerNight();

        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.totalCost = totalCost;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public Date getCheckIn() {
        return checkIn;
    }

    public Date getCheckOut() {
        return checkOut;
    }

    public boolean overlaps(Date newCheckIn, Date newCheckOut) {
        return !(newCheckOut.before(checkIn) || newCheckOut.equals(checkIn) ||
                newCheckIn.after(checkOut) || newCheckIn.equals(checkOut));
    }

    @Override
    public String toString() {
        Calendar calIn = Calendar.getInstance();
        calIn.setTime(checkIn);
        Calendar calOut = Calendar.getInstance();
        calOut.setTime(checkOut);

        return "Booking{id=" + bookingId +
                ", user=" + userId +
                ", userBalanceAtBooking=" + userBalanceAtBooking +
                ", room=" + roomNumber +
                ", roomType=" + roomTypeAtBooking +
                ", pricePerNight=" + pricePerNightAtBooking +
                ", checkIn=" + String.format("%02d/%02d/%04d",
                calIn.get(Calendar.DAY_OF_MONTH),
                calIn.get(Calendar.MONTH) + 1,
                calIn.get(Calendar.YEAR)) +
                ", checkOut=" + String.format("%02d/%02d/%04d",
                calOut.get(Calendar.DAY_OF_MONTH),
                calOut.get(Calendar.MONTH) + 1,
                calOut.get(Calendar.YEAR)) +
                ", totalCost=" + totalCost + "}";
    }
}

