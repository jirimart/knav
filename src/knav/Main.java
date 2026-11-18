package knav;

import knav.exercise1.builder.BuilderDemo;
import knav.exercise1.prototype.PrototypeDemo;
import knav.exercise2.adapter.AdapterDemo;
import knav.exercise2.composite.CompositeDemo;

public final class Main {
    public static void main(String[] args) {
        // exercise 1
        show("Builder", BuilderDemo::run);
        show("Prototype", PrototypeDemo::run);

        // exercise 2
        show("Composite", CompositeDemo::run);
        show("Adapter", AdapterDemo::run);
    }

    private static void show(String pattern, Runnable demo) {
        System.out.println("=== " + pattern + " ===");
        demo.run();
        System.out.println();
    }
}
