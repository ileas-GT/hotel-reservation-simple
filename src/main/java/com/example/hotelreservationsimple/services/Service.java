package com.example.hotelreservationsimple.services;

import com.example.hotelreservationsimple.domain.entities.Booking;
import com.example.hotelreservationsimple.domain.entities.Room;
import com.example.hotelreservationsimple.domain.entities.User;
import com.example.hotelreservationsimple.domain.enums.RoomType;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

public class Service {
    ArrayList<Room> rooms = new ArrayList<>();
    ArrayList<User> users = new ArrayList<>();
    ArrayList<Booking> bookings = new ArrayList<>();

    public void setRoom(int roomNumber, RoomType roomType, int roomPricePerNight) {
        if (roomPricePerNight < 0) {
            throw new IllegalArgumentException("Room price cannot be negative");
        }

        // Check if room exists
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber) {
                // Update existing room (doesn't affect past bookings)
                room.setRoomType(roomType);
                room.setPricePerNight(roomPricePerNight);
                System.out.println("Room " + roomNumber + " updated");
                return;
            }
        }

        // Create new room and add at the beginning (latest first)
        rooms.add(0, new Room(roomNumber, roomType, roomPricePerNight));
        System.out.println("Room " + roomNumber + " created");
    }

    public void setUser(int userId, int balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative");
        }

        // Check if user exists
        for (User user : users) {
            if (user.getUserId() == userId) {
                // Update existing user
                user.setBalance(balance);
                System.out.println("User " + userId + " updated");
                return;
            }
        }

        // Create new user and add at the beginning (latest first)
        users.add(0, new User(userId, balance));
        System.out.println("User " + userId + " created");
    }

    public void bookRoom(int userId, int roomNumber, Date checkIn, Date checkOut) {
        // Validate inputs
        if (checkIn == null || checkOut == null) {
            throw new IllegalArgumentException("Dates cannot be null");
        }

        // Normalize dates to midnight (year, month, day only)
        Calendar calIn = Calendar.getInstance();
        calIn.setTime(checkIn);
        calIn.set(Calendar.HOUR_OF_DAY, 0);
        calIn.set(Calendar.MINUTE, 0);
        calIn.set(Calendar.SECOND, 0);
        calIn.set(Calendar.MILLISECOND, 0);
        checkIn = calIn.getTime();

        Calendar calOut = Calendar.getInstance();
        calOut.setTime(checkOut);
        calOut.set(Calendar.HOUR_OF_DAY, 0);
        calOut.set(Calendar.MINUTE, 0);
        calOut.set(Calendar.SECOND, 0);
        calOut.set(Calendar.MILLISECOND, 0);
        checkOut = calOut.getTime();

        // Validate date order
        if (!checkOut.after(checkIn)) {
            System.out.println("Error: Check-out date must be after check-in date");
            return;
        }

        // Find user
        User user = null;
        for (User u : users) {
            if (u.getUserId() == userId) {
                user = u;
                break;
            }
        }
        if (user == null) {
            System.out.println("Error: User " + userId + " not found");
            return;
        }

        // Find room
        Room room = null;
        for (Room r : rooms) {
            if (r.getRoomNumber() == roomNumber) {
                room = r;
                break;
            }
        }
        if (room == null) {
            System.out.println("Error: Room " + roomNumber + " not found");
            return;
        }

        // Calculate nights and total cost
        long diffInMillies = checkOut.getTime() - checkIn.getTime();
        int nights = (int) (diffInMillies / (1000 * 60 * 60 * 24));
        int totalCost = nights * room.getPricePerNight();

        // Check user balance
        if (user.getBalance() < totalCost) {
            System.out.println("Error: Insufficient balance for User " + userId);
            return;
        }

        // Check room availability
        for (Booking booking : bookings) {
            if (booking.getRoomNumber() == roomNumber && booking.overlaps(checkIn, checkOut)) {
                System.out.println("Error: Room " + roomNumber + " not available for specified period");
                return;
            }
        }

        // Create booking and add at the beginning (latest first)
        user.deductBalance(totalCost);
        bookings.add(0, new Booking(user, room, checkIn, checkOut, totalCost));
        System.out.println("Booking successful! Total cost: " + totalCost);
    }

    public void printAll() {
        System.out.println("\n=== ALL ROOMS (Latest to Oldest) ===");
        for (Room room : rooms) {
            System.out.println(room);
        }

        System.out.println("\n=== ALL BOOKINGS (Latest to Oldest) ===");
        for (Booking booking : bookings) {
            System.out.println(booking);
        }
    }

    public void printAllUsers() {
        System.out.println("\n=== ALL USERS (Latest to Oldest) ===");
        for (User user : users) {
            System.out.println(user);
        }
    }
}
