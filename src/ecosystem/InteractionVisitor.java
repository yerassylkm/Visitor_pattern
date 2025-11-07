package ecosystem;

public class InteractionVisitor implements EcosystemVisitor {

    @Override
    public void visit(Plant plant) {
        plant.grow(1.5);
        System.out.println(plant.getName() + "grew to" + plant.getHeight() + "cm");
    }

    @Override
    public void visit(Animal animal) {
        System.out.println(animal.getSpecies() + "looks for food...");
    }

    @Override
    public void visit(WaterSource waterSource) {
        waterSource.reduce(2);
        System.out.println(waterSource.getName() + "now has" + waterSource.getlitersAvailable() + "L left");
    }
}