class SecondSmallest {
    public static void main(String[] args) {
        int[] arr = {10, 20, 40, 60, 50, 60};

        int smallest = arr[0];
        int secondSmallest = arr[1];

        // Ensure smallest and secondSmallest are initialized correctly
        if (secondSmallest < smallest) {
            int temp = smallest;
            smallest = secondSmallest;
            secondSmallest = temp;
        }

        for (int i = 2; i < arr.length; i++) {
            if (arr[i] < smallest) {
                secondSmallest = smallest;
                smallest = arr[i];
            } else if (arr[i] < secondSmallest && arr[i] != smallest) {
                secondSmallest = arr[i];
            }
        }

        System.out.println("Second Smallest: " + secondSmallest);
    }
}
