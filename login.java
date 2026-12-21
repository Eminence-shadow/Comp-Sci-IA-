import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Login{
    private static final String CSV_FILE = "loginInfo.csv";
    
    public static boolean authenticate(String username, String password) {
        if (username == null || password == null) {
            return false;
        }

        String cleanUser = username.trim();
        Path path = Paths.get(CSV_FILE);

        if (!Files.exists(path)) {
            System.out.println("Could not find" + CSV_FILE);
            return false;
        }

        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;
            boolean isFirstLine = true;

            while ((line = reader.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    if (line.toLowerCase().startsWith("username,")) {
                        continue;
                    }
                }
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",");
                if (parts.length >= 2) {
                    String csvUser = parts[0].trim();
                    String csvPassword = parts[1].trim();
                    if (csvUser.equals(cleanUser) && csvPassword.equals(password)) {
                        return true;
                    }
                }
            }
        }

        catch (IOException e) {
            System.err.println("Error reading" + CSV_FILE + ": " + e.getMessage());
        }
        return false;
    }
    
   
}
