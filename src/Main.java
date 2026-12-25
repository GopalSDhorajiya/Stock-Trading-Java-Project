package src;

import src.Config.AppConfig;

class Main {
    public static void main(String[] args) {

        AppConfig appConfig = new AppConfig();

    //    appConfig.getStockEngine().start(); // Start gerating new price

        appConfig.getTradingApplication().startApplication(); // for user intraction

//        appConfig.getStockEngine().close();
    }
}