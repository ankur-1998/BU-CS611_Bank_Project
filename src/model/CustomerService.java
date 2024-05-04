package model;

import java.util.LinkedList;
import java.util.Queue;

public class CustomerService {
    private Queue<Inquiry> inquiries;

    public CustomerService() {
        this.inquiries = new LinkedList<>();
    }

    // Public method to receive a new inquiry
    public void receiveInquiry(String customerName, String question) {
        Inquiry inquiry = new Inquiry(customerName, question);
        inquiries.add(inquiry);
        System.out.println("Received new inquiry from " + customerName + ": " + question);
    }

    // Method to respond to the next inquiry in the queue
    public String respondToInquiry() {
        Inquiry inquiry = inquiries.poll();
        if (inquiry == null) {
            return "No inquiries to respond to at the moment.";
        }

        String response = generateResponse(inquiry);
        return "Response to " + inquiry.getCustomerName() + ": " + response;
    }

    // Helper method to generate a response based on the inquiry's question
    private String generateResponse(Inquiry inquiry) {
        // This method would typically involve more complex logic possibly involving AI or predefined responses
        // For now, it will generate a simple default response
        return "Thank you for your inquiry about '" + inquiry.getQuestion() + "'. We will get back to you shortly.";
    }

    // Public static class to represent a customer inquiry
    public static class Inquiry {
        private String customerName;
        private String question;

        public Inquiry(String customerName, String question) {
            this.customerName = customerName;
            this.question = question;
        }

        public String getCustomerName() {
            return customerName;
        }

        public String getQuestion() {
            return question;
        }
    }
}
