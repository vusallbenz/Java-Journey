import java.io.IOException;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class GDPDemo {
    public static void main(String[] args) {
        try {
            List<Country> countries = FileManager.loadCountries();
            System.out.println(countries.toString());
            System.out.println();
            sort(countries, "name", "asc");
            System.out.println(countries);
            System.out.println();
            FileManager.saveCountries(countries, "sortedCountriesBasedOnFieldInAscendingOrder.csv");
            sort(countries, "name", "desc");
            FileManager.saveCountries(countries, "sortedCountriesBasedOnFieldInDescendingOrder.csv");
            ;
            FileManager.saveCountries(filterByContinent(countries,"Europe"),"filteredCountriesBasedOnContinent.csv");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    static void sort(List<Country> countries, String fieldName, String order) {
        Comparator<Country> comparator;

        switch (fieldName) {
            case "name":
                comparator = Comparator.comparing(Country::getCountryName);
                break;
            case "population":
                comparator = Comparator.comparingDouble(Country::getPopultion);
                break;
            default:
                throw new IllegalArgumentException("Invalid field name: " + fieldName);
        }

        if (order.equals("desc")) {
            comparator = comparator.reversed();
        }

        Collections.sort(countries, comparator);
    }

    static List<Country> filterByContinent(List<Country> countries, String continent) {
        return countries.stream().filter((Country c) -> c.getContinent().equals(continent)).toList();

    }

}
