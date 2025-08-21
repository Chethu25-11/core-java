class PrimeNumber {
    public static void main(String[] args) {
        int num = 29;   // number to check
        boolean isPrime = true;   // assume number is prime

        if (num <= 1) {
            isPrime = false;   // 0 and 1 are not prime
        } else {
            for (int i = 2; i < num; i++) {   // check from 2 to num-1
                if (num % i == 0) {   // if divisible
                    isPrime = false;
                    break;
                }
            }
        }

        if (isPrime) {
            System.out.println(num + " is a Prime number.");
        } else {
            System.out.println(num + " is NOT a Prime number.");
        }
    }
}
