package sk.tuke.fei.kps.transport.model;

import java.util.*;

public class Bus extends Vehicle {
    private double kilometres;
    private final double kilometresPerStep;

    public Bus(String name, double kilometres, double kilometresPerStep) {
        super(name);
        if (!Double.isFinite(kilometres) || kilometres < 0
                || !Double.isFinite(kilometresPerStep) || kilometresPerStep < 0) {
            throw new IllegalArgumentException("Kilometres values must be finite and >= 0.");
        }
        this.kilometres = kilometres;
        this.kilometresPerStep = kilometresPerStep;
    }

    public double getKilometres() {
        return kilometres;
    }

    public double getKilometresPerStep() {
        return kilometresPerStep;
    }

    @Override
    public void update() {
        super.update();
        this.kilometres += this.kilometresPerStep;
    }

    @Override
    public String getStatus() {
        return String.format(
                Locale.ROOT,
                "%s | completedTrips=%d | kilometres=%.1f",
                getName(),
                getCompletedTrips(),
                kilometres
        );
    }
}