import java.util.Scanner;

public class Reader {
    private final Scanner reader;

    public Reader() {
        this.reader = new Scanner(System.in);
    }

    public int readSize() {
        return Integer.parseInt(reader.nextLine().trim());
    }

    public int[] readInstructions() {
        StringBuilder s = new StringBuilder();
        while (reader.hasNextLine()) {
            String temp = reader.nextLine().trim();
            if (temp.isEmpty())
                break;
            s.append(temp).append(" ");
        }
        return convertToInteger(s.toString().trim().split(" "));
    }

    private int[] convertToInteger(String[] stringArray) {
        int[] numbers = new int[stringArray.length];
        for (int i = 0; i < stringArray.length; i++)
            numbers[i] = Integer.parseInt(stringArray[i]);
        return numbers;
    }
}
