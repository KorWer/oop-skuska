package sk.tuke.fei.kps.transport.simulation;

import sk.tuke.fei.kps.transport.model.TransportNetwork;

public class TransportSimulation {
    private final TransportNetwork manager;
    private SimulationState state;
    private int currentTick;

    public TransportSimulation(TransportNetwork manager) {
        if (manager == null) {
            throw new IllegalArgumentException("Manager must not be null.");
        }
        this.manager = manager;
        this.state = SimulationState.STOPPED;
        this.currentTick = 0;
    }

    public TransportNetwork getManager() {
        return manager;
    }

    public SimulationState getState() {
        return state;
    }

    public int getCurrentTick() {
        return currentTick;
    }

    public void start() {
        this.state = SimulationState.RUNNING;
    }

    public void pause() {
        this.state = SimulationState.PAUSED;
    }

    public void stop() {
        this.state = SimulationState.STOPPED;
    }

    public boolean runOneStep() {
        if (this.state != SimulationState.RUNNING) {
            return false;
        }
        this.manager.updateAll();
        this.currentTick++;
        return true;
    }
}