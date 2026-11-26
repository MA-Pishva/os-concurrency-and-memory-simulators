public class Color {
    private final String boldTextRed;
    private final String boldTextGreen;
    private final String boldTextCyan;

    public Color() {
        this.boldTextRed = "\033[1;31m";
        this.boldTextGreen = "\033[1;32m";
        this.boldTextCyan = "\033[1;36m";
    }

    public String boldTextCyan() {
        return boldTextCyan;
    }

    public String boldTextRed() {
        return boldTextRed;
    }

    public String boldTextGreen() {
        return boldTextGreen;
    }
}
