package core;

public class SimulationEngine implements Runnable {

    private final LiveTrainTracker trainTracker;
    private static final int UPDATE_INTERVAL_MS = 5000;
    private volatile boolean running = true;

    public SimulationEngine(LiveTrainTracker trainTracker) {
        this.trainTracker = trainTracker;
    }

    @Override
    public void run() {
        while (running) {
            try {
                trainTracker.updateAllTrainStatuses();
                Thread.sleep(UPDATE_INTERVAL_MS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                running = false;
            }
        }
    }

    public void stopSimulation() {
        this.running = false;
    }
}