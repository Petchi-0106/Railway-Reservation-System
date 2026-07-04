package ui;

import core.LiveTrainTracker;
import core.RailwaySystemCore;
import model.Train;
import core.LiveTrainTracker.TrainStatus;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class LiveTrackerView extends JPanel {
    private final RailwaySystemCore systemCore;
    private final JTextArea statusArea;
    private SwingWorker<Void, String> statusUpdater;

    public LiveTrackerView(RailwaySystemCore core) {
        this.systemCore = core;
        setLayout(new BorderLayout(10, 10));

        statusArea = new JTextArea("Initializing Live Train Tracker...");
        statusArea.setEditable(false);
        statusArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));

        add(new JScrollPane(statusArea), BorderLayout.CENTER);

        startStatusUpdater();
    }

    private void startStatusUpdater() {
        statusUpdater = new SwingWorker<Void, String>() {
            @Override
            protected Void doInBackground() throws Exception {
                while (!isCancelled()) {
                    publish(generateStatusText());
                    Thread.sleep(1000);
                }
                return null;
            }

            @Override
            protected void process(List<String> chunks) {
                if (!chunks.isEmpty()) {
                    statusArea.setText(chunks.get(chunks.size() - 1));
                }
            }
        };
        statusUpdater.execute();
    }

    private String generateStatusText() {
        LiveTrainTracker tracker = systemCore.getTrainTracker();
        List<Train> trains = systemCore.getTrainManager().getAllTrains();

        StringBuilder sb = new StringBuilder();
        sb.append("--- LIVE TRAIN STATUS (SIMULATION) ---\n");
        sb.append(String.format("%-10s %-20s %-15s %-10s %s\n", "Train No.", "Name", "Status", "Progress", "Delay (min)"));
        sb.append("------------------------------------------------------------------------\n");

        for (Train train : trains) {
            TrainStatus status = tracker.getStatus(train.getTrainNumber());
            sb.append(String.format("%-10s %-20s %-15s %-10s %d\n",
                    train.getTrainNumber(),
                    train.getName(),
                    status.getStatus(),
                    status.getRouteProgress() + "%",
                    status.getDelayMinutes()
            ));
        }
        return sb.toString();
    }

    public void stopUpdater() {
        if (statusUpdater != null) {
            statusUpdater.cancel(true);
        }
    }
}