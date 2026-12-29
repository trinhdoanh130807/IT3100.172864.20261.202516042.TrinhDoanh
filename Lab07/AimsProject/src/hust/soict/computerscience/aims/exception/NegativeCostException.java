package hust.soict.computerscience.aims.exception;

public class NegativeCostException extends IllegalArgumentException {

    public NegativeCostException() {
        super();
    }

    public NegativeCostException(String message) {
        super(message);
    }

    public NegativeCostException(Throwable cause) {
        super(cause);
    }

    public NegativeCostException(String message, Throwable cause) {
        super(message, cause);
    }
}
