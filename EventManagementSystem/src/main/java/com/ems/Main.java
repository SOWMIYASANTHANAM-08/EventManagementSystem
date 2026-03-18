package com.ems;

import com.ems.service.EventService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EventService service = new EventService();

        while (true) {
            System.out.println("\n=== Event Management System ===");
            System.out.println("1. Add Event");
            System.out.println("2. View Events");
            System.out.println("3. Add Participant");
            System.out.println("4. Register Participant");
            System.out.println("5. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Event Name: ");
                    String name = sc.nextLine();
                    System.out.print("Date (YYYY-MM-DD): ");
                    String date = sc.nextLine();
                    System.out.print("Location: ");
                    String location = sc.nextLine();
                    service.createEvent(name, date, location);
                    break;

                case 2:
                    service.showEvents();
                    break;

                case 3:
                    System.out.print("Participant Name: ");
                    String pname = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    service.addParticipant(pname, email);
                    break;

                case 4:
                    System.out.print("Event ID: ");
                    int eid = sc.nextInt();
                    System.out.print("Participant ID: ");
                    int pid = sc.nextInt();
                    service.registerParticipant(eid, pid);
                    break;

                case 5:
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}