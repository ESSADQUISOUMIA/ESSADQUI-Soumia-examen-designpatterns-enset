# Examen Design Patterns - Expeditions de colis

Patterns : Strategy, Adapter, Decorator, State, Observer + AOP (AspectJ).

## Lancer
    mvn clean test          # compile, tisse les aspects, execute les tests
    mvn clean process-classes && java -cp target/classes:$(mvn -q dependency:build-classpath -Dmdep.outputFile=/dev/stdout) com.essadquiSoumia.Main

Dans IntelliJ : executer `Main` apres `mvn process-classes` (le tissage se fait sur target/classes).
Diagramme : docs/diagramme-classes.puml (a coller sur plantuml.com).

-