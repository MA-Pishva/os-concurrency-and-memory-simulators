public class RAM {
    private final int[][] RAM;
    private final int[][] table;
    private int pointer;
    private int lru;

    public RAM(int ramSize, int pageSize) {
        int frameNumbers = (ramSize % pageSize) == 0 ? (ramSize / pageSize) : (ramSize / pageSize) + 1;
        RAM = new int[frameNumbers][];
        this.table = new int[frameNumbers][2];
        pointer = 0;
        lru = 0;
    }

    public void setFrame(Page page, int instruction) {
        while (table[pointer][1] != lru)
            increasePointer();

        page.reversePresentBit(instruction);
        page.reverseReferencedBit(instruction);
        RAM[pointer] = page.getPage(instruction);
        table[pointer] = page.getPageInfo(instruction);
        increasePointer();
    }

    private void increasePointer() {
        if (pointer == RAM.length - 1) {
            pointer = 0;
            lru = reverse(lru);
        } else {
            pointer++;
        }
    }

    private int reverse(int bit) {
        return bit == 1 ? 0 : 1;
    }

    public int[] getFrame(int frame) {
        return RAM[frame];
    }

    public int getFramesCount() {
        return RAM.length;
    }
}
