class CarEngineRunner  {
public static void main(String[] args)
{
Car car =new car("swift",4, "black", "", "petrol");
Engine engine = new Engine(1999, "twin turbo", "toyoto");
Car.setEngine(engine);
System.out.println("car deatils===========");
System.out.println(car.getName());
System.out.println(car.getcolor());

System.out.println(car.getwheels());
 
 Engine engine = Car.getEngine();
 System.out.println("car engine Deatils=============");
 System.out.println(engine.getName());
 System.out.println(engine.getEngineType());
 System.out.println(engine.getEngineCC());
 
 }
 }
 