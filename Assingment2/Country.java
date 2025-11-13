
public class Country {
    private String id;
    private String countryName;
    private String continent;
    private Double popultion;
    private Double IMF_GDP;
    private Double UN_GDP;
    private Double IMF_GDP_per_capita;
    private Double UN_GDP_per_capita;

    public Country(String id, String countryName, String continent, double popultion, double IMF_GDP, double UN_GDP,
            double IMF_GDP_per_capita) {
        this.id = id;
        this.countryName = countryName;
        this.continent = continent;
        if(popultion>=0){
        this.popultion = popultion;
        }else{
        throw new InvalidCountryDataException("Population input can not be negative");
        }
        this.IMF_GDP = IMF_GDP;
        this.UN_GDP = UN_GDP;
        this.IMF_GDP_per_capita = IMF_GDP_per_capita;
        this.UN_GDP_per_capita = UN_GDP / popultion;
    }

    // Getters for all fields
    public String getId() {
        return id;
    }

    public String getCountryName() {
        return countryName;
    }

    public String getContinent() {
        return continent;
    }

    public double getPopultion() {
        return popultion;
    }

    public double getIMF_GDP() {
        return IMF_GDP;
    }

    public double getUN_GDP() {
        return UN_GDP;
    }

    public double getIMF_GDP_per_capita() {
        return IMF_GDP_per_capita;
    }

    public double getUN_GDP_per_capita() {
        return UN_GDP_per_capita;
    }

    // toString method

    public String toString() {
        return this.getId() + "," + this.getCountryName() + "," + this.getContinent() + "," + this.getPopultion()
                + "," + this.getIMF_GDP() + "," + this.getUN_GDP() + "," + this.getIMF_GDP_per_capita() + ","
                + this.getUN_GDP_per_capita();
    }

    public static Country parseFrom(String countryRecord) {
        String[] fields = countryRecord.split(",");
        if (fields.length != 9) {
            throw new InvalidCountryDataException("Invalid number of fields in country record");
        }
        try {
            String id = fields[1];
            String countryName = fields[2];
            String continent = fields[3];
            Double population = Double.parseDouble(fields[4]);
            Double IMF_GDP = Double.parseDouble(fields[5]);
            Double UN_GDP = Double.parseDouble(fields[6]);
            Double IMF_GDP_per_capita = Double.parseDouble(fields[7]);
            return new Country(id, countryName, continent, population, IMF_GDP, UN_GDP, IMF_GDP_per_capita);
        } catch (NumberFormatException e) {
            throw new InvalidCountryDataException("Invalid data format in country record");
        }
    }

    public String parseTo() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.getId()).append(",")
                .append(this.getCountryName()).append(",")
                .append(this.getContinent()).append(",")
                .append(this.getPopultion()).append(",")
                .append(this.getIMF_GDP()).append(",")
                .append(this.getUN_GDP()).append(",")
                .append(this.getIMF_GDP_per_capita()).append(",")
                .append(this.getUN_GDP_per_capita());
        return sb.toString();
    }

    public static String parseTo(Country countryInstance) {
        return countryInstance.parseTo();
    }
}
