public class Personnel extends Thread {
    private final Message message;
    private Status status;

    public Personnel() {
        this.message = new Message();
    }

    public void start(Status status) {
        this.status = status;
        start();
    }

    @Override
    public void run() {
        try {
            interviewingVolunteers();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private void interviewingVolunteers() throws InterruptedException {
        while (status.isAnyVolunteerExist()) {
            if (status.enteringHall)
                status.isPermission();
            if (!status.isAnyVolunteerInHallOrInterviewRoom()) {
                message.personnelRest();
                sleep(100);
            } else if (status.isAnyVolunteerExistInHallRoom()) {
                status.enterInterviewRoom();
                status.exitInterviewRoom();
                status.exitHallRoom();
            }
        }
    }
}
