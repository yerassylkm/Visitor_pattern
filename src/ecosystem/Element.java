package ecosystem;

public interface Element {
    void accept(EcosystemVisitor visitor);
}