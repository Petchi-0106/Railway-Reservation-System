package exceptions;

public class TrainNotFoundException extends Exception {
    public TrainNotFoundException(String message) {
        super(message);
    }
}