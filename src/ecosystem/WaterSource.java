package ecosystem;

public class WaterSource implements Element {
    private final String name;
    private double litersAvailable;

    public WaterSource(String name, double litersAvailable) {
        this.name = name;
        this.litersAvailable = litersAvailable;
    }

    public String getName() {
        return name;
    }

    public double getlitersAvailable() {
        return litersAvailable;
    }

    public void reduce(double liters) {
        litersAvailable = Math.max(0, litersAvailable - liters);
    }

    @Override
    public void accept(EcosystemVisitor visitor) {
        visitor.visit(this);
    }
}