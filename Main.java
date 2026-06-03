import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Database.init(); // load data from files
        Scanner sc = new Scanner(System.in);
        AuthService auth = new AuthService();
        RailwaySystem system = new RailwaySystem();

        System.out.println("=== RAILWAY RESERVATION SYSTEM ===");
        while (true) {
            System.out.println("\n1. Login\n2. Register\n3. Exit");
            System.out.print("Choice: ");
            String choice = sc.nextLine();
            if (choice.equals("1")) {
                System.out.print("Username: ");
                String u = sc.nextLine();
                System.out.print("Password: ");
                String p = sc.nextLine();
                User user = auth.login(u, p);
                if (user != null) {
                    System.out.println("Login successful. Welcome, " + user.getFullName());
                    system.startFor(user);
                } else {
                    System.out.println("Invalid username or password.");
                }
            } else if (choice.equals("2")) {
                System.out.print("Username: ");
                String u = sc.nextLine();
                System.out.print("Full Name: ");
                String name = sc.nextLine();
                System.out.print("Password: ");
                String p = sc.nextLine();
                boolean ok = auth.register(u, p, name);
                System.out.println(ok ? "Registration successful." : "Registration failed. Username may exist.");
            } else if (choice.equals("3")) {
                Database.saveAll();
                System.out.println("Exiting system.");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
        sc.close();
    }
}
