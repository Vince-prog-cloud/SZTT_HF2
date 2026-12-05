package Core;

public class Sector {
    private int id;
    private String name;
    private boolean active;

    public Sector(int id, String name, boolean active) {
        this.id = id;
        this.name = name;
        this.active = active;
    }

    // Getterek és setterekq
    public int getId() { 
        return id;
    }
    public String getName() { 
        return name;
    }
    public boolean isActive() { 
        return active;
    }
    public void setName(String name) { 
        this.name = name;
    }
    public void setActive(boolean active) { 
        this.active = active;
    }

    @Override
    public String toString() {
        return "Szektor #" + id + " | " + name + " | " + (active ? "aktív" : "inaktív");
    }
}