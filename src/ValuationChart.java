
import java.util.List;

public class ValuationChart {

    public static void display(List<Company> companies) {

        if (companies.isEmpty()) {
            System.out.println("No companies to display.");
            return;
        }

        System.out.println("\n=== EV/EBITDA COMPARISON ===");
        System.out.println("Each # represents approximately 1x.");

        for (Company company : companies) {

            double ratio =
                    ValuationCalculator.evToEbitda(company);

            if (!Double.isFinite(ratio) || ratio < 0) {
                System.out.printf("%-20s | N/A%n",
                        company.getName());
                continue;
            }

            // Limit the number of bars so the chart fits in the terminal.
            int barLength = (int) Math.min(
                    50, Math.round(ratio));

            String bar = "#".repeat(barLength);

            System.out.printf("%-20s | %-50s %s%n",
                    company.getName(),
                    bar,
                    ValuationCalculator.formatMultiple(ratio));
        }
    }
}
