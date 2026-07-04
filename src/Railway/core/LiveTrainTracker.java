package core;

import model.Train;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

public class LiveTrainTracker {

    private final Map<String, TrainStatus> trainStatuses;
    private final TrainManager trainManager;

    public LiveTrainTracker(TrainManager trainManager) {
        this.trainManager = trainManager;
        this.trainStatuses = new HashMap<>();
        initializeStatuses();
    }

    private void initializeStatuses() {
        for (Train train : trainManager.getAllTrains()) {
            trainStatuses.put(train.getTrainNumber(), new TrainStatus("On Time", 0));
        }
    }

    public void updateAllTrainStatuses() {
        for (Train train : trainManager.getAllTrains()) {
            TrainStatus status = trainStatuses.get(train.getTrainNumber());

            if (status == null) continue;

            int currentProgress = status.getRouteProgress() + ThreadLocalRandom.current().nextInt(5, 15);
            if (currentProgress >= 100) {
                status.setStatus("Arrived");
                status.setRouteProgress(100);
            } else if (!status.getStatus().equals("Arrived")) {
                status.setRouteProgress(currentProgress);

                if (ThreadLocalRandom.current().nextDouble() < 0.05) {
                    int delayMinutes = ThreadLocalRandom.current().nextInt(5, 30);
                    status.setDelayMinutes(status.getDelayMinutes() + delayMinutes);
                    status.setStatus("Delayed (" + delayMinutes + " min)");
                } else if (!status.getStatus().contains("Delayed")) {
                    status.setStatus("On Time");
                }
            }
        }
    }

    public TrainStatus getStatus(String trainNumber) {
        return trainStatuses.getOrDefault(trainNumber, new TrainStatus("Not Running", 0));
    }

    public static class TrainStatus {
        private String status;
        private int routeProgress;
        private int delayMinutes;

        public TrainStatus(String status, int routeProgress) {
            this.status = status;
            this.routeProgress = routeProgress;
            this.delayMinutes = 0;
        }

        public String getStatus() { return status; }
        public int getRouteProgress() { return routeProgress; }
        public int getDelayMinutes() { return delayMinutes; }

        public void setStatus(String status) { this.status = status; }
        public void setRouteProgress(int routeProgress) { this.routeProgress = routeProgress; }
        public void setDelayMinutes(int delayMinutes) { this.delayMinutes = delayMinutes; }
    }
}