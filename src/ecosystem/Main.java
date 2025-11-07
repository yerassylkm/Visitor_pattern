package ecosystem;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Element> ecosystem = List.of(
                new Plant("Oak Tree", 120),
                new Plant("Bush", 40),
                new Animal("Deer", 50),
                new Animal("Rabbit", 30),
                new WaterSource("Lake", 500)
        );

        StatisticsVisitor stats = new StatisticsVisitor();
        ecosystem.forEach(e -> e.accept(stats));
        stats.printReport();

        System.out.println("\n-- Simulating Interactions --");
        InteractionVisitor interaction = new InteractionVisitor();
        ecosystem.forEach(e -> e.accept(interaction));
    }
}
