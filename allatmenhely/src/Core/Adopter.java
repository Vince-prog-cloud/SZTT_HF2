package Core;

public class Adopter extends User {
    private String email;
    private String phone;

    public Adopter(int id, String name, String email, String phone) {
        super(id, name);
        this.email = email;
        this.phone = phone;
    }

    // Csak getterek (futás közben nem módosítható): getEmail(), getPhone()
}