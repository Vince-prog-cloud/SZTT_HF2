package Core;

public class Caretaker extends User {
    public Caretaker(int id, String name) {
        super(id, name);
    }
    @Override
    public String toString() {
        return "#" + id + " | " + name;
    }
}