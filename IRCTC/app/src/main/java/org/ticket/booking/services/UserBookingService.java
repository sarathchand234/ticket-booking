package org.ticket.booking.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.ticket.booking.entities.Ticket;
import org.ticket.booking.entities.Train;
import org.ticket.booking.entities.User;
import org.ticket.booking.util.userServiceUtil;

import java.io.File;
import java.io.IOException;
import java.util.*;

public class UserBookingService {

    private User user;
    private List<User> userList;

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper()
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    // ⚠️ Better to avoid hard-coded drive letters
    private static final String USERS_PATH =
            "app/src/main/java/localdb/users.json";

    // empty constructor
    public UserBookingService() throws IOException {
        loadUsers();
    }

    // constructor with user
    public UserBookingService(User user) throws IOException {
        this.user = user;
        loadUsers();
    }

    // load users from JSON
    private void loadUsers() throws IOException {
        File usersFile = new File(USERS_PATH);
        userList = OBJECT_MAPPER.readValue(
                usersFile,
                new TypeReference<List<User>>() {}
        );
    }

    // save users to JSON
    private void saveUserListToFile() throws IOException {
        File usersFile = new File(USERS_PATH);
        OBJECT_MAPPER.writeValue(usersFile, userList);
    }

    // ---------------- LOGIN ----------------
    public boolean loginUser(User loginRequest) {

        Optional<User> foundUser = userList.stream()
                .filter(u ->
                        u.getName().equalsIgnoreCase(loginRequest.getName()) &&
                                userServiceUtil.checkPassword(
                                        loginRequest.getPassword(),
                                        u.getHashedPassword()
                                )
                )
                .findFirst();

        if (foundUser.isPresent()) {
            this.user = foundUser.get();
            return true;
        }
        return false;
    }

    // ---------------- SIGNUP ----------------
    public boolean signUp(User newUser) {
        try {
            userList.add(newUser);
            saveUserListToFile();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ---------------- FETCH BOOKINGS ----------------
    public void fetchBooking() {
        if (user == null) {
            System.out.println("Please login first");
            return;
        }

        if (user.getTicketsBooked().isEmpty()) {
            System.out.println("No bookings found");
            return;
        }

        user.printTickets();
    }

    // ---------------- BOOK SEATS ----------------
    public void bookSeats(String trainId, String source, String destination,
                          int ticketCount, Scanner scanner) {

        if (user == null) {
            System.out.println("Please login first");
            return;
        }

        try {
            TrainService ts = new TrainService();

            Train train = ts.loadTrains().stream()
                    .filter(t -> t.getTrainId().equals(trainId))
                    .findFirst()
                    .orElse(null);

            if (train == null) {
                System.out.println("Train not found");
                return;
            }

            for (int i = 0; i < ticketCount; i++) {

                System.out.println("Select seat for Ticket " + (i + 1));
                System.out.print("Row: ");
                int row = Integer.parseInt(scanner.nextLine());

                System.out.print("Seat: ");
                int col = Integer.parseInt(scanner.nextLine());

                boolean booked = ts.bookSeatByUserChoice(train, row, col);

                if (!booked) {
                    System.out.println("Seat not available, try again");
                    i--;
                    continue;
                }

                // 🔥 seatRow & seatCol STORED (important for cancel)
                Ticket ticket = new Ticket(
                        UUID.randomUUID().toString(),
                        user.getUserId(),
                        source,
                        destination,
                        new Date(),
                        train,
                        row,
                        col
                );

                user.getTicketsBooked().add(ticket);
            }

            ts.saveTrains();        // update trains.json
            saveUserListToFile();   // update users.json

            System.out.println("✅ " + ticketCount + " tickets booked successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---------------- CANCEL BOOKING (Y/N CONFIRM) ----------------
    public boolean cancelBooking(String ticketId, Scanner scanner) {

        if (user == null) {
            System.out.println("Please login first");
            return false;
        }

        if (user.getTicketsBooked().isEmpty()) {
            System.out.println("No bookings found");
            return false;
        }

        try {
            // 🔍 Find ticket
            Ticket foundTicket = null;

            for (Ticket t : user.getTicketsBooked()) {
                if (t.getTicket_id().equals(ticketId)) {
                    foundTicket = t;
                    break;
                }
            }

            if (foundTicket == null) {
                System.out.println("Ticket not found");
                return false;
            }

            // 🔑 VERY IMPORTANT (lambda fix)
            final Ticket ticketToCancel = foundTicket;

            // 🔔 Confirmation
            System.out.println("Ticket Details:");
            System.out.println(ticketToCancel.getTicketInfo());
            System.out.print("Are you sure you want to cancel? (Y/N): ");

            String choice = scanner.nextLine().trim();

            if (!choice.equalsIgnoreCase("Y")) {
                System.out.println("❌ Cancellation aborted");
                return false;
            }

            // 🚆 Load trains
            TrainService ts = new TrainService();

            Train train = ts.loadTrains().stream()
                    .filter(tr ->
                            tr.getTrainId()
                                    .equals(ticketToCancel.getTrain().getTrainId()))
                    .findFirst()
                    .orElse(null);

            if (train == null) {
                System.out.println("Train not found");
                return false;
            }

            // 💺 Free seat (1 → 0)
            ts.freeSeat(
                    train,
                    ticketToCancel.getSeatRow(),
                    ticketToCancel.getSeatCol()
            );

            // 🗑 Remove ticket from user
            user.getTicketsBooked().remove(ticketToCancel);

            // 💾 Save files
            ts.saveTrains();        // trains.json
            saveUserListToFile();   // users.json

            System.out.println("✅ Ticket cancelled successfully");
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // ---------------- SEARCH TRAINS ----------------
    public List<Train> getTrains(String source, String destination) {
        try {
            TrainService ts = new TrainService();
            return ts.searchTrains(source, destination);
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}
