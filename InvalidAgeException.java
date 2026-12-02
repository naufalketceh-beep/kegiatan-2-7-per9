
public class InvalidAgeException extends RuntimeException {

    public InvalidAgeException(String pesan) {
        super(pesan);
    }

    public InvalidAgeException(String pesan, Throwable cause) {
        super(pesan, cause);
    }
}
