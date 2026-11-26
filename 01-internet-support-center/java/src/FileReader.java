import java.io.File;
import java.io.FileNotFoundException;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class FileReader {
    private final Scanner reader;

    public FileReader(String fileName) throws FileNotFoundException {
        File file = new File(fileName);
        this.reader = new Scanner(file);
    }

    public Queue<String[]> readCustomersData() {
        Queue<String[]> customers = new LinkedList<>();

        while (reader.hasNextLine()) {
            String customerData = reader.nextLine().trim();
            if (customerData.isEmpty()) continue;

            if (!customerData.endsWith("weak_signal"))
                customerData = customerData.concat(" strong_signal");

            customers.add(customerData.split(" "));
        }
        reader.close();

        return customers;
    }

    public int readSupportsCount() {
        return Integer.parseInt(reader.nextLine().trim());
    }
}
