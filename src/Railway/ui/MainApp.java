package ui;

import core.RailwaySystemCore;
import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class MainApp extends JFrame {
    private final RailwaySystemCore systemCore;
    private final LiveTrackerView liveTrackerView;

    public MainApp() {
        this.systemCore = new RailwaySystemCore();
        this.liveTrackerView = new LiveTrackerView(systemCore);

        setTitle("Smart Railway Reservation & Simulation System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        JTabbedPane tabbedPane = new JTabbedPane();

        tabbedPane.addTab("Book Ticket 🎫", new TicketView(systemCore));
        tabbedPane.addTab("Live Tracker 🌐", liveTrackerView);
        tabbedPane.addTab("My Tickets 🧾", new MyTicketsView(systemCore));
        tabbedPane.addTab("Admin Console ⚙", new AdminView(systemCore));

        add(tabbedPane, BorderLayout.CENTER);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                liveTrackerView.stopUpdater();
                systemCore.shutdown();
                System.out.println("System threads stopped. Shutting down application.");
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainApp().setVisible(true);
        });
    }
}