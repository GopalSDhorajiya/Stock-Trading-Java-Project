package src;

import src.Entity.StockTransaction;
import src.Entity.User;
import src.Enums.Company;
import src.Services.StockServices;
import src.Services.TransactionServices;
import src.Services.TransactionServicesImpl;
import src.Services.UserServices;

import java.sql.SQLOutput;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;

public class TradingApplication {
    private Scanner sc = new Scanner(System.in);
    private UserServices userServices = new UserServices();
    private StockServices stockServices = new StockServices();
    private TransactionServices transactionServices = new TransactionServicesImpl();
    User currentUser = null;

    public TradingApplication() {
    }

    public void startApplication() {
        System.out.println("Welcome to Trading Application");
        int option = 0;
        while (true) {
            System.out.println("1. Login \n2. Exit");
            option = sc.nextInt();
            sc.nextLine();
            if(option >= 1 && option <= 2){
                break;
            }
        }
        switch (option) {
            case 1:
                loginPage();
                break;
        }
    }

    private void loginPage() {

        System.out.print("\nEnter name : ");
        String name = sc.nextLine();
        System.out.print("\nEnter password : ");
        String password = sc.nextLine();

        Optional<User> optional = userServices.login_user(name, password);

        if (optional.isPresent()) {
            currentUser = optional.get();
            liveStockpage();
        } else {
            System.out.println("Sorry");
        }
    }

    private void liveStockpage() {
        System.out.println("Hello " + currentUser.getName() + "!");
        System.out.println("Current Balance :" + currentUser.getBalance());

            System.out.println("1. TCS BUY");
            System.out.println("2. TCS SELL");
            System.out.println("3. RELIANCE BUY");
            System.out.println("4. RELIANCE SELL");
            System.out.println("5. INFOSYS BUY");
            System.out.println("6. INFOSYS SELL");
            System.out.println("7. VIEW TRANSACTION");
            System.out.println("8. LOGOUT");

            int option;

            int quantity = 0;
            while (true) {
                option = sc.nextInt();
                sc.nextLine();
                if (option < 0 || option > 8) {
                    System.out.println("Invalid option");
                } else {
                    break;
                }
            }
            if (option > 0 && option < 7) {
                quantity = sc.nextInt();
                sc.nextLine();
            }
            switch (option) {
                case 1:
                    stockServices.BuyStock(currentUser,Company.TCS, quantity);
                    break;
                case 2:
                    stockServices.SellStock(currentUser,Company.TCS, quantity);
                    break;
                case 3:
                    stockServices.BuyStock(currentUser,Company.RELIANCE, quantity);
                    break;
                case 4:
                    stockServices.SellStock(currentUser,Company.RELIANCE, quantity);
                    break;
                case 5:
                    stockServices.BuyStock(currentUser,Company.INFOSYS, quantity);
                    break;
                case 6:
                    stockServices.SellStock(currentUser,Company.INFOSYS, quantity);
                    break;
                case 7: // Show Transaction History
                    List<StockTransaction> transactions = transactionServices.getTransactionbyuserid(currentUser.getId());
                    transactions.stream().forEach(System.out::println);
                    Map<Company,Integer> holdingStock = stockServices.holdingStockbyuserID(currentUser.getId());
                    System.out.println(holdingStock);
                    break;
                case 8: // Logout
                    currentUser = null;
                    loginPage();
                    break;

            }

        }


}
