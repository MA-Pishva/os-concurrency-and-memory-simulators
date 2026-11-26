import java.io.FileNotFoundException;
import java.util.Queue;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        FileReader fileReader = new FileReader("customers.txt");
        int supportsCount = fileReader.readSupportsCount();
        Queue<String[]> customers = fileReader.readCustomersData();

        InternetSupportCenter internetSupportCenter = new InternetSupportCenter(supportsCount, customers);
        internetSupportCenter.starts();
    }
}
