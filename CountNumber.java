class Number {
public static void main(String[] args)
int num = 123;
int count = 0;
int quotient = num;
while(quotient>0){
quotient = num;
quotient = quotient / 10;
count = count +1;
}
Sytstem.out.println("count of number is" + count);
}