
public class Company {

    private String name;
    private double stockPrice;
    private double earningsPerShare;
    private double marketCap;
    private double debt;
    private double cash;
    private double ebitda;

    public Company(String name, double stockPrice,
                   double earningsPerShare, double marketCap,
                   double debt, double cash, double ebitda) {

        this.name = name;
        this.stockPrice = stockPrice;
        this.earningsPerShare = earningsPerShare;
        this.marketCap = marketCap;
        this.debt = debt;
        this.cash = cash;
        this.ebitda = ebitda;
    }

    public String getName() {
        return name;
    }

    public double getStockPrice() {
        return stockPrice;
    }

    public double getEarningsPerShare() {
        return earningsPerShare;
    }

    public double getMarketCap() {
        return marketCap;
    }

    public double getDebt() {
        return debt;
    }

    public double getCash() {
        return cash;
    }

    public double getEbitda() {
        return ebitda;
    }
}
