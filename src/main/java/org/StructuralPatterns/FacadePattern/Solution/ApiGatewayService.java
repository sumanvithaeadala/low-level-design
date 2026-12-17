package org.StructuralPatterns.FacadePattern.Solution;

public class ApiGatewayService {

    private final UserService userService;
    private final OrderService orderService;
    private final PaymentService paymentService;

    public ApiGatewayService() {
        this.userService = new UserService();
        this.orderService = new OrderService();
        this.paymentService = new PaymentService();
    }

    public void createUser(String username, String password) {
        userService.createUser(username, password);
    }

    public void getUserDetails(String username) {
        userService.getUserDetails(username);
    }

    public void createOrder(String orderId, String product, int quantity) {
        orderService.createOrder(orderId, product, quantity);
    }

    public void getOrderDetails(String orderId) {
        orderService.getOrderDetails(orderId);
    }

    public void processPayment(String orderId, double amount) {
        paymentService.processPayment(orderId, amount);
    }

    public String getFullOrderDetails(String userId, String orderId,double paymentAmount) {
        // Fetch user details
        userService.getUserDetails(userId);

        // Fetch order details
        orderService.getOrderDetails(orderId);
        // Process payment
        paymentService.processPayment(orderId, paymentAmount);

       return "Full order details fetched for user: " + userId + ", order: " + orderId + ", payment processed for amount: $" + paymentAmount;
    }
}
