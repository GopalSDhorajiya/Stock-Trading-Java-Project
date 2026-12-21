package src;

import src.Services.StockServices;
import src.Services.UserServices;

import java.util.Optional;
import java.util.Scanner;

public class TradingApplication {
    private Scanner sc = new Scanner(System.in);
    private UserServices userServices = new UserServices();
    private StockServices stockServices = new StockServices();

    public TradingApplication() {
    }

    public void startApplication() {
        System.out.println("Welcome to Trading Application");

        while (true) {
            System.out.println("1. Login \n2. Exit");
            int option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1:
                    loginPage();
                    break;
                case 2:
                    return;
                default:
                    System.out.println("Invalid option");
            }
        }
    }

    private void loginPage() {

        System.out.print("\nEnter name : ");
        String name = sc.nextLine();
        System.out.print("\nEnter password : ");
        String password = sc.nextLine();

        Optional<?> optional = userServices.login_user(name, password);

        if (optional.isPresent()) {
            liveStockpage();
        } else {
            System.out.println("Sorry");
        }
    }
    private void liveStockpage()
    {
        try{
            while(true)
            {
                Thread.currentThread().sleep(1000);
                System.out.print(stockServices.getLatestPrice("D:\\Company\\pirimid\\02Core-java\\Stock-Trading-Java-Project\\data\\tcs_stock_values.txt"));
                System.out.print(" "+stockServices.getLatestPrice("D:\\Company\\pirimid\\02Core-java\\Stock-Trading-Java-Project\\data\\reliance_stock_values.txt"));
                System.out.print(" "+stockServices.getLatestPrice("D:\\Company\\pirimid\\02Core-java\\Stock-Trading-Java-Project\\data\\infosys_stock_values.txt"));
                System.out.println();
            }
        }
        catch (InterruptedException e)
        {
            System.out.println(e);
        }

    }
}
