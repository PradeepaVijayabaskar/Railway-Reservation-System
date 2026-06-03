public class Train {
    private String id;
    private String name;
    private String from;
    private String to;
    private String departTime;
    private String arriveTime;
    private int totalSeats;
    private int availableSeats;
    private double fare;

    public Train(String id, String name, String from, String to, String departTime, String arriveTime,
                 int totalSeats, int availableSeats, double fare) {
        this.id = id;
        this.name = name;
        this.from = from;
        this.to = to;
        this.departTime = departTime;
        this.arriveTime = arriveTime;
        this.totalSeats = totalSeats;
        this.availableSeats = availableSeats;
        this.fare = fare;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getFrom() { return from; }
    public String getTo() { return to; }
    public String getDepartTime() { return departTime; }
    public String getArriveTime() { return arriveTime; }
    public int getTotalSeats() { return totalSeats; }
    public int getAvailableSeats() { return availableSeats; }
    public double getFare() { return fare; }

    public void setAvailableSeats(int s) { this.availableSeats = s; }
    public void setFare(double f) { this.fare = f; }

    public String toCSV() {
        return id + "|" + name + "|" + from + "|" + to + "|" + departTime + "|" + arriveTime + "|" +
               totalSeats + "|" + availableSeats + "|" + fare;
    }

    public static Train fromCSV(String line) {
        String[] p = line.split("\\|");
        return new Train(p[0], p[1], p[2], p[3], p[4], p[5], Integer.parseInt(p[6]),
                         Integer.parseInt(p[7]), Double.parseDouble(p[8]));
    }
}
