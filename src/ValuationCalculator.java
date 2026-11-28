
public class ValuationCalculator {

    public static double peRatio(Company company) {
        double eps = company.getEarningsPerShare();

        // P/E is not meaningful when earnings are zero or negative.
        if (eps <= 0) {
            return Double.NaN;
        }

        return company.getStockPrice() / eps;
    }

    public static double enterpriseValue(Company company) {
        return company.getMarketCap()
                + company.getDebt()
                - company.getCash();
    }

    public static double evToEbitda(Company company) {
        double ebitda = company.getEbitda();

        // Avoid reporting misleading valuation multiples.
        if (ebitda <= 0) {
            return Double.NaN;
        }

        return enterpriseValue(company) / ebitda;
    }

    public static String formatMultiple(double value) {
        if (!Double.isFinite(value)) {
            return "N/A";
        }

        return String.format("%.2fx", value);
    }
}

