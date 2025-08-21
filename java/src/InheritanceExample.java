class Vehicle{
    void Start(){
        System.out.println("vehicle is start");
    }
}

class Car extends Vehicle{
    void drive(){
        System.out.println("drive the car");
    }
}
class SuperCar extends Car{
    void speed(){
        System.out.println("Super car is speed");
    }
}
public class InheritanceExample {
    public static void main(String[] args){
        SuperCar sc = new   SuperCar();
        sc.Start();
        sc.drive();
        sc.speed();
    }
}
