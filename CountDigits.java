class CountDigits {
    public static void main(String[] args){
        
        int number = 5678; 
        int count = 0;
        
        if (number == 0) {
            count = 1;
        } else {
            if (number < 0) {
                number = -number; 
            }

            for (; number != 0; number /= 10) {
                count++;
            }
        }
        
        System.out.println("Total digits: " + count); 
    }
}
