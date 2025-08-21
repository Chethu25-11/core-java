class TablesArray {
    public static void main(String[] args) {
        int[] threeTable = new int[10];

        for (int i = 0; i < threeTable.length; i++) {
            threeTable[i] = 3 * (i + 1);
        }

        System.out.println("Multiplication table of 3:");
        for (int i = 0; i < threeTable.length; i++) {
            System.out.println("3 x " + (i + 1) + " = " + threeTable[i]);
        }
    }
}
