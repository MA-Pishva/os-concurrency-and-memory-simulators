public class Color {
    private final String reset;
    private final String boldTextRed;
    private final String boldTextCyan;
    private final String boldTextYellow;

    public Color() {
        this.reset = "\033[0m";
        this.boldTextRed = "\033[1;31m";
        this.boldTextCyan = "\033[1;36m";
        this.boldTextYellow = "\033[1;33m";
    }

    public String boldTextCyan() {
        return boldTextCyan;
    }

    public String boldTextRed() {
        return boldTextRed;
    }

    public String boldTextYellow() {
        return boldTextYellow;
    }

    public String reset() {
        return reset;
    }
}
