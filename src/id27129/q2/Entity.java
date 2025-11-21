package id27129.q2;

public class Entity {
    private int id;
    public Entity(int id) {
        if (id <= 0) throw new IllegalArgumentException("id>0");
        this.id = id;
    }
    public int getId() { return id; }
}

