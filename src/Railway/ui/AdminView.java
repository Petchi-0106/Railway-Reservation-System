package ui;

import core.RailwaySystemCore;
import model.Train;
import exceptions.EmptyFeedbackException;

import javax.swing.*;
import java.awt.*;

public class AdminView extends JPanel {
    private final RailwaySystemCore systemCore;
    private final JTextField txtTrainNum, txtName, txtSource, txtDest, txtTotalSeats, txtPrice;

    public AdminView(RailwaySystemCore core) {
        this.systemCore = core;
        setLayout(new BorderLayout(10, 10));

        JPanel inputPanel = new JPanel(new GridLayout(6, 2, 5, 5));

        txtTrainNum = new JTextField();
        txtName = new JTextField();
        txtSource = new JTextField();
        txtDest = new JTextField();
        txtTotalSeats = new JTextField();
        txtPrice = new JTextField();

        inputPanel.add(new JLabel("Train Number:"));
        inputPanel.add(txtTrainNum);
        inputPanel.add(new JLabel("Train Name:"));
        inputPanel.add(txtName);
        inputPanel.add(new JLabel("Source:"));
        inputPanel.add(txtSource);
        inputPanel.add(new JLabel("Destination:"));
        inputPanel.add(txtDest);
        inputPanel.add(new JLabel("Total Seats:"));
        inputPanel.add(txtTotalSeats);
        inputPanel.add(new JLabel("Base Price:"));
        inputPanel.add(txtPrice);

        JButton addButton = new JButton("Add New Train");
        addButton.addActionListener(e -> addNewTrain());

        add(inputPanel, BorderLayout.NORTH);
        add(addButton, BorderLayout.SOUTH);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
    }

    private void addNewTrain() {
        try {
            String num = txtTrainNum.getText().trim();
            String name = txtName.getText().trim();
            String source = txtSource.getText().trim();
            String dest = txtDest.getText().trim();

            if (num.isEmpty() || name.isEmpty() || source.isEmpty() || dest.isEmpty() || txtTotalSeats.getText().trim().isEmpty() || txtPrice.getText().trim().isEmpty()) {
                throw new EmptyFeedbackException("All fields are required. Please fill in all train details.");
            }

            int seats = Integer.parseInt(txtTotalSeats.getText().trim());

            if (seats <= 0) {
                throw new EmptyFeedbackException("Total Seats must be a positive number.");
            }

            Train newTrain = new Train(num, name, source, dest, seats, seats);
            systemCore.getTrainManager().addTrain(newTrain);

            JOptionPane.showMessageDialog(this, "Train " + num + " added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

            txtTrainNum.setText("");
            txtName.setText("");
            txtSource.setText("");
            txtDest.setText("");
            txtTotalSeats.setText("");
            txtPrice.setText("");

        } catch (EmptyFeedbackException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Seats and Price must be valid numbers.", "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "An unexpected error occurred: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}