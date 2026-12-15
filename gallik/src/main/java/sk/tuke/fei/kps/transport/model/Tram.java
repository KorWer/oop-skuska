package sk.tuke.fei.kps.transport.model;

import java.util.*;

public class Tram extends Vehicle {
    private int passengerCount;
    private final int passengerChangePerStep;

    public Tram(String name, int passengerCount, int passengerChangePerStep) {
        super(name);
        if (passengerCount < 0) {
            throw new IllegalArgumentException("Passenger count must be >= 0.");
        }
        this.passengerCount = passengerCount;
        this.passengerChangePerStep = passengerChangePerStep;
    }

    public int getPassengerCount() {
        return passengerCount;
    }

    public int getPassengerChangePerStep() {
        return passengerChangePerStep;
    }

    @Override
    public void update() {
        super.update();
        this.passengerCount = Math.max(0, this.passengerCount + this.passengerChangePerStep);
    }

    @Override
    public String getStatus() {
        return String.format(
                Locale.ROOT,
                "%s | completedTrips=%d | passengerCount=%d",
                getName(),
                getCompletedTrips(),
                passengerCount
        );
    }
}