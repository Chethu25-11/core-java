
class SecondLargest {
public static void main(String[] args){
int[] arr = {10,20,40,60,50,60};

int largest = arr [0]; 
int secondlargest = arr[1];
for(int i=0;i<arr.length;i++)
{
if(arr[i] > largest)
{
secondlargest = largest;
largest = arr[i];
}
else if (arr[i] > secondlargest &&a[i] != largest){
secondlargest = arr[i];
}
}
System.out.println("Second Largest" + secondlargest);
}
}

