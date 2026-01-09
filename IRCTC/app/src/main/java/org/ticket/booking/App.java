package org.ticket.booking;

import org.ticket.booking.entities.Train;
import org.ticket.booking.entities.User;
import org.ticket.booking.services.UserBookingService;
import org.ticket.booking.util.userServiceUtil;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;

public class App {

    public static void main(String[] args) {

        System.out.println("Running Train Booking System");

        Scanner scanner = new Scanner(System.in);
        UserBookingService userBookingService;

        try {
            userBookingService = new UserBookingService();
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }

        while (true) {

            System.out.println("\nChoose option");
            System.out.println("1. Sign up");
            System.out.println("2. Login");
            System.out.println("3. Fetch Bookings");
            System.out.println("4. Search Trains");
            System.out.println("5. Book a Seat");
            System.out.println("6. Cancel my Booking");
            System.out.println("7. Exit the App");

            String input = scanner.nextLine().trim();

            int option;
            try {
                option = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number between 1 and 7");
                continue;
            }

            if (option == 7) {
                System.out.println("Exiting App. Bye 👋");
                break;
            }

            switch (option) {

                case 1 -> {
                    System.out.println("Enter username to signup:");
                    String name = scanner.nextLine().trim();

                    System.out.println("Enter password:");
                    String password = scanner.nextLine().trim();

                    if (name.isEmpty() || password.isEmpty()) {
                        System.out.println("Username/password cannot be empty");
                        break;
                    }

                    User user = new User(
                            UUID.randomUUID().toString(),
                            new ArrayList<>(),
                            userServiceUtil.hashPassword(password),
                            password,
                            name
                    );

                    userBookingService.signUp(user);
                    System.out.println("Signup successful");
                }

                case 2 -> {
                    System.out.println("Enter username:");
                    String name = scanner.nextLine().trim();

                    System.out.println("Enter password:");
                    String password = scanner.nextLine().trim();

                    if (name.isEmpty() || password.isEmpty()) {
                        System.out.println("Username/password cannot be empty");
                        break;
                    }

                    User loginUser = new User();
                    loginUser.setName(name);
                    loginUser.setPassword(password);

                    if (userBookingService.loginUser(loginUser)) {
                        System.out.println("Login successful");
                    } else {
                        System.out.println("Login failed");
                    }
                }

                case 3 -> userBookingService.fetchBooking();

                case 4 -> {
                    System.out.println("Enter source station:");
                    String source = scanner.nextLine().trim();

                    System.out.println("Enter destination station:");
                    String destination = scanner.nextLine().trim();

                    List<Train> trains =
                            userBookingService.getTrains(source, destination);

                    if (trains.isEmpty()) {
                        System.out.println("No trains found");
                    } else {
                        trains.forEach(t -> System.out.println(t.getTrainInfo()));
                    }
                }

                case 5 -> {

                    System.out.println("Enter source:");
                    String source = scanner.nextLine().toLowerCase();

                    System.out.println("Enter destination:");
                    String destination = scanner.nextLine().toLowerCase();

                    List<Train> trains = userBookingService.getTrains(source, destination);

                    if (trains.isEmpty()) {
                        System.out.println("No trains found");
                        break;
                    }

                    trains.forEach(t ->
                            System.out.println(t.getTrainId() + " - " + t.getTrainInfo())
                    );

                    System.out.println("Enter trainId:");
                    String trainId = scanner.nextLine();

                    System.out.println("How many tickets?");
                    int count = Integer.parseInt(scanner.nextLine());

                    userBookingService.bookSeats(
                            trainId, source, destination, count, scanner
                    );
                }


                case 6 -> {

                    userBookingService.fetchBooking();

                    System.out.println("Enter Ticket ID to cancel:");
                    String ticketId = scanner.nextLine().trim();

                    userBookingService.cancelBooking(ticketId, scanner);
                }


                default -> System.out.println("Invalid option");
            }

        }
    }
}
