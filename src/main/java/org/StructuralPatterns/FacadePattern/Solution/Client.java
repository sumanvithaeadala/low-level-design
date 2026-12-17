package org.StructuralPatterns.FacadePattern.Solution;

public class Client {

    public static void main(String[] args) {

        OrderService orderService = new OrderService();
        orderService.createOrder("ORD123", "Laptop", 1);

        UserService userService = new UserService();
        userService.createUser("john_doe", "password123");

        PaymentService paymentService = new PaymentService();
        paymentService.processPayment("ORD123", 999.99);

        ApiGatewayService apiGatewayService = new ApiGatewayService();
        apiGatewayService.getFullOrderDetails("ORD123", "john_doe", 999.99);


    }
}
