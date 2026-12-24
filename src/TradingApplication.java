package src;

import src.Entity.Stock;
import src.Entity.StockTransaction;
import src.Entity.User;
import src.Services.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;

public class TradingApplication {
    private Scanner sc = new Scanner(System.in);
    private UserServices userServices;
    private TransactionServices transactionServices;
    private StockManagementService stockManagementService;
    private StockOprationServices stockOprationServices;
    private User currentUser = null;

    public TradingApplication(final UserServices userServices, final TransactionServices transactionServices, final StockManagementService stockManagementService, final StockOprationServices stockOprationServices) {
        this.userServices = userServices;
        this.transactionServices = transactionServices;
        this.stockManagementService = stockManagementService;
        this.stockOprationServices = stockOprationServices;
    }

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
            dashboard();
        } else {
            loginPage();
            System.out.println("Sorry");
        }
    }

    private void dashboard() {
        int option = 0;
        while (true) {
            clearScreen();
            System.out.println("Hello "+currentUser.getName()+"!!");
            System.out.println("1. Portfolio ");
            System.out.println("2. Live Market");
            System.out.println("3. View Transaction");
            System.out.println("4. Logout");
            option = sc.nextInt();
            sc.nextLine();
            if (option >= 1 && option <= 4) {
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
        }
    }

    private void portfolio() {
        int option = 0;
        while (true) {
            clearScreen();
            System.out.println("Hello "+currentUser.getName()+" Your Portfolio  :- ");
            System.out.println(currentUser.toString());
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
        clearScreen();
        System.out.println("Hello " + currentUser.getName() + "!");
        System.out.println("Current Balance :" + currentUser.getBalance());
        List<Stock> stocks = stockManagementService.getAllStocks();
        stocks.stream().forEach(stock -> {
            System.out.print(stock.getCompany_name());
            System.out.println(" :" + stockManagementService.getLatestPrice(stock));
        });
        for(int i = 0 ; i < stocks.size() ; i++) {
            System.out.print(i*2+1+" ");
            System.out.println(stocks.get(i).getCompany_name()+" BUY");

            System.out.print(i*2+2+" ");
            System.out.println(stocks.get(i).getCompany_name()+" SELL");
        }
        System.out.println((stocks.size()*2 + 1) + ". REFRESH STOCK");
        System.out.println((stocks.size()*2 + 2) +". BACK");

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
                stockOprationServices.sellStock(currentUser,stocks.get(option/2-1),quantity);
            }
            else {
                stockOprationServices.buyStock(currentUser,stocks.get(option/2),quantity);
            }
        }
        else if(option == stocks.size()*2+2)
        {
            dashboard();
            return;
        }
        liveStockpage();
    }

    private void viewTransaction()
    {
        clearScreen();
        List<StockTransaction> transactions = transactionServices.getTransactionbyuserid(currentUser.getId());
        transactions.stream().forEach(System.out::println);
        Map<Stock, Integer> holdingStock = stockOprationServices.holdingStockbyuserID(currentUser.getId());

        holdingStock.forEach((key,value)->{
            System.out.print(key.getCompany_name()+" - ");
            System.out.println(value);
        });

        System.out.println("Press for back...");
        sc.nextLine();
        dashboard();
    }

    private  void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}

