
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CsvStore {

    public static void save(Path path, List<Company> companies)
            throws IOException {

        if (path.getParent() != null) {
            Files.createDirectories(path.getParent());
        }

        List<String> lines = new ArrayList<>();

        lines.add("name,stockPrice,earningsPerShare,"
                + "marketCap,debt,cash,ebitda");

        for (Company company : companies) {
            String line = company.getName() + ","
                    + company.getStockPrice() + ","
                    + company.getEarningsPerShare() + ","
                    + company.getMarketCap() + ","
                    + company.getDebt() + ","
                    + company.getCash() + ","
                    + company.getEbitda();

            lines.add(line);
        }

        Files.write(path, lines);
    }

    public static ArrayList<Company> load(Path path)
            throws IOException {

        ArrayList<Company> companies = new ArrayList<>();

        if (!Files.exists(path)) {
            return companies;
        }

        List<String> lines = Files.readAllLines(path);

        for (int i = 1; i < lines.size(); i++) {
            String[] fields = lines.get(i).split(",", -1);

            if (fields.length != 7) {
                throw new IOException(
                        "Invalid CSV row: " + (i + 1));
            }

            try {
                Company company = new Company(
                        fields[0],
                        Double.parseDouble(fields[1]),
                        Double.parseDouble(fields[2]),
                        Double.parseDouble(fields[3]),
                        Double.parseDouble(fields[4]),
                        Double.parseDouble(fields[5]),
                        Double.parseDouble(fields[6])
                );

                companies.add(company);

            } catch (NumberFormatException e) {
                throw new IOException(
                        "Invalid number on CSV row " + (i + 1), e);
            }
        }

        return companies;
    }
}
