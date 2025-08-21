// Class 5: Contact
class Contact {
    private String email;
    private String phone;

    public Contact setEmail(String email) {
        this.email = email;
        return this;
    }

    public Contact setPhone(String phone) {
        this.phone = phone;
        return this;
    }

    public String getDetails() {
        return "Contact: " + email + ", " + phone;
    }
}
