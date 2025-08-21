class Engine {
private int engineCC;
private String engineType;
private String name;
public Engine(String name, String engineType, String engineCC){
this.engineCC = engineCC;
this.engineType = engineType;
this.name = name;
public String getname(){
return name;
}
public String getengineCC(){
return engineCC;
}
public String getengineType(){
return engineType;
}
