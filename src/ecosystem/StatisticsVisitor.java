package ecosystem;

import java.util.concurrent.atomic.AtomicInteger;

public class StatisticsVisitor implements EcosystemVisitor {
    private int plantCount = 0;
    private int animalCount = 0;
    private double totalWater = 0;

    @Override
    public void visit(Plant plant) {
        plantCount++;
    }

    @Override
    public void visit(Animal animal) {
        animalCount++;
    }

    @Override
    public void visit(WaterSource waterSource) {
        totalWater += waterSource.getLitersAvailable();
    }

    public void printReport() {
        System.out.println("=== Ecosystem Statistics ===");
        System.out.println("Plants: " + plantCount);
        System.out.println("Animals: " + animalCount);
        System.out.println("Total water: " + totalWater + " L");
        System.out.println("============================");
    }
}