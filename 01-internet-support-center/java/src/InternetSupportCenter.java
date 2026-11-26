import java.util.Queue;
import java.util.concurrent.Semaphore;

public class InternetSupportCenter {
    private final Support[] supports;
    private final Queue<String[]> customers;
    private final Semaphore semaphore;

    public InternetSupportCenter(int supportsCount, Queue<String[]> customers) {
        this.supports = new Support[supportsCount];
        this.customers = customers;
        this.semaphore = new Semaphore(1);
    }

    public void starts() {
        readySupports();
        startSupports();
    }

    private void startSupports() {
        for (Support support : supports)
            support.start();
    }

    private void readySupports() {
        for (int i = 0; i < supports.length; i++)
            supports[i] = new Support(customers, i + 1, semaphore);
    }
}
