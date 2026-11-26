public class Message {
    private final Color color;
    private final String startCall;
    private final String endCall;
    private final String startCounsel;
    private final String endCounsel;
    private final String startSurvey;
    private final String endSurvey;
    private final String startRest;
    private final String endRest;
    private final String startFeedback;
    private final String endFeedback;

    public Message() {
        this.color = new Color();
        this.startCall = color.boldTextCyan() + "Support %d" + color.boldTextGreen() + " answered the " + color.boldTextRed() + "%s's call";
        this.endCall = color.boldTextCyan() + "%s's" + color.boldTextGreen() + " Call Finished in " + color.boldTextRed() + "%d Millisecond(s)";
        this.startCounsel = color.boldTextCyan() + "Support %d" + color.boldTextGreen() + " start counseling about " + color.boldTextRed() + "%s";
        this.endCounsel = color.boldTextCyan() + "Support %d" + color.boldTextGreen() + " finished " + color.boldTextCyan() + "%s's" + color.boldTextGreen() + " counseling in " + color.boldTextRed() + "%d Millisecond(s)";
        this.startSurvey = color.boldTextCyan() + "%s" + color.boldTextGreen() + " start to fill out the survey..";
        this.endSurvey = color.boldTextCyan() + "%s" + color.boldTextGreen() + " filled out the survey in " + color.boldTextRed() + "%d Millisecond(s)";
        this.startRest = color.boldTextCyan() + "Support %d" + color.boldTextGreen() + " will Rest for " + color.boldTextRed() + "%d Millisecond(s)";
        this.endRest = color.boldTextCyan() + "Support %d" + color.boldTextGreen() + " Rest is Finished..";
        this.startFeedback = color.boldTextCyan() + "%s" + color.boldTextGreen() + " start to send feedback..";
        this.endFeedback = color.boldTextCyan() + "%s" + color.boldTextGreen() + " finished send feedback in " + color.boldTextRed() + "%d Millisecond(s)";
    }

    public void startCall(int supportID, String customerName) {
        System.out.printf(startCall + "\n", supportID, customerName);
    }

    public void startCounsel(int supportID, String counselType) {
        System.out.printf(startCounsel + "\n", supportID, counselType);
    }

    public void startSurvey(String customerName) {
        System.out.printf(startSurvey + "\n", customerName);
    }

    public void startRest(int supportID, long milliseconds) {
        System.out.printf(startRest + "\n", supportID, milliseconds);
    }

    public void startFeedback(String customerName) {
        System.out.printf(startFeedback + "\n", customerName);
    }

    public void endCall(String customerName, long milliseconds) {
        System.out.printf(endCall + "\n", customerName, milliseconds);
    }

    public void endCounsel(int supportID, String customerName, long milliseconds) {
        System.out.printf(endCounsel + "\n", supportID, customerName, milliseconds);
    }

    public void endSurvey(String customerName, long milliseconds) {
        System.out.printf(endSurvey + "\n", customerName, milliseconds);
    }

    public void endRest(int supportID) {
        System.out.printf(endRest + "\n", supportID);
    }

    public void endFeedback(String customerName, long milliseconds) {
        System.out.printf(endFeedback + "\n", customerName, milliseconds);
    }
}
