class Company1 {
	
	private String name;
	private long id;
	private String city;
	private int numberOfEmployees;
	//private String ceoName;
	//private String ceoCity;
	//private float ceoSalary;
	public Ceo ceo;
	public Company() {
	}
	//Constructor overloading(means increasing parameters from one constructor to another i.e, first have 2 pharameter next constructer have more than 2 parameters.)
	//Constructor chaining(means one constructor calling another constructor.)
	public Company(String name, long id) {
		System.out.println("Initializing name, id");
		this.name = name;
		this.id = id;
	}
	
	public Company(String name, long id, String city) {
		//this.name = name;
		//this.id = id;
		this(name, id);
		System.out.println("Initializing city");
		this.city = city;
	}
	
	public Company(String name, long id, String city, int employees) {
		this(name, id, city);
		System.out.println("Initializing employees");
		this.numberOfEmployees = employees;
	}
	public void setCeo(Ceo ceo) {
		this.ceo = ceo;
	}
	public Ceo getCeo() {
		return ceo;
	}
	
	public String getName() {
		return name;
	}
	public long getId() {
		return id;
	}
	public String getCity() {
		return city;
	}
	public int getNumberOfEmployees() {
		return numberOfEmployees;
	}
}