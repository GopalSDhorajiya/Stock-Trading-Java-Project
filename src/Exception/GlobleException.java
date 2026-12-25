package src.Exception;

public class GlobleException {
    public static void handleException(Exception exception)
    {
        System.out.println("Exception :" + exception.getClass().getName());
        System.out.println("Message :" + exception.getMessage());
    }
}
