import java.util.Scanner;

public class Reader {
    private final Scanner reader;
    private final Message message;

    public Reader() {
        reader = new Scanner(System.in);
        message = new Message();
    }

    public int readVolunteers() {
        message.askVolunteersCount();
        return reader.nextInt();
    }
}
