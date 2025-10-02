package master;

public abstract class Shape {
    protected String name;
    public Shape(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double area();

    @Override
    public String toString() {
        return "Shape: " + name + ", Area: " + area();
    }
}
