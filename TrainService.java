import java.util.*;
import java.util.stream.Collectors;

public class TrainService {
    public List<Train> search(String from, String to) {
        return Database.trains.values().stream()
                .filter(t -> t.getFrom().equalsIgnoreCase(from) && t.getTo().equalsIgnoreCase(to))
                .collect(Collectors.toList());
    }

    public Train findById(String id) {
        return Database.trains.get(id);
    }

    public boolean addTrain(Train t) {
        if(Database.trains.containsKey(t.getId())) return false;
        Database.trains.put(t.getId(), t);
        Database.saveTrains();
        return true;
    }

    public boolean updateSeats(String id, int newSeats) {
        Train t = Database.trains.get(id);
        if(t == null) return false;
        int booked = t.getTotalSeats() - t.getAvailableSeats();
        if(newSeats < booked) return false;
        t.setAvailableSeats(newSeats - booked);
        Database.saveTrains();
        return true;
    }

    public boolean updateFare(String id, double fare) {
        Train t = Database.trains.get(id);
        if(t == null) return false;
        t.setFare(fare);
        Database.saveTrains();
        return true;
    }
}
