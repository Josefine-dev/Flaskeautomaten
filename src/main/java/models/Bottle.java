package models;

public class Bottle {
    private String type;
    private int id;

    public Bottle(String type, int id) {
        this.type = type;
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return type + " " + id;
    }
}
