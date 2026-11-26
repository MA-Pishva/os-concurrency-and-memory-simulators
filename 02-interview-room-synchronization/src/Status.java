import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Semaphore;

public class Status {
    private final Semaphore hallCapacity = new Semaphore(3);
    private final Semaphore roomCapacity = new Semaphore(1);
    private final Semaphore permission = new Semaphore(1);
    private final Queue<String> hallRoom;
    private final Queue<String> interviewRoom;
    private final Queue<String> outside;
    private final Message message;
    public boolean enteringHall;

    public Status(Queue<String> outside) {
        this.interviewRoom = new LinkedList<>();
        this.hallRoom = new LinkedList<>();
        this.outside = outside;
        this.message = new Message();
        enteringHall = false;
    }

    public void isPermission() throws InterruptedException {
        permission.acquire();
    }

    public void freePermission() {
        permission.release();
    }

    public boolean isAnyVolunteerExistInHallRoom() {
        return interviewRoom.size() == 0 && hallRoom.size() > 0;
    }

    public boolean isAnyVolunteerExist() {
        return interviewRoom.size() != 0 || hallRoom.size() != 0 || outside.size() != 0;
    }

    public boolean isAnyVolunteerInHallOrInterviewRoom() {
        return interviewRoom.size() != 0 || hallRoom.size() != 0;
    }

    public void enterHallRoom() throws InterruptedException {
        hallCapacity.acquire();
        enteringHall = true;
        String name = outside.poll();
        hallRoom.add(name);
        message.inHall(name);
        enteringHall = false;
        permission.reducePermits(1);
    }

    public void enterInterviewRoom() throws InterruptedException {
        roomCapacity.acquire();
        interviewRoom.add(hallRoom.poll());
        message.enterRoom(interviewRoom.peek());
    }

    public void exitInterviewRoom() {
        message.exitRoom(interviewRoom.poll());
        roomCapacity.release();
    }

    public void exitHallRoom() {
        hallCapacity.release();
    }
}
