package src.Exception;

public class InSufficientStockException extends  RuntimeException{
    public  InSufficientStockException(String message){
        super(message);
    }
}
