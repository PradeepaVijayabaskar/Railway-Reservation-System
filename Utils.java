import java.security.MessageDigest;
import java.util.UUID;

public class Utils {
    public static String sha256(String str) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(str.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder();
            for(byte b : hash) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch(Exception e) { throw new RuntimeException(e); }
    }

    public static String generatePNR() {
        return "PNR" + UUID.randomUUID().toString().substring(0,8).toUpperCase();
    }
}
