class CompanyRunner {
public static void main(string[] args){
Company company = new Company("infpsys",12345,"bangalore",2000);
System.out.println("printing company deatils");
System.out.println(company.getName());
System.out.println(company.getCity());
Ceo ceo = new Ceo("shreyas",100000.0f,"bangalore");
company.setCeo(ceo;
Ceo ceo1 = company.getCeo();
System.out.println("printing company's ceo deatils");
System.out.println(ceo1.getName());
System.out.println(ceo1.getcity());
System.out.println(ceo1.getSalary());
}
}

