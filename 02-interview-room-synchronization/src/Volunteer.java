public class Volunteer extends Thread {
    private final Message message;
    private final String name;
    private Status status;

    public Volunteer(String name) {
        this.message = new Message();
        this.name = name;
    }

    public void start(Status status) {
        this.status = status;
        start();
    }

    @Override
    public void run() {
        try {
            outsideCompany();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private void outsideCompany() throws InterruptedException {
        message.waitingForInterview(name);
        status.enterHallRoom();
    }
}
