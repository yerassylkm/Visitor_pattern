package ecosystem;

public class Plant implements Element {
    private final String name;
    private double height;

    public Plant(String name, double height) {
        this.name = name;
        this.height = height;
    }

    public String getName() {
        return name;
    }

    public double getHeight() {
        return height;
    }

    public void grow(double cm) {
        height += cm;
    }

    @Override
    public void accept(EcosystemVisitor visitor) {
        visitor.visit(this);
    }
}