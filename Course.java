// Class 3: Course
class Course {
    private String courseName;
    private int durationMonths;

    public Course setCourseName(String courseName) {
        this.courseName = courseName;
        return this;
    }

    public Course setDurationMonths(int durationMonths) {
        this.durationMonths = durationMonths;
        return this;
    }

    public String getDetails() {
        return "Course: " + courseName + " (" + durationMonths + " months)";
    }
}