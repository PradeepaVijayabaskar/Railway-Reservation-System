public class Booking {
    private String pnr;
    private String username;
    private String trainId;
    private int seats;
    private String date;
    private double amount;

    public Booking(String pnr, String username, String trainId, int seats, String date, double amount) {
        this.pnr = pnr;
        this.username = username;
        this.trainId = trainId;
        this.seats = seats;
        this.date = date;
        this.amount = amount;
    }

    public String getPnr() { return pnr; }
    public String getUsername() { return username; }
    public String getTrainId() { return trainId; }
    public int getSeats() { return seats; }
    public String getDate() { return date; }
    public double getAmount() { return amount; }

    public String toCSV() {
        return pnr + "|" + username + "|" + trainId + "|" + seats + "|" + date + "|" + amount;
    }

    public static Booking fromCSV(String line) {
        String[] p = line.split("\\|");
        return new Booking(p[0], p[1], p[2], Integer.parseInt(p[3]), p[4], Double.parseDouble(p[5]));
    }
}
