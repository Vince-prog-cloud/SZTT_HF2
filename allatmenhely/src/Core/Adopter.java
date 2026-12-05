package Core;

public class Adopter extends User {
    private String email;
    private String phone;

    public Adopter(int id, String name, String email, String phone) {
        super(id, name);
        this.email = email;
        this.phone = phone;
    }

    public int getId() { return super.getId(); }
    public String getName() { return super.getName(); }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }

    @Override
    public String toString() {
        return "#" + id + " | " + name + " | " + email + " | " + phone;
    }
}