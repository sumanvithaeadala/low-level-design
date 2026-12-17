package org.StructuralPatterns.FacadePattern.Solution;

public class OrderService {

    public void createOrder(String orderId, String product, int quantity) {
        // Logic to create an order
        System.out.println("Order created: " + orderId + ", Product: " + product + ", Quantity: " + quantity);
    }

    public void getOrderDetails(String orderId) {
        // Logic to get order details
        System.out.println("Fetching details for order: " + orderId);
    }
}
