class Hod{
    void authority() {
        System.out.println("Hod is the head of the department");

    }
}
class Teacher extends Hod{
    void Teaches(){
        System.out.println("teacher is teaching ");

    }
}
class Students extends Teacher{
    void Study(){
        System.out.println("students is studying ");
    }
}
public class Inheritance {
    public static void main(String[] args) {


        Students   sc = new Students();
        sc.authority();
        sc.Teaches();
        sc.Study();
    }
}