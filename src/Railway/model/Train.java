package model;

public class Train {
    private String trainNumber;
    private String name;
    private String source;
    private String destination;
    private int totalSeats;
    private int availableSeats;

    public Train(String trainNumber, String name, String source, String destination, int totalSeats, int availableSeats) {
        this.trainNumber = trainNumber;
        this.name = name;
        this.source = source;
        this.destination = destination;
        this.totalSeats = totalSeats;
        this.availableSeats = availableSeats;
    }

    public String getTrainNumber() { return trainNumber; }
    public String getName() { return name; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public int getTotalSeats() { return totalSeats; }
    public int getAvailableSeats() { return availableSeats; }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    @Override
    public String toString() {
        return name + " (" + trainNumber + ") from " + source + " to " + destination +
                " - Seats: " + availableSeats + "/" + totalSeats;
    }
}