package sk.tuke.fei.kps.transport.model;

import java.util.*;

public class TransportNetwork {
    private final List<Vehicle> elements;
    private final Set<String> normalizedNames;

    public TransportNetwork() {
        this.elements = new ArrayList<>();
        this.normalizedNames = new HashSet<>();
    }

    public boolean addElement(Vehicle element) {
        if (element == null) {
            throw new IllegalArgumentException("Element must not be null.");
        }
        String normalized = element.getName().trim().toLowerCase(Locale.ROOT);
        if (!normalizedNames.add(normalized)) {
            return false;
        }
        elements.add(element);
        return true;
    }

    public List<Vehicle> getElements() {
        return List.copyOf(elements);
    }

    public void updateAll() {
        for (Vehicle element : elements) {
            element.update();
        }
    }

    public void printStatus() {
        for (Vehicle element : elements) {
            System.out.println(element.getStatus());
        }
    }
}