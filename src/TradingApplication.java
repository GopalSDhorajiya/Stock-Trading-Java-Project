package src;

import src.Entity.Stock;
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
            if (option >= 1 && option <= 2) {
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
            loginPage();
            System.out.println("Sorry");
        }
    }

    private void liveStockpage() {
        System.out.println("Hello " + currentUser.getName() + "!");
        System.out.println("Current Balance :" + currentUser.getBalance());
        List<Stock> stocks = stockServices.getallStock();

        for(int i = 0 ; i < stocks.size() ; i++) {
            System.out.print(i*2+1+" ");
            System.out.println(stocks.get(i).getCompany_name()+" BUY");

            System.out.print(i*2+2+" ");
            System.out.println(stocks.get(i).getCompany_name()+" SELL");
        }
        System.out.println((stocks.size()*2 + 1) + ". VIEW TRANSACTION");
        System.out.println((stocks.size()*2 + 2) +". LOGOUT");

        int option;

        int quantity = 0;
        while (true) {
            option = sc.nextInt();
            sc.nextLine();
            if (option < 0 || option > (stocks.size()*2 + 2)) {
                System.out.println("Invalid option");
            } else {
                break;
            }
        }
        if (option <= (stocks.size()*2)) {
            System.out.println("Quantity :");
            quantity = sc.nextInt();
            sc.nextLine();
        }
        if(stocks.size()*2 >= option)
        {
            int isBuy =  option%2;
            if(isBuy == 0)
            {
                stockServices.SellStock(currentUser,stocks.get(option/2-1),quantity);
            }
            else {
                stockServices.BuyStock(currentUser,stocks.get(option/2),quantity);
            }
        }
        else if(option == stocks.size()*2+2)
        {
            currentUser = null;
            loginPage();
            return;
        }
        else
        {
            List<StockTransaction> transactions = transactionServices.getTransactionbyuserid(currentUser.getId());
            transactions.stream().forEach(System.out::println);
            Map<Stock, Integer> holdingStock = stockServices.holdingStockbyuserID(currentUser.getId());
            System.out.println(holdingStock);
        }
        liveStockpage();
    }

}
