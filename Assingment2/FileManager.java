import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    static final List<Country> Countries = new ArrayList<>();
    private static final String DATA_FOLDER = "data";

    // Return a list of countries

    public static List<Country> loadCountries() throws IOException {
        File countriesFile = new File(DATA_FOLDER, "countries.csv");
        if (!countriesFile.exists()) {
            throw new FileNotFoundException("File not found: " + countriesFile.getAbsolutePath());
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(countriesFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                try {
                    Country country = Country.parseFrom(line);
                    Countries.add(country);
                } catch (IllegalArgumentException e) {
                    System.out.println("Error parsing line: " + line);
                    System.out.println("Skipping line...");
                }
            }
            System.out.println("Data loaded: " + Countries.size() + " countries");
        } catch (IOException e) {
            System.out.println("Error loading data from file: " + countriesFile.getAbsolutePath());
            System.out.println(e.getMessage());
        }
        return Countries;
    }

    public static void saveCountries(List<Country> countries, String fileName) {
        File f = new File(DATA_FOLDER, fileName);
        
        try (BufferedWriter bWriter = new BufferedWriter(new FileWriter(f))) {
            for (Country country : countries) {
                bWriter.write(country.parseTo());
                bWriter.newLine(); // Add a new line after each entry
            }
        } catch (IOException e) {
            System.err.println("Error while writing to the file: " + e.getMessage());
        }
    }

}
