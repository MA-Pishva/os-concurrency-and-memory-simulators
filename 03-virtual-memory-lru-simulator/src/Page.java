public class Page {
    private final int pageSize;
    private final int pageNumbers;
    private final int processSize;
    private final int[][] pages;
    private final int[][] table;

    public Page(int pageSize, int processSize) {
        this.pageSize = pageSize;
        this.processSize = processSize;
        this.pageNumbers = (processSize % pageSize) == 0 ? (processSize / pageSize) : (processSize / pageSize) + 1;
        this.pages = new int[pageNumbers][pageSize];
        this.table = new int[pageNumbers][2];
    }

    public int getPresentBit(int instruction) {
        int pageNumber = getPageNumber(instruction);
        return table[pageNumber][0];
    }

    public int getReferencedBit(int instruction) {
        int pageNumber = getPageNumber(instruction);
        return table[pageNumber][1];
    }

    public int[] getPageInfo(int instruction) {
        int pageNumber = getPageNumber(instruction);
        return table[pageNumber];
    }

    public void reversePresentBit(int instruction) {
        int pageNumber = getPageNumber(instruction);
        table[pageNumber][0] = reverse(table[pageNumber][0]);
    }

    public void reverseReferencedBit(int instruction) {
        int pageNumber = getPageNumber(instruction);
        table[pageNumber][1] = reverse(table[pageNumber][1]);
    }

    private int reverse(int bit) {
        return bit == 1 ? 0 : 1;
    }

    public void buildPages() {
        int instruction = 0;

        for (int i = 0; i < pageNumbers; i++) {
            int[] page = buildNewPage();
            fillCurrentPage(instruction, page);
            instruction += pageSize;
            setPage(i, page);
        }
    }

    private void fillCurrentPage(int instruction, int[] page) {
        for (int j = 0; j < pageSize; j++) {
            if (isOutOfProcessSize(instruction))
                break;
            else
                setInstruction(instruction++, page, j);
        }
    }

    private void setPage(int pageNumber, int[] page) {
        pages[pageNumber] = page;
    }

    private void setInstruction(int instruction, int[] page, int index) {
        page[index] = instruction;
    }

    public int getPageSize() {
        return pageSize;
    }

    private boolean isOutOfProcessSize(int instruction) {
        return instruction == processSize;
    }

    private int[] buildNewPage() {
        return new int[pageSize];
    }

    public int[] getPage(int instruction) {
        int pageNumber = getPageNumber(instruction);
        return getPageN(pageNumber);
    }

    private int getPageNumber(int instruction) {
        return instruction / pageSize;
    }

    private int[] getPageN(int pageNumber) {
        return pages[pageNumber];
    }
}
