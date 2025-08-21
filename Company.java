class Company{
private String name;
private long id;

private string city;
private int numberOfEmployees;
private Ceo ceo;
  
  public Company(String name, long id,String city,int employees){
  this(name,id,city);
  System.out.println("initializing employees");
  this.numberOfEmployees = employees;
  }
  public void setCeo(Ceo ceo){
  this.ceo = ceo;
  }
  