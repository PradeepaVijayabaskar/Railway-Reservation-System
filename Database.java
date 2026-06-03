import java.io.*;
import java.util.*;

public class Database {
    public static Map<String, User> users = new HashMap<>();
    public static Map<String, Train> trains = new LinkedHashMap<>();
    public static Map<String, Booking> bookings = new LinkedHashMap<>();

    public static void init() {
        loadUsers();
        loadTrains();
        loadBookings();
        if(!users.containsKey("admin")) {
            User admin = new User("admin", Utils.sha256("admin123"), "Administrator", "admin");
            users.put(admin.getUsername(), admin);
            saveUsers();
        }
    }

    public static void loadUsers() {
        File f = new File("users.txt");
        if(!f.exists()) return;
        try(BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while((line = br.readLine()) != null) {
                if(line.trim().isEmpty()) continue;
                User u = User.fromCSV(line);
                users.put(u.getUsername(), u);
            }
        } catch(Exception e) { e.printStackTrace(); }
    }

    public static void saveUsers() {
        try(PrintWriter pw = new PrintWriter(new FileWriter("users.txt"))) {
            for(User u : users.values()) pw.println(u.toCSV());
        } catch(Exception e) { e.printStackTrace(); }
    }

    public static void loadTrains() {
        File f = new File("trains.txt");
        if(!f.exists()) return;
        try(BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while((line = br.readLine()) != null) {
                if(line.trim().isEmpty()) continue;
                Train t = Train.fromCSV(line);
                trains.put(t.getId(), t);
            }
        } catch(Exception e) { e.printStackTrace(); }
    }

    public static void saveTrains() {
        try(PrintWriter pw = new PrintWriter(new FileWriter("trains.txt"))) {
            for(Train t : trains.values()) pw.println(t.toCSV());
        } catch(Exception e) { e.printStackTrace(); }
    }

    public static void loadBookings() {
        File f = new File("bookings.txt");
        if(!f.exists()) return;
        try(BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while((line = br.readLine()) != null) {
                if(line.trim().isEmpty()) continue;
                Booking b = Booking.fromCSV(line);
                bookings.put(b.getPnr(), b);
            }
        } catch(Exception e) { e.printStackTrace(); }
    }

    public static void saveBookings() {
        try(PrintWriter pw = new PrintWriter(new FileWriter("bookings.txt"))) {
            for(Booking b : bookings.values()) pw.println(b.toCSV());
        } catch(Exception e) { e.printStackTrace(); }
    }

    public static void saveAll() {
        saveUsers();
        saveTrains();
        saveBookings();
    }
}
