package org.BehaviouralPatterns.MediatorPattern;

// Chat System
class User {
    private String name;

    public User(String name) {
        this.name = name;
    }

    private String getName() {
        return name;
    }

    public void sendMessage(String mgs, User recepient) {
        System.out.println(this.name + " sends: " + mgs +" to " + recepient.getName());
    }
}


public class WithoutMediatorPattern {

    public static void main(String[] args) {
        User user1 = new User("Alice");
        User user2 = new User("Bob");
        User user3 = new User("Charlie");
        User user4 = new User("David");

        user1.sendMessage("Hello Bob!", user2);
        user2.sendMessage("Hi Alice! How are you?", user1);
        user3.sendMessage("Hey David, long time no see!", user4);
        user4.sendMessage("Hey Charlie! Indeed, it's been a while.", user3);

        //if we need to send message to multiple users, we have to call sendMessage for each user separately, which is not efficient and can lead to tight coupling between users.
        user1.sendMessage("Hello everyone!", user2);
        user1.sendMessage("Hello everyone!", user3);
        user1.sendMessage("Hello everyone!", user4);
    }
}
