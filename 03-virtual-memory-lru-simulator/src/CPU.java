public class CPU {
    private final RAM ram;
    private final Page page;
    private int pageFaultCount;

    public CPU(int ramSize, int pageSize, int processSize) {
        ram = new RAM(ramSize, pageSize);
        page = new Page(pageSize, processSize);
        page.buildPages();
        pageFaultCount = 0;
    }

    public void runProcess(int[] instructions) {
        for (int instruction : instructions)
            instructionCycle(instruction);

        printPageFaultCount();
        printFramesOnRAM();
    }

    private void printPageFaultCount() {
        System.out.println(pageFaultCount);
    }

    private void instructionCycle(int instruction) {
        int presentBit = page.getPresentBit(instruction);
        if (presentBit == 0)
            pageFault(instruction);
        page.reverseReferencedBit(instruction);
    }

    private void pageFault(int instruction) {
        ram.setFrame(this.page, instruction);
        increasePageFaultCount();
    }

    private void increasePageFaultCount() {
        pageFaultCount++;
    }

    private void printFramesOnRAM() {
        int framesCount = ram.getFramesCount();
        int[] framesNumber = getFramesNumbers(framesCount);
        countingSort(framesNumber);
        printFrames(framesNumber);
    }

    private void countingSort(int[] numbers) {
        if (numbers.length == 0) return;
        int max = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max)
                max = numbers[i];
        }

        int[] sortedNumbers = new int[max + 1];
        for (int number : numbers)
            sortedNumbers[number]++;

        int insertPosition = 0;
        for (int i = 0; i <= max; i++) {
            for (int j = 0; j < sortedNumbers[i]; j++) {
                numbers[insertPosition] = i;
                insertPosition++;
            }
        }
    }

    private void printFrames(int[] framesNumber) {
        for (int frame : framesNumber)
            System.out.printf("%d ", frame);
        System.out.println();
    }

    private int[] getFramesNumbers(int framesCount) {
        int[] framesNumber = new int[framesCount];
        for (int i = 0; i < framesCount; i++) {
            int[] frame = ram.getFrame(i);
            framesNumber[i] = frame != null ? frame[0] / page.getPageSize() : 0;
        }
        return framesNumber;
    }
}
