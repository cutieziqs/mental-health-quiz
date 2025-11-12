/**
 * Custom exception for page navigation errors
 * Thrown when navigation attempts exceed the bounds of available pages
 * Creator： Yap Sin Er
 * Tester： Chemmyline
*/
public class PageOutOfBoundsException extends Exception {
    private String message;

    public PageOutOfBoundsException(String message) {
        super(message);
        this.message = message;
    }

    @Override
    public String getMessage() {
        return message;
    }
}
