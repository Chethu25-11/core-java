// Class 4: Grade
class Grade {
    private String subject;
    private char gradeLetter;

    public Grade setSubject(String subject) {
        this.subject = subject;
        return this;
    }

    public Grade setGradeLetter(char gradeLetter) {
        this.gradeLetter = gradeLetter;
        return this;
    }

    public String getDetails() {
        return "Grade in " + subject + ": " + gradeLetter;
    }
}