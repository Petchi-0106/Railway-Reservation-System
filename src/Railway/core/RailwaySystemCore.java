package core;

import model.User;
import model.Passenger;
import model.Ticket;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

public class RailwaySystemCore {
    private final TrainManager trainManager;
    private final BookingEngine bookingEngine;
    private final PaymentDetailsHandler paymentHandler;
    private final DynamicPricingEngine pricingEngine;
    private final LiveTrainTracker trainTracker;
    private final SimulationEngine simulationEngine;

    private final Map<String, User> userDatabase = new HashMap<>();
    private final Map<String, List<Ticket>> userTickets = new HashMap<>();

    public RailwaySystemCore() {
        this.trainManager = new TrainManager();
        this.paymentHandler = new PaymentDetailsHandler();
        this.pricingEngine = new DynamicPricingEngine();
        this.trainTracker = new LiveTrainTracker(trainManager);
        this.bookingEngine = new BookingEngine(trainManager, this, pricingEngine);
        this.simulationEngine = new SimulationEngine(trainTracker);

        userDatabase.put("user1", new Passenger("user1", "Alice Smith", 30));

        new Thread(simulationEngine).start();
    }

    public TrainManager getTrainManager() {
        return trainManager;
    }

    public BookingEngine getBookingEngine() {
        return bookingEngine;
    }

    public PaymentDetailsHandler getPaymentHandler() {
        return paymentHandler;
    }

    public DynamicPricingEngine getPricingEngine() {
        return pricingEngine;
    }

    public LiveTrainTracker getTrainTracker() {
        return trainTracker;
    }

    public void addTicketToUser(String userId, Ticket ticket) {
        userTickets.computeIfAbsent(userId, k -> new ArrayList<>()).add(ticket);
    }

    public User loginUser(String userId) {
        return userDatabase.get(userId);
    }

    public List<Ticket> getUserTickets(String userId) {
        return userTickets.getOrDefault(userId, new ArrayList<>());
    }

    public void shutdown() {
        simulationEngine.stopSimulation();
    }
}