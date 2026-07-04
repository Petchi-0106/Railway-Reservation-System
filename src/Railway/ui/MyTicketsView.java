package ui;

import core.RailwaySystemCore;
import model.Ticket;
import model.PassengerDetail; // Import the passenger detail model

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MyTicketsView extends JPanel {
    private final RailwaySystemCore systemCore;
    private final JTextArea ticketDisplayArea;

    public MyTicketsView(RailwaySystemCore core) {
        this.systemCore = core;
        setLayout(new BorderLayout(10, 10));

        ticketDisplayArea = new JTextArea("Your booked tickets will be shown here.");
        ticketDisplayArea.setEditable(false);

        JButton refreshButton = new JButton("Refresh My Tickets");
        refreshButton.addActionListener(e -> displayTickets("user1"));

        add(new JScrollPane(ticketDisplayArea), BorderLayout.CENTER);
        add(refreshButton, BorderLayout.SOUTH);
    }

    private void displayTickets(String userId) {
        List<Ticket> tickets = systemCore.getUserTickets(userId);

        StringBuilder sb = new StringBuilder();
        sb.append("--- Tickets for User ID: ").append(userId).append(" ---\n\n");

        if (tickets.isEmpty()) {
            sb.append("You have no active bookings.");
        } else {
            for (Ticket ticket : tickets) {
                sb.append("Ticket ID: ").append(ticket.getTicketId()).append("\n");
                sb.append("Train: ").append(ticket.getTrainNumber()).append(" (").append(ticket.getSource()).append(" -> ").append(ticket.getDestination()).append(")\n");
                sb.append("Status: ").append(ticket.getStatus()).append(" | Total Price: ").append(String.format("$%.2f", ticket.getPrice())).append("\n");

                // --- NEW MULTI-PASSENGER DISPLAY LOGIC ---
                sb.append("Passengers (").append(ticket.getPassengers().size()).append("): ");
                for (PassengerDetail pd : ticket.getPassengers()) {
                    sb.append(pd.getName()).append(" (").append(pd.getAge()).append("), ");
                }
                // Remove the trailing comma and space
                if (!ticket.getPassengers().isEmpty()) {
                    sb.setLength(sb.length() - 2);
                }
                sb.append("\n");
                // ----------------------------------------

                sb.append("-------------------------------\n");
            }
        }
        ticketDisplayArea.setText(sb.toString());
    }
}