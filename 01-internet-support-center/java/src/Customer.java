public class Customer extends Thread {
    private final String customerName;
    private final boolean feedback;
    private final long startCall;
    private final Message message;

    public Customer(String customerName, boolean feedback, long startCall) {
        this.customerName = customerName;
        this.feedback = feedback;
        this.startCall = startCall;
        this.message = new Message();
    }

    @Override
    public void run() {
        try {
            this.fillSurvey();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        if (this.feedback) {
            try {
                this.sendFeedback();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        long finishCall = System.currentTimeMillis();
        message.endCall(customerName, finishCall - startCall);
    }

    private void sendFeedback() throws InterruptedException {
        long startTime = System.currentTimeMillis();
        message.startFeedback(customerName);
        sleep(200);
        long finishTime = System.currentTimeMillis();
        message.endFeedback(customerName, finishTime - startTime);
    }

    private void fillSurvey() throws InterruptedException {
        long startTime = System.currentTimeMillis();
        message.startSurvey(customerName);
        sleep(100);
        long finishTime = System.currentTimeMillis();
        message.endSurvey(customerName, finishTime - startTime);
    }
}
