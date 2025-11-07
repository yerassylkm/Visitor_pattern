package ecosystem;

public class Animal implements Element {
    private final String species;
    private int energy;

    public Animal(String species, int energy) {
        this.species = species;
        this.energy = energy;
    }

    public String getSpecies() {
        return species;
    }

    public int getEnergy() {
        return energy;
    }

    public void eat(Plant plant) {
        System.out.println(species + "eats" + plant.getName());
        energy += 10;
    }

    public void drink(WaterSource water) {
        System.out.println(species + "drink from" + water.getName());
        energy +=5;
    }

    @Override
    public void accept(EcosystemVisitor visitor) {
        visitor.visit(this);
    }
}