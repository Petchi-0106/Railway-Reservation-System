package ui;
import model.Ticket;
import core.RailwaySystemCore;
import core.BookingEngine;
import model.Train;
import model.PassengerDetail;
import exceptions.NoSeatsAvailableException;
import exceptions.InvalidPaymentException;
import exceptions.InsufficientFundsException;
import exceptions.TrainNotFoundException;
import exceptions.EmptyFeedbackException; // Added for robust input checks

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class TicketView extends JPanel {
    private final RailwaySystemCore systemCore;
    private final JTextArea searchResultsArea;
    private final JTextField txtSource, txtDestination, txtTrainNumber;

    public TicketView(RailwaySystemCore core) {
        // ... (Constructor remains the same)
        this.systemCore = core;
        setLayout(new BorderLayout(10, 10));

        JPanel searchPanel = new JPanel(new FlowLayout());
        txtSource = new JTextField("Delhi", 10);
        txtDestination = new JTextField("Mumbai", 10);
        JButton searchButton = new JButton("Search Trains");
        searchButton.addActionListener(e -> searchTrains());

        searchPanel.add(new JLabel("Source:"));
        searchPanel.add(txtSource);
        searchPanel.add(new JLabel("Destination:"));
        searchPanel.add(txtDestination);
        searchPanel.add(searchButton);
        add(searchPanel, BorderLayout.NORTH);

        searchResultsArea = new JTextArea("Available Trains will appear here...");
        searchResultsArea.setEditable(false);
        add(new JScrollPane(searchResultsArea), BorderLayout.CENTER);

        JPanel bookingPanel = new JPanel(new FlowLayout());
        txtTrainNumber = new JTextField(5);

        JButton bookButton = new JButton("Book Ticket (Multi-Passenger)");
        bookButton.addActionListener(e -> attemptBooking());

        bookingPanel.add(new JLabel("Train No. to Book:"));
        bookingPanel.add(txtTrainNumber);
        bookingPanel.add(bookButton);
        add(bookingPanel, BorderLayout.SOUTH);
    }

    // ... (searchTrains method remains the same)

    private void searchTrains() {
        String source = txtSource.getText().trim();
        String dest = txtDestination.getText().trim();

        List<Train> results = systemCore.getTrainManager().searchTrains(source, dest);

        StringBuilder sb = new StringBuilder();
        if (results.isEmpty()) {
            sb.append("No trains found for this route.");
        } else {
            sb.append("Found ").append(results.size()).append(" train(s):\n\n");
            for (Train train : results) {
                sb.append(train.toString()).append("\n");
            }
        }
        searchResultsArea.setText(sb.toString());
    }

    private void attemptBooking() {
        String trainNumber = txtTrainNumber.getText().trim();
        String primaryUserId = "user1";

        if (trainNumber.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a Train Number.", "Input Required", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 1. Collect Passenger Details via dialogs
        List<PassengerDetail> passengers = new ArrayList<>();
        try {
            String numPeopleStr = JOptionPane.showInputDialog(this, "Enter the number of passengers (1-5):", "Passenger Count", JOptionPane.PLAIN_MESSAGE);

            if (numPeopleStr == null) return; // User canceled

            int numPeople = Integer.parseInt(numPeopleStr.trim());
            if (numPeople <= 0 || numPeople > 5) {
                throw new EmptyFeedbackException("Number of people must be between 1 and 5.");
            }

            for (int i = 1; i <= numPeople; i++) {
                String name = JOptionPane.showInputDialog(this, "Enter Name for Passenger " + i + ":", "Passenger Name", JOptionPane.PLAIN_MESSAGE);
                if (name == null || name.trim().isEmpty()) {
                    throw new EmptyFeedbackException("Name for Passenger " + i + " cannot be empty.");
                }

                String ageStr = JOptionPane.showInputDialog(this, "Enter Age for Passenger " + i + ":", "Passenger Age", JOptionPane.PLAIN_MESSAGE);
                if (ageStr == null || ageStr.trim().isEmpty()) {
                    throw new EmptyFeedbackException("Age for Passenger " + i + " cannot be empty.");
                }
                int age = Integer.parseInt(ageStr.trim());
                if (age <= 0) {
                    throw new EmptyFeedbackException("Age must be positive.");
                }

                // Note: The userId is passed as the primaryUserId for all passengers here,
                // which simplifies the system for this simulation project.
                passengers.add(new PassengerDetail(primaryUserId, name.trim(), age));
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid number or age format.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        } catch (EmptyFeedbackException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "An unexpected input error occurred: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 2. Call Booking Engine
        BookingEngine bookingEngine = systemCore.getBookingEngine();

        try {
            Ticket ticket = bookingEngine.bookTicket(trainNumber, primaryUserId, passengers);
            String message = String.format("Ticket (%s) successfully booked for %d people on Train %s! Total Price: $%.2f",
                    ticket.getTicketId(), passengers.size(), trainNumber, ticket.getPrice());

            JOptionPane.showMessageDialog(this, message, "Success", JOptionPane.INFORMATION_MESSAGE);

            txtTrainNumber.setText("");

        } catch (NoSeatsAvailableException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Booking Failed: No Seats", JOptionPane.ERROR_MESSAGE);
        } catch (TrainNotFoundException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Booking Failed: Train Not Found", JOptionPane.ERROR_MESSAGE);
        } catch (InvalidPaymentException | InsufficientFundsException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Booking Failed: Payment Error", JOptionPane.ERROR_MESSAGE);
        } catch (RuntimeException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Booking Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}