import java.util.*;
public class BookingService {
    private TrainService trainService = new TrainService();

    public Booking book(String username, String trainId, int seats, String date) {
        Train t = trainService.findById(trainId);
        if(t == null || seats > t.getAvailableSeats()) return null;
        t.setAvailableSeats(t.getAvailableSeats() - seats);
        Database.saveTrains();
        Booking b = new Booking(Utils.generatePNR(), username, trainId, seats, date, seats * t.getFare());
        Database.bookings.put(b.getPnr(), b);
        Database.saveBookings();
        return b;
    }

    public boolean cancel(String pnr, String username) {
        Booking b = Database.bookings.get(pnr);
        if(b == null || !b.getUsername().equals(username)) return false;
        Train t = trainService.findById(b.getTrainId());
        if(t != null) t.setAvailableSeats(t.getAvailableSeats() + b.getSeats());
        Database.bookings.remove(pnr);
        Database.saveBookings();
        Database.saveTrains();
        return true;
    }

    public List<Booking> listByUser(String username) {
        List<Booking> list = new ArrayList<>();
        for(Booking b : Database.bookings.values()) {
            if(b.getUsername().equals(username)) list.add(b);
        }
        return list;
    }
}
