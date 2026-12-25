package src;

import src.Entity.Stock;
import src.Entity.StockTransaction;
import src.Entity.User;
import src.Exception.GlobleException;
import src.Services.*;
import src.Utils.ConsoleUtils;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;

public class TradingApplication {
    final private Scanner sc = new Scanner(System.in);
    private final UserServices userServices;
    private final TransactionServices transactionServices;
    private final StockManagementService stockManagementService;
    private final StockOperationServices stockOperationServices;
    private  User currentUser = null;

    public TradingApplication(UserServices userServices, TransactionServices transactionServices, StockManagementService stockManagementService, StockOperationServices stockOperationServices) {
        this.userServices = userServices;
        this.transactionServices = transactionServices;
        this.stockManagementService = stockManagementService;
        this.stockOperationServices = stockOperationServices;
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

        Optional<User> optional = userServices.loginUser(name, password);

        if (optional.isPresent()) {
            currentUser = optional.get();
            dashboard();
        } else {
            System.out.println("Invalid user name or password!");
            loginPage();
        }
    }

    private void dashboard() {
        int option = 0;
        while (true) {
            ConsoleUtils.clearScreen();
            System.out.println("Hello "+currentUser.getName()+"!!");
            System.out.println("1. Portfolio ");
            System.out.println("2. Live Market");
            System.out.println("3. View Transaction");
            System.out.println("4. Logout");
            System.out.println("5. Exit");
            option = sc.nextInt();
            sc.nextLine();
            if (option >= 1 && option <= 5) {
                break;
            }
        }
        switch (option) {
            case 1:
                portfolio();
                break;
            case 2:
                liveStockpage();
                break;
            case 3:
                viewTransaction();
                break;
            case 4:
                currentUser = null;
                loginPage();
                break;
            case 5:
                currentUser = null;
                break;
        }
    }

    private void portfolio() {
        int option = 0;
        while (true) {
            ConsoleUtils.clearScreen();
            System.out.println("Hello "+currentUser.getName()+" Your Portfolio  :- ");
            System.out.println(currentUser.toString());
            Map<Stock, Integer> holdingStock = stockOperationServices.getStockHoldingByUserID(currentUser.getId());

            holdingStock.forEach((key,value)->{
                System.out.print(key.companyName()+" - ");
                System.out.println(value);
            });

            System.out.println("1. Add Funds");
            System.out.println("2. Back");
            option = sc.nextInt();
            sc.nextLine();
            if (option >= 1 && option <= 2) {
                break;
            }
        }
        switch (option) {
            case 1:
                System.out.print("Enter ammount to add :");
                int ammount = sc.nextInt();
                sc.nextLine();
                userServices.addAmmount(currentUser,new BigDecimal(ammount));
                portfolio();
                break;
            case 2:
                dashboard();
                break;
        }
    }

    private void liveStockpage() {
        System.out.println("Hello " + currentUser.getName() + "!");
        System.out.println("Current Balance :" + currentUser.getBalance());
        List<Stock> stocks = stockManagementService.getAllStocks();
        stocks.stream().forEach(stock -> {
            System.out.print(stock.companyName());
            System.out.print(" "+ stock.category());
            System.out.print(" " + stock.symbol());
            System.out.println(" price:" + stockManagementService.getLatestPrice(stock));
        });
        for(int i = 0 ; i < stocks.size() ; i++) {
            System.out.print(i*2+1+" ");
            System.out.println(stocks.get(i).companyName()+" BUY");

            System.out.print(i*2+2+" ");
            System.out.println(stocks.get(i).companyName()+" SELL");
        }
        System.out.println((stocks.size()*2 + 1) + ". REFRESH STOCK");
        System.out.println((stocks.size()*2 + 2) +". BACK");

        int option;

        int quantity = 0;
        while (true) {
            option = sc.nextInt();
            sc.nextLine();
            if (option <= 0 || option > (stocks.size()*2 + 2)) {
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
        try{
            if(stocks.size()*2 >= option)
            {
                int isBuy =  option%2;
                if(isBuy == 0)
                {
                    stockOperationServices.sellStock(currentUser,stocks.get(option/2-1),quantity);
                    System.out.println("Stock :" + stocks.get(option/2-1).companyName()+"quantity :"+ quantity+" Sold Successfully");
                }
                else {
                    stockOperationServices.buyStock(currentUser,stocks.get(option/2),quantity);
                    System.out.println("Stock :" + stocks.get(option/2).companyName()+"quantity :"+ quantity+" Buy Successfully");
                }
            }
            else if(option == stocks.size()*2+2)
            {
                dashboard();
                return;
            }
        }
        catch (Exception exception)
        {
            GlobleException.handler(exception);
        }
        liveStockpage();

    }

    private void viewTransaction() {
        ConsoleUtils.clearScreen();
        List<StockTransaction> transactions = transactionServices.getTransactionbyuserid(currentUser.getId());
        transactions.stream().forEach(System.out::println);

        System.out.println("Press for back...");
        sc.nextLine();
        dashboard();
    }


}

