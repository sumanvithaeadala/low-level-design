package org.BehaviouralPatterns.MediatorPattern;

import java.util.ArrayList;
import java.util.List;

interface ChatMediator {
    void sendMessage(String msg, ChatUser recipient);
    void addUser(ChatUser user);
}

class ChatRoom implements ChatMediator {
    private List<ChatUser> users;

    public ChatRoom() {
        this.users = new ArrayList<>();
    }

    @Override
    public void sendMessage(String msg, ChatUser sender) {
       for(ChatUser user : users) {
           if(user != sender) {
               user.receiveMessage(msg, sender);
           }
       }
    }

    @Override
    public void addUser(ChatUser user) {
        this.users.add(user);
    }
}

class ChatUser {
    private String name;
    private ChatMediator mediator;

    public ChatUser(String name, ChatMediator mediator) {
        this.name = name;
        this.mediator = mediator;
    }

    public String getName() {
        return name;
    }

    public void receiveMessage(String msg, ChatUser sender) {
        System.out.println(this.name + " received: " + msg + " from " +  sender.getName());
    }

    public void sendMessage(String msg) {
        System.out.println(this.name + " sends: " + msg);
        mediator.sendMessage(msg, this);
    }
}
public class WithMediatorPattern {

    public static void main(String[] args) {
        ChatRoom chatRoom = new ChatRoom();
        ChatUser user1 = new ChatUser("Alice", chatRoom);
        ChatUser user2 = new ChatUser("Bob", chatRoom);
        ChatUser user3 = new ChatUser("Charlie", chatRoom);
        ChatUser user4 = new ChatUser("David", chatRoom);
        ChatUser user5 = new ChatUser("Eve", chatRoom);

        chatRoom.addUser(user1);
        chatRoom.addUser(user2);
        chatRoom.addUser(user3);
        chatRoom.addUser(user4);
        chatRoom.addUser(user5);

        user1.sendMessage("Hey team, I'm Sumanvitha from Hawks team");

    }
}
