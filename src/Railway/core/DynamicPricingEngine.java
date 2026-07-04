package core;

import model.Train;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class DynamicPricingEngine {

    private static final double BASE_PRICE = 100.0;
    private static final double DEMAND_SURGE_FACTOR = 1.25;
    private static final double TIME_DECAY_FACTOR = 0.05;

    public double calculatePrice(Train train, LocalDateTime departureTime) {
        double finalPrice = BASE_PRICE;

        double occupancy = (double) (train.getTotalSeats() - train.getAvailableSeats()) / train.getTotalSeats();

        if (occupancy >= 0.80) {
            finalPrice *= DEMAND_SURGE_FACTOR;
        } else if (occupancy <= 0.20) {
            finalPrice *= 0.90;
        }

        long daysUntilDeparture = ChronoUnit.DAYS.between(LocalDateTime.now(), departureTime);

        if (daysUntilDeparture < 30 && daysUntilDeparture >= 0) {
            long daysPassed = 30 - daysUntilDeparture;
            finalPrice += finalPrice * TIME_DECAY_FACTOR * daysPassed;
        }

        return Math.round(finalPrice * 100.0) / 100.0;
    }
}