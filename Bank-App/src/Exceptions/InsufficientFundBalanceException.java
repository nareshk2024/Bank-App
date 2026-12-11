package Exceptions;

public class InsufficientFundBalanceException extends RuntimeException{
    public InsufficientFundBalanceException(String message) {
        super(message);
    }
}
