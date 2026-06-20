import java.util.*;

class Stock {
    private String symbol;
    private String name;
    private double price;

    public Stock(String symbol, String name, double price) {
        this.symbol = symbol;
        this.name = name;
        this.price = price;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}

class User {
    private double balance;
    private HashMap<String, Integer> portfolio;

    public User(double balance) {
        this.balance = balance;
        portfolio = new HashMap<>();
    }

    public void buyStock(Stock stock, int quantity) {
        double cost = stock.getPrice() * quantity;

        if (cost > balance) {
            System.out.println("Insufficient Balance!");
            return;
        }

        balance -= cost;
        portfolio.put(stock.getSymbol(),
                portfolio.getOrDefault(stock.getSymbol(), 0) + quantity);

        System.out.println("Successfully bought " + quantity +
                " shares of " + stock.getSymbol());
    }

    public void sellStock(Stock stock, int quantity) {

        if (!portfolio.containsKey(stock.getSymbol()) ||
                portfolio.get(stock.getSymbol()) < quantity) {

            System.out.println("Not enough shares to sell!");
            return;
        }

        balance += stock.getPrice() * quantity;

        portfolio.put(stock.getSymbol(),
                portfolio.get(stock.getSymbol()) - quantity);

        System.out.println("Successfully sold " + quantity +
                " shares of " + stock.getSymbol());
    }

    public void viewPortfolio(Map<String, Stock> market) {

        System.out.println("\n----- Portfolio -----");

        double totalValue = 0;

        for (String symbol : portfolio.keySet()) {

            int qty = portfolio.get(symbol);

            if (qty > 0) {
                double value = qty * market.get(symbol).getPrice();

                totalValue += value;

                System.out.println(symbol +
                        " | Shares: " + qty +
                        " | Value: ₹" + value);
            }
        }

        System.out.println("Cash Balance: ₹" + balance);
        System.out.println("Total Portfolio Value: ₹" + totalValue);
        System.out.println("Total Assets: ₹" + (balance + totalValue));
    }
}

public class StockTradingPlatform {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Map<String, Stock> market = new HashMap<>();

        market.put("TCS",
                new Stock("TCS", "Tata Consultancy Services", 3500));

        market.put("INFY",
                new Stock("INFY", "Infosys", 1600));

        market.put("RELIANCE",
                new Stock("RELIANCE", "Reliance Industries", 2800));

        User user = new User(100000);

        while (true) {

            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. View Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nAvailable Stocks:");

                    for (Stock stock : market.values()) {
                        System.out.println(
                                stock.getSymbol() +
                                " - " +
                                stock.getName() +
                                " : ₹" +
                                stock.getPrice());
                    }
                    break;

                case 2:
                    System.out.print("Enter Stock Symbol: ");
                    String buySymbol = sc.next().toUpperCase();

                    if (!market.containsKey(buySymbol)) {
                        System.out.println("Invalid Stock!");
                        break;
                    }

                    System.out.print("Enter Quantity: ");
                    int buyQty = sc.nextInt();

                    user.buyStock(market.get(buySymbol), buyQty);
                    break;

                case 3:
                    System.out.print("Enter Stock Symbol: ");
                    String sellSymbol = sc.next().toUpperCase();

                    if (!market.containsKey(sellSymbol)) {
                        System.out.println("Invalid Stock!");
                        break;
                    }

                    System.out.print("Enter Quantity: ");
                    int sellQty = sc.nextInt();

                    user.sellStock(market.get(sellSymbol), sellQty);
                    break;

                case 4:
                    user.viewPortfolio(market);
                    break;

                case 5:
                    System.out.println("Thank You!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}