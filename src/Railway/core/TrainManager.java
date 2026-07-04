package core;

import model.Train;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TrainManager {
    private final List<Train> trains;

    public TrainManager() {
        this.trains = new ArrayList<>();
        initializeTrains();
    }

    private void initializeTrains() {
        trains.add(new Train("T001", "Express A", "Delhi", "Mumbai", 500, 100));
        trains.add(new Train("T002", "Local B", "Kolkata", "Chennai", 300, 50));
    }

    public void addTrain(Train train) {
        trains.add(train);
    }

    public Optional<Train> findTrain(String trainNumber) {
        return trains.stream()
                .filter(t -> t.getTrainNumber().equalsIgnoreCase(trainNumber))
                .findFirst();
    }

    public List<Train> searchTrains(String source, String destination) {
        return trains.stream()
                .filter(t -> t.getSource().equalsIgnoreCase(source) &&
                        t.getDestination().equalsIgnoreCase(destination))
                .toList();
    }

    public List<Train> getAllTrains() {
        return trains;
    }
}