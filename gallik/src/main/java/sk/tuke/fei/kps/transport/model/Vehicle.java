package sk.tuke.fei.kps.transport.model;

public abstract class Vehicle implements Updatable {
    private final String name;
    private int completedTrips;

    public Vehicle(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name must not be null or blank.");
        }
        this.name = name.trim();
        this.completedTrips = 0;
    }

    public String getName() {
        return name;
    }

    public int getCompletedTrips() {
        return completedTrips;
    }

    @Override
    public void update() {
        this.completedTrips++;
    }

    public abstract String getStatus();
}