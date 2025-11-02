package nl.saxion.cds.collection;

public class City {
    private final int x, y;
    private final String name;

    public City(String name, int x, int y) {
        this.name = name;
        this.x = x;
        this.y = y;
    }

    public int getX() { return x; }

    public int getY() { return y; }

    public String getName() {
        return name;
    }

    @Override
    public String toString() { return name; }
}

