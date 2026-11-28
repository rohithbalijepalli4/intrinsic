
public class CalculatorTest {

    public static void main(String[] args) {

        Company company = new Company(
                "Example Corp",
                50,
                5,
                500000000,
                100000000,
                50000000,
                75000000
        );

        double pe = ValuationCalculator.peRatio(company);
        double ev = ValuationCalculator.enterpriseValue(company);
        double evEbitda = ValuationCalculator.evToEbitda(company);

        System.out.println("Company: " + company.getName());

        System.out.println("P/E Ratio: "
                + ValuationCalculator.formatMultiple(pe));

        System.out.printf("Enterprise Value: $%,.2f%n", ev);

        System.out.println("EV/EBITDA: "
                + ValuationCalculator.formatMultiple(evEbitda));
    }
}

