// Class 1: Student
class Student {
    private String name;
    private int rollNo;
    private Address address;
    private Course course;
    private Grade grade;
    private Contact contact;

    public Student setName(String name) {
        this.name = name;
        return this;
    }

    public Student setRollNo(int rollNo) {
        this.rollNo = rollNo;
        return this;
    }

    public Student setAddress(Address address) {
        this.address = address;
        return this;
    }

    public Student setCourse(Course course) {
        this.course = course;
        return this;
    }

    public Student setGrade(Grade grade) {
        this.grade = grade;
        return this;
    }

    public Student setContact(Contact contact) {
        this.contact = contact;
        return this;
    }

    public String getDetails() {
        return "Student: " + name + " (Roll No: " + rollNo + ")\n" +
               address.getDetails() + "\n" +
               course.getDetails() + "\n" +
               grade.getDetails() + "\n" +
               contact.getDetails();
    }
}

