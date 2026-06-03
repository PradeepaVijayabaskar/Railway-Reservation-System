import java.util.*;
import java.time.LocalDate;

public class RailwaySystem {
    private Scanner sc = new Scanner(System.in);
    private TrainService trainService = new TrainService();
    private BookingService bookingService = new BookingService();

    public void startFor(User user) {
        boolean isAdmin = user.getRole().equalsIgnoreCase("admin");

        while (true) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Search Trains");
            System.out.println("2. Book Ticket");
            System.out.println("3. View Bookings");
            System.out.println("4. Cancel Booking");

            if (isAdmin) {
                System.out.println("5. Add Train");
                System.out.println("6. Update Train Seats/Fare");
                System.out.println("7. Logout");
            } else {
                System.out.println("5. Logout");
            }

            System.out.print("Choice: ");
            String choice = sc.nextLine();

            try {
                if (choice.equals("1")) searchTrains();
                else if (choice.equals("2")) bookTicket(user);
                else if (choice.equals("3")) viewBookings(user);
                else if (choice.equals("4")) cancelBooking(user);
                else if (isAdmin && choice.equals("5")) adminAddTrain();
                else if (isAdmin && choice.equals("6")) adminUpdateTrain();
                else if ((isAdmin && choice.equals("7")) || (!isAdmin && choice.equals("5"))) break;
                else System.out.println("Invalid choice.");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void searchTrains() {
        System.out.print("From: ");
        String from = sc.nextLine();
        System.out.print("To: ");
        String to = sc.nextLine();

        List<Train> trains = trainService.search(from, to);
        if (trains.isEmpty()) {
            System.out.println("No trains found.");
        } else {
            System.out.printf("%-8s %-15s %-6s %-6s %-6s %-6s %-6s\n",
                    "ID", "Name", "From", "To", "Dep", "Arr", "Avail");
            for (Train t : trains) {
                System.out.printf("%-8s %-15s %-6s %-6s %-6s %-6s %-6d\n",
                        t.getId(), t.getName(), t.getFrom(), t.getTo(),
                        t.getDepartTime(), t.getArriveTime(), t.getAvailableSeats());
            }
        }
    }

    private void bookTicket(User user) {
        System.out.print("Train ID: ");
        String id = sc.nextLine();
        Train t = trainService.findById(id);
        if (t == null) {
            System.out.println("Train not found.");
            return;
        }

        System.out.print("Seats: ");
        int seats = Integer.parseInt(sc.nextLine());

        System.out.print("Date (YYYY-MM-DD, leave blank for today): ");
        String date = sc.nextLine();
        if (date.isEmpty()) date = LocalDate.now().toString();

        Booking booking = bookingService.book(user.getUsername(), id, seats, date);
        if (booking != null) {
            System.out.println("Booking successful! PNR: " + booking.getPnr() +
                    ", Amount: " + booking.getAmount());
        } else {
            System.out.println("Booking failed. Not enough seats or invalid train.");
        }
    }

    private void viewBookings(User user) {
        List<Booking> bookings = bookingService.listByUser(user.getUsername());
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
        } else {
            System.out.println("Your bookings:");
            for (Booking b : bookings) {
                System.out.printf("PNR: %s | Train: %s | Seats: %d | Date: %s | Amount: %.2f\n",
                        b.getPnr(), b.getTrainId(), b.getSeats(), b.getDate(), b.getAmount());
            }
        }
    }

    private void cancelBooking(User user) {
        System.out.print("Enter PNR to cancel: ");
        String pnr = sc.nextLine();
        boolean success = bookingService.cancel(pnr, user.getUsername());
        System.out.println(success ? "Booking cancelled." : "Cancel failed. Check PNR.");
    }

    private void adminAddTrain() {
        System.out.print("Train ID: ");
        String id = sc.nextLine();
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("From: ");
        String from = sc.nextLine();
        System.out.print("To: ");
        String to = sc.nextLine();
        System.out.print("Departure Time: ");
        String dep = sc.nextLine();
        System.out.print("Arrival Time: ");
        String arr = sc.nextLine();
        System.out.print("Total Seats: ");
        int seats = Integer.parseInt(sc.nextLine());
        System.out.print("Fare: ");
        double fare = Double.parseDouble(sc.nextLine());

        boolean ok = trainService.addTrain(new Train(id, name, from, to, dep, arr, seats, seats, fare));
        System.out.println(ok ? "Train added successfully." : "Failed to add train. ID may exist.");
    }

    private void adminUpdateTrain() {
        System.out.print("Train ID to update: ");
        String id = sc.nextLine();
        System.out.println("1. Update Seats");
        System.out.println("2. Update Fare");
        System.out.print("Choice: ");
        String ch = sc.nextLine();

        if (ch.equals("1")) {
            System.out.print("New total seats: ");
            int seats = Integer.parseInt(sc.nextLine());
            boolean ok = trainService.updateSeats(id, seats);
            System.out.println(ok ? "Seats updated." : "Failed to update seats.");
        } else if (ch.equals("2")) {
            System.out.print("New fare: ");
            double fare = Double.parseDouble(sc.nextLine());
            boolean ok = trainService.updateFare(id, fare);
            System.out.println(ok ? "Fare updated." : "Failed to update fare.");
        } else {
            System.out.println("Invalid choice.");
        }
    }
}
