public class Main {
    public static void main(String[] args) {
        Reader reader = new Reader();
        int processSize = reader.readSize();
        int ramSize = reader.readSize();
        int pageSize = reader.readSize();
        int[] instructions = reader.readInstructions();

        CPU cpu = new CPU(ramSize, pageSize, processSize);
        cpu.runProcess(instructions);
    }
}
