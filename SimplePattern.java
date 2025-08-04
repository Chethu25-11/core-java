public class SimplePattern {
    public static void main(String[] args) {
        // Outer loop for 3 rows
        for (int i = 1; i <= 3; i++) {
            // Inner loop for numbers 1 to 4
            for (int j = 1; j <= 4; j++) {
                System.out.print(j + " ");
            }
            // Move to next line after each row
            System.out.println();
        }
    }
}
// 2 
public class ReversePattern {
    public static void main(String[] args) {
    
        for (int i = 1; i <= 2; i++) {
       
            for (int j = 4; j >= 1; j--) {
                System.out.print(j + " ");
            }
            
            System.out.println();
        }
    }
}
//3 
public class EvenPattern {
    public static void main(String[] args) {
    
        for (int i = 1; i <= 2; i++) {
            
            for (int j = 1; j <= 4; j++) {
                System.out.print(j * 2 + " ");
            }
           
            System.out.println();
        }
    }
}
//4 
public class OddPattern {
    public static void main(String[] args) {
        // Outer loop for 2 rows
        for (int i = 1; i <= 2; i++) {
            
            for (int j = 1; j <= 7; j += 2) {
                System.out.print(j + " ");
            }
         
            System.out.println();
        }
    }
}
