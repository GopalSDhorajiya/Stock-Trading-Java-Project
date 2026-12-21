package src;

import src.Services.UserServices;

import java.util.Optional;
import java.util.Scanner;

public class TradingApplication {
    Scanner sc = new Scanner(System.in);
    UserServices userServices = new UserServices();

    public TradingApplication() {
    }

    void startApplication() {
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

    void loginPage() {

        System.out.print("\nEnter name : ");
        String name = sc.nextLine();
        System.out.print("\nEnter password : ");
        String password = sc.nextLine();

        Optional<?> optional = userServices.login_user(name, password);

        if (optional.isPresent()) {
            System.out.println("go to next page");
        } else {
            System.out.println("Sorry");
        }


    }
}
