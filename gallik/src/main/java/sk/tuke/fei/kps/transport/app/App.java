package sk.tuke.fei.kps.transport.app;

import sk.tuke.fei.kps.transport.model.Bus;
import sk.tuke.fei.kps.transport.model.Tram;
import sk.tuke.fei.kps.transport.model.TransportNetwork;
import sk.tuke.fei.kps.transport.simulation.TransportSimulation;

public class App {
    public static TransportSimulation createDemo() {
        TransportNetwork manager = new TransportNetwork();
        manager.addElement(new Bus("Linka 10", 1000.0, 15.0));
        manager.addElement(new Tram("Linka R4", 40, 8));
        return new TransportSimulation(manager);
    }

    public static void main(String[] args) {
        TransportSimulation simulation = createDemo();
        simulation.start();

        for (int i = 0; i < 3; i++) {
            simulation.runOneStep();
        }

        simulation.pause();

        System.out.println("currentTick=" + simulation.getCurrentTick());
        simulation.getManager().printStatus();
    }
}