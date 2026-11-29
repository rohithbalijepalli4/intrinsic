
import java.util.ArrayList;
import java.util.Scanner;
import java.io.IOException;
import java.nio.file.Path;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final ArrayList<Company> companies = new ArrayList<>();

    private static final Path DATA_FILE =
            Path.of("data", "companies.csv");

    public static void main(String[] args) {

        // Load previously saved companies when the program starts.
        try {
            companies.addAll(CsvStore.load(DATA_FILE));

            System.out.println("Loaded " + companies.size()
                    + " saved companies.");

        } catch (IOException e) {
            System.out.println("Unable to load saved data: "
                    + e.getMessage());
            return;
        }

        boolean running = true;

        while (running) {
            System.out.println("\n=== INTRINSIC ===");
            System.out.println("1. Add Company");
            System.out.println("2. View Valuations");
            System.out.println("3. Compare Companies");
            System.out.println("4. Save Companies");
            System.out.println("5. Save and Exit");
	    System.out.println("6. View Valuation Chart");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addCompany();
                    break;

                case "2":
                    viewCompanies();
                    break;

                case "3":
                    compareCompanies();
                    break;

                case "4":
                    saveCompanies();
                    break;

                case "5":
                    if (saveCompanies()) {
                        running = false;
                    }
                    break;

   	        case "6":
       		    ValuationChart.display(companies);
       		    break;

                default:
                    System.out.println("Invalid option.");
            }
        }

        System.out.println("Thank you for using Intrinsic!");
    }

    private static void addCompany() {

        System.out.print("Company name: ");
        String name = scanner.nextLine();

        // Commas would interfere with the simple CSV storage format.
        while (name.isBlank() || name.contains(",")) {
            System.out.println(
                    "Company name cannot be empty or contain commas.");

            System.out.print("Company name: ");
            name = scanner.nextLine();
        }

        double price = readNonNegative("Stock price: ");
        double eps = readNumber("Earnings per share: ");
        double cap = readNonNegative("Market capitalization: ");
        double debt = readNonNegative("Total debt: ");
        double cash = readNonNegative("Cash: ");
        double ebitda = readNumber("EBITDA: ");

        Company company = new Company(
                name, price, eps, cap, debt, cash, ebitda
        );

        companies.add(company);

        System.out.println("Company added successfully.");
    }

    private static void viewCompanies() {

        if (companies.isEmpty()) {
            System.out.println("No companies added yet.");
            return;
        }

        for (Company company : companies) {

            System.out.println("\n" + company.getName());

            double ev =
                    ValuationCalculator.enterpriseValue(company);

            double pe =
                    ValuationCalculator.peRatio(company);

            double evEbitda =
                    ValuationCalculator.evToEbitda(company);

            System.out.printf("Enterprise Value: $%,.2f%n", ev);

            System.out.println("P/E Ratio: "
                    + ValuationCalculator.formatMultiple(pe));

            System.out.println("EV/EBITDA: "
                    + ValuationCalculator.formatMultiple(evEbitda));
        }
    }

    private static void compareCompanies() {

        if (companies.size() < 2) {
            System.out.println("Add at least two companies first.");
            return;
        }

        System.out.println("\nAvailable Companies:");

        for (int i = 0; i < companies.size(); i++) {
            System.out.println((i + 1) + ". "
                    + companies.get(i).getName());
        }

        int first;
        int second;

        while (true) {

            int a = readInteger("First company number: ");
            int b = readInteger("Second company number: ");

            if (a < 1 || b < 1
                    || a > companies.size()
                    || b > companies.size()
                    || a == b) {

                System.out.println(
                        "Select two different valid companies.");
                continue;
            }

            // The menu starts at 1, but ArrayList indices start at 0.
            first = a - 1;
            second = b - 1;
            break;
        }

        Company companyA = companies.get(first);
        Company companyB = companies.get(second);

        System.out.println("\n=== VALUATION COMPARISON ===");

        System.out.printf("%-18s %-18s %-18s%n",
                "Metric",
                companyA.getName(),
                companyB.getName());

        System.out.printf("%-18s %-18s %-18s%n",
                "P/E Ratio",
                ValuationCalculator.formatMultiple(
                        ValuationCalculator.peRatio(companyA)),
                ValuationCalculator.formatMultiple(
                        ValuationCalculator.peRatio(companyB)));

        System.out.printf("%-18s %-18s %-18s%n",
                "EV/EBITDA",
                ValuationCalculator.formatMultiple(
                        ValuationCalculator.evToEbitda(companyA)),
                ValuationCalculator.formatMultiple(
                        ValuationCalculator.evToEbitda(companyB)));
    }

    private static boolean saveCompanies() {

        try {
            CsvStore.save(DATA_FILE, companies);

            System.out.println("Companies saved successfully.");
            return true;

        } catch (IOException e) {
            System.out.println("Unable to save companies: "
                    + e.getMessage());
            return false;
        }
    }

    private static int readInteger(String prompt) {

        while (true) {
            System.out.print(prompt);

            try {
                return Integer.parseInt(
                        scanner.nextLine().trim());

            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static double readNumber(String prompt) {

        while (true) {
            System.out.print(prompt);

            try {
                double value = Double.parseDouble(
                        scanner.nextLine().trim());

                if (!Double.isFinite(value)) {
                    System.out.println("Enter a finite number.");
                    continue;
                }

                return value;

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }


private static double readNonNegative(String prompt) {
    while (true) {
        double value = readNumber(prompt);

        if (value >= 0) {
            return value;
        }

        System.out.println("Value cannot be negative.");
    }
}


}
