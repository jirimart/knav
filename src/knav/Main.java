package knav;

import knav.exercise1.builder.BuilderDemo;
import knav.exercise1.prototype.PrototypeDemo;
import knav.exercise2.adapter.AdapterDemo;
import knav.exercise2.composite.CompositeDemo;
import knav.exercise3.chainofresponsibility.ChainOfResponsibilityDemo;
import knav.exercise3.command.CommandDemo;
import knav.exercise4.observer.ObserverDemo;
import knav.exercise4.templatemethod.TemplateMethodDemo;

public final class Main {
    public static void main(String[] args) {
        // exercise 1
        show("Builder", BuilderDemo::run);
        show("Prototype", PrototypeDemo::run);

        // exercise 2
        show("Composite", CompositeDemo::run);
        show("Adapter", AdapterDemo::run);

        // exercise 3
        show("Chain of Responsibility", ChainOfResponsibilityDemo::run);
        show("Command", CommandDemo::run);

        // exercise 4
        show("Observer", ObserverDemo::run);
        show("Template Method", TemplateMethodDemo::run);
    }

    private static void show(String pattern, Runnable demo) {
        System.out.println("=== " + pattern + " ===");
        demo.run();
        System.out.println();
    }
}
