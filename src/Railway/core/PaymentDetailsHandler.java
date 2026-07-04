package core;

import exceptions.InsufficientFundsException;
import exceptions.InvalidPaymentException;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class PaymentDetailsHandler {

    private static final String TRANSACTION_LOG_FILE = "payment_transactions.log";
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public String processPayment(double amount, String userId, String paymentMethod)
            throws InsufficientFundsException, InvalidPaymentException {

        String transactionId = "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        String status = "FAILED";

        try {
            if (amount <= 0) {
                throw new InvalidPaymentException("Payment amount must be positive.");
            }
            if (paymentMethod == null || paymentMethod.isEmpty()) {
                throw new InvalidPaymentException("Payment method is required.");
            }

            if (amount > 1000.0) {
                throw new InsufficientFundsException("Simulated Insufficient Funds/Transaction Limit Exceeded for amount: " + amount);
            }

            status = "SUCCESS";
            return transactionId;

        } catch (InsufficientFundsException | InvalidPaymentException e) {
            logTransaction(transactionId, userId, amount, paymentMethod, status, e.getMessage());
            throw e;
        } finally {
            if (status.equals("SUCCESS")) {
                logTransaction(transactionId, userId, amount, paymentMethod, status, "N/A");
            }
        }
    }

    private void logTransaction(String id, String userId, double amount, String method, String status, String errorDetails) {
        String timestamp = LocalDateTime.now().format(FORMATTER);
        String logEntry = String.format("%s,%s,%s,%.2f,%s,%s,\"%s\"",
                timestamp, id, userId, amount, method, status, errorDetails);

        try (PrintWriter writer = new PrintWriter(new FileWriter(TRANSACTION_LOG_FILE, true))) {
            writer.println(logEntry);
        } catch (IOException e) {
            System.err.println("CRITICAL FILE HANDLING ERROR: Could not write to transaction log file.");
        }
    }
}