public class Message {
    private final Color color;

    public Message() {
        this.color = new Color();
    }

    public void askVolunteersCount() {
        System.out.println(color.boldTextYellow() + "Please Enter count of Volunteers :" + color.reset());
    }

    public void waitingForInterview(String volunteerName) {
        System.out.println(color.boldTextRed() + volunteerName + color.boldTextCyan() + " Waiting for interview outside of company" + color.reset());
    }

    public void inHall(String volunteerName) {
        System.out.println(color.boldTextRed() + volunteerName + color.boldTextCyan() + " In hall" + color.reset());
    }

    public void enterRoom(String volunteerName) {
        System.out.println(color.boldTextRed() + volunteerName + color.boldTextCyan() + " Enter room" + color.reset());
    }

    public void exitRoom(String volunteerName) {
        System.out.println(color.boldTextRed() + volunteerName + color.boldTextCyan() + " Exit room" + color.reset());
    }

    public void personnelRest() {
        System.out.println(color.boldTextRed() + "Personnel" + color.boldTextCyan() + " is resting" + color.reset());
    }
}
