package ecosystem;

public interface EcosystemVisitor {
    void visit(Plant plant);
    void visit(Animal animal);
    void visit(WaterSource waterSource);
}