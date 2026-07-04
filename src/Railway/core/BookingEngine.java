package core;

import model.Train;
import model.Ticket;
import model.Passenger;
import model.PassengerDetail;
import exceptions.NoSeatsAvailableException;
import exceptions.TicketNotFoundException;
import exceptions.InvalidPaymentException;
import exceptions.InsufficientFundsException;
import exceptions.TrainNotFoundException;

import java.util.UUID;
import java.time.LocalDateTime;
import java.util.List;

public class BookingEngine {
    private final TrainManager trainManager;
    private final RailwaySystemCore systemCore;
    private final DynamicPricingEngine pricingEngine;

    public BookingEngine(TrainManager trainManager, RailwaySystemCore systemCore, DynamicPricingEngine pricingEngine) {
        this.trainManager = trainManager;
        this.systemCore = systemCore;
        this.pricingEngine = pricingEngine;
    }

    /**
     * Books tickets for a list of passengers on a specific train.
     * @param trainNumber The number of the train.
     * @param primaryUserId The ID of the user initiating the booking.
     * @param passengers A list of PassengerDetail objects (name, age, etc.).
     * @return The created Ticket object.
     */
    public Ticket bookTicket(String trainNumber, String primaryUserId, List<PassengerDetail> passengers)
            throws NoSeatsAvailableException, InvalidPaymentException, InsufficientFundsException, TrainNotFoundException {

        Train train = trainManager.findTrain(trainNumber)
                .orElseThrow(() -> new TrainNotFoundException("Train with number " + trainNumber + " not found."));

        int numTickets = passengers.size();
        if (train.getAvailableSeats() < numTickets) {
            throw new NoSeatsAvailableException("Sorry, only " + train.getAvailableSeats() + " seats are available, but " + numTickets + " were requested.");
        }

        // 1. Calculate Dynamic Price for ONE ticket
        LocalDateTime simulatedDepartureTime = LocalDateTime.now().plusDays(1);
        double pricePerTicket = pricingEngine.calculatePrice(train, simulatedDepartureTime);

        // 2. Calculate Total Bill
        double totalTicketPrice = pricePerTicket * numTickets;

        // 3. Process Payment
        String transactionId = systemCore.getPaymentHandler().processPayment(totalTicketPrice, primaryUserId, "Card");

        // 4. Update seats (subtract number of people)
        train.setAvailableSeats(train.getAvailableSeats() - numTickets);

        // 5. Create Ticket
        String ticketId = "TKT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        Ticket ticket = new Ticket(ticketId, trainNumber, primaryUserId, passengers, LocalDateTime.now(), train.getSource(),
                train.getDestination(), "Confirmed", totalTicketPrice);

        // 6. Store ticket under the primary user ID
        systemCore.addTicketToUser(primaryUserId, ticket);

        return ticket;
    }

    // ... (cancelTicket method remains unchanged)
}