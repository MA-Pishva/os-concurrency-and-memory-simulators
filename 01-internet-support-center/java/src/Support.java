import java.util.Queue;
import java.util.Random;
import java.util.concurrent.Semaphore;

public class Support extends Thread {
    private long time;
    private final Queue<String[]> customers;
    private final int supportID;
    private final Semaphore sem;
    private final Message message;

    public Support(Queue<String[]> customers, int supportID, Semaphore sem) {
        this.customers = customers;
        this.supportID = supportID;
        this.sem = sem;
        this.message = new Message();
        this.time = 0;
    }

    @Override
    public void run() {
        try {
            this.call();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private void call() throws InterruptedException {
        while (true) {
            semaphoreWait();
            if (!customers.isEmpty()) {
                String[] customerData = customers.poll();
                semaphoreSignal();

                String customerName = getCustomerName(customerData);
                String counselType = getCounselType(customerData);
                String signalCall = getSignalCall(customerData);
                boolean feedback = haveAnyFeedback();
                long counselTime = counselTime(counselType, signalCall);
                long startCall = System.currentTimeMillis();
                long rest = calculateSupportRestTime(counselTime);

                message.startCall(supportID, customerName);
                counselingCustomer(counselTime, customerName, counselType, startCall);
                moveCustomerToSurvey(customerName, feedback, startCall);
                restSupport(rest);
            } else {
                semaphoreSignal();
                break;
            }
        }
    }

    private void moveCustomerToSurvey(String customerName, boolean feedback, long startCall) {
        Customer customer = new Customer(customerName, feedback, startCall);
        customer.start();
    }

    private long calculateSupportRestTime(long counselTime) {
        time += counselTime;
        if (this.time >= 1000) {
            this.time = 0;
            return 600;
        }
        return 100;
    }

    private String getSignalCall(String[] customerData) {
        return customerData[2];
    }

    private String getCounselType(String[] customerData) {
        return customerData[1];
    }

    private String getCustomerName(String[] customerData) {
        return customerData[0];
    }

    private boolean haveAnyFeedback() {
        Random random = new Random();
        return random.nextBoolean();
    }

    private void counselingCustomer(long counselTime, String customerName, String counselType, long startTime) throws InterruptedException {
        message.startCounsel(supportID, counselType);
        sleep(counselTime);
        long finishTime = System.currentTimeMillis();
        message.endCounsel(supportID, customerName, finishTime - startTime);
    }

    private long counselTime(String counselType, String signalCall) {
        long duration = 0;
        if (counselType.equals("sale"))
            duration = 300;
        else if (counselType.equals("technical"))
            duration = 500;
        else if (counselType.equals("config"))
            duration = 200;

        if (!signalCall.equals("strong_signal"))
            duration += 100;

        return duration;
    }

    private void restSupport(long rest) throws InterruptedException {
        message.startRest(supportID, rest);
        sleep(rest);
        message.endRest(supportID);
    }

    private void semaphoreWait() throws InterruptedException {
        sem.acquire();
    }

    private void semaphoreSignal() {
        sem.release();
    }
}
