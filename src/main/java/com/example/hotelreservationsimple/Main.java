package com.example.hotelreservationsimple;

import com.example.hotelreservationsimple.domain.enums.RoomType;
import com.example.hotelreservationsimple.services.Service;

import java.util.Calendar;
import java.util.Date;

public class Main {
    public static void main(String[] args) {
        Service service = new Service();

        System.out.println("=== CREATING ROOMS ===");
        // Create 3 rooms
        service.setRoom(1, RoomType.STANDARD, 1000);
        service.setRoom(2, RoomType.JUNIOR, 2000);
        service.setRoom(3, RoomType.SUITE, 3000);

        System.out.println("\n=== CREATING USERS ===");
        // Create 2 users
        service.setUser(1, 5000);
        service.setUser(2, 10000);

        // Helper to create dates
        Calendar cal = Calendar.getInstance();

        System.out.println("\n=== BOOKING ATTEMPTS ===");

        // User 1 tries booking Room 2 from 30/06/2026 to 07/07/2026 (7 nights)
        System.out.println("\n1. User 1 booking Room 2 (30/06/2026 to 07/07/2026):");
        cal.set(2026, Calendar.JUNE, 30);
        Date date1 = cal.getTime();
        cal.set(2026, Calendar.JULY, 7);
        Date date2 = cal.getTime();
        service.bookRoom(1, 2, date1, date2);

        // User 1 tries booking Room 2 from 07/07/2026 to 30/06/2026 (invalid)
        System.out.println("\n2. User 1 booking Room 2 (07/07/2026 to 30/06/2026 - INVALID):");
        cal.set(2026, Calendar.JULY, 7);
        Date date3 = cal.getTime();
        cal.set(2026, Calendar.JUNE, 30);
        Date date4 = cal.getTime();
        service.bookRoom(1, 2, date3, date4);

        // User 1 books Room 1 from 07/07/2026 to 08/07/2026 (1 night)
        System.out.println("\n3. User 1 booking Room 1 (07/07/2026 to 08/07/2026):");
        cal.set(2026, Calendar.JULY, 7);
        Date date5 = cal.getTime();
        cal.set(2026, Calendar.JULY, 8);
        Date date6 = cal.getTime();
        service.bookRoom(1, 1, date5, date6);

        // User 2 tries booking Room 1 from 07/07/2026 to 09/07/2026 (2 nights - overlap)
        System.out.println("\n4. User 2 booking Room 1 (07/07/2026 to 09/07/2026 - OVERLAP):");
        cal.set(2026, Calendar.JULY, 7);
        Date date7 = cal.getTime();
        cal.set(2026, Calendar.JULY, 9);
        Date date8 = cal.getTime();
        service.bookRoom(2, 1, date7, date8);

        // User 2 books Room 3 from 07/07/2026 to 08/07/2026 (1 night)
        System.out.println("\n5. User 2 booking Room 3 (07/07/2026 to 08/07/2026):");
        cal.set(2026, Calendar.JULY, 7);
        Date date9 = cal.getTime();
        cal.set(2026, Calendar.JULY, 8);
        Date date10 = cal.getTime();
        service.bookRoom(2, 3, date9, date10);

        // Update Room 1
        System.out.println("\n=== UPDATING ROOM 1 ===");
        service.setRoom(1, RoomType.SUITE, 10000);

        // Print all
        System.out.println("\n\n==========================================");
        System.out.println("         FINAL RESULTS (printAll)");
        System.out.println("==========================================");
        service.printAll();

        System.out.println("\n\n==========================================");
        System.out.println("       FINAL RESULTS (printAllUsers)");
        System.out.println("==========================================");
        service.printAllUsers();

        System.out.println("\n\n=== TEST COMPLETE ===");
    }
}
