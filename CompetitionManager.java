import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class CompetitionManager {
    private static final String FILE_NAME = "competitions.csv";
    private static final String HEADER = "name,competitiors,signUPDate,dueDate";
    
    //Reads all rows from the CSV file and puts them into an Array List.
    private static List<String> readRows() throws IOException {
        List<String> rows = new ArrayList<>();
        Path path = Paths.get(FILE_NAME);

        if(!Files.exists(path)) {
            return rows;
        }

        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line;
            boolean firstLine = true;

            while ((line = reader.readLine()) != null) {
                if (firstLine) {
                    firstLine=false;
                    if (line.trim().equalsIgnoreCase(HEADER)) {
                        continue;
                    }
                }
                if (!line.trim().isEmpty()) {
                    rows.add(line);
                }
            }
        }
        return rows;

    }

    //Helper method that rewrites competitions.csv with the header and given rows
    private static boolean writeRows(List<String> rows) {
        Path path = Paths.get(FILE_NAME);
        try (BufferedWriter writer = Files.newBufferedWriter(
            path,
            StandardCharsets.UTF_8,
            StandardOpenOption.CREATE,
            StandardOpenOption.TRUNCATE_EXISTING,
            StandardOpenOption.WRITE)) {
                writer.write(HEADER);
                writer.newLine();

                for (String row: rows) {
                    writer.write(row);
                    writer.newLine();
                }
                return true;
            } catch (IOException e) {
                System.err.println("Error writing " + FILE_NAME + ": " + e.getMessage());
                return false;
            }
    }
    public static boolean addCompetition(String name, List<String> competitiors, String signUpDate, String dueDate) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        String joinedCompetitors = "";
        if (competitiors != null && !competitiors.isEmpty()) {
            List<String> cleanNames = new ArrayList<>();
            for (String person : competitiors) {
                if (person != null && !person.trim().isEmpty()) {
                    cleanNames.add(person.trim().replace(",", " "));
                }
            }
            joinedCompetitors = String.join(";", cleanNames);
        }

        String cleanName = name.trim().replace(",", " ");
        String cleanSignUp = signUpDate == null ? "" : signUpDate.trim().replace(",", " ");
        String cleanDue = dueDate == null ? "" : dueDate.trim().replace(",", " ");

        String newRow = String.join(",", cleanName, joinedCompetitors, cleanSignUp, cleanDue);
        try {
            List<String> rows = readRows();
            rows.add(newRow);
            return writeRows(rows);
        } catch (IOException e) {
            System.err.println("Error reading " + FILE_NAME + ": " + e.getMessage());
            return false;
        }

    }

    public static boolean deleteCompetitions(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }

        String target = name.trim();

        try {
            List<String> rows = readRows();
            boolean removed = rows.removeIf(row -> {
                String[] parts = row.split(",", -1);
                return parts.length > 0 && parts[0].trim().equalsIgnoreCase(target);
            });

            if (!removed) {
                return false;
            }

            return writeRows(rows);
        } catch (IOException e) {
            System.err.println("Error reading " + FILE_NAME + ": " + e.getMessage());
            return false;
        }
    }
}
