
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final ArrayList<Company> companies =
            new ArrayList<>();

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            System.out.println("\n=== INTRINSIC ===");
            System.out.println("1. Add Company");
            System.out.println("2. View Valuations");
            System.out.println("3. Exit");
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
                    running = false;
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

        double price = readNumber("Stock price: ");
        double eps = readNumber("Earnings per share: ");
        double cap = readNumber("Market capitalization: ");
        double debt = readNumber("Total debt: ");
        double cash = readNumber("Cash: ");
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

    private static double readNumber(String prompt) {
        while (true) {
            System.out.print(prompt);

            try {
                double value = Double.parseDouble(
                        scanner.nextLine().trim()
                );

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
}


