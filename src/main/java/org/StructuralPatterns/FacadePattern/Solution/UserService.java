package org.StructuralPatterns.FacadePattern.Solution;

public class UserService {

    public void createUser(String username, String password) {
        // Logic to create a user
        System.out.println("User created: " + username);
    }

    public void getUserDetails(String username) {
        // Logic to get user details
        System.out.println("Fetching details for user: " + username);
    }
}
