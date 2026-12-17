package org.sumanvitha.uml;

import java.util.ArrayList;
import java.util.List;

class Room {
    private String roomNumber;
    private String roomName;

    public Room(String roomNumber, String roomName) {
        this.roomNumber = roomNumber;
        this.roomName = roomName;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }
}

class House {
    private String houseNumber;
    private String houseName;
    private List<Room> rooms;

    //Strong "has-a" relationship (composition) - House "owns" Rooms, and Rooms cannot exist without the House

    public House() {
        rooms = new ArrayList<>();
        rooms.add(new Room("101", "Living Room"));
        rooms.add(new Room("102", "Bedroom"));
    }

    public void showRooms(){
        for(String room : rooms.stream().map(Room::getRoomName).toList()){
            System.out.println(room);
        }
    }


}
public class CompositionExample {

    public static void main(String[] args) {
        House house = new House();
        System.out.println("Rooms in the house:");

        //If house is destroyed, rooms are also destroyed (composition)
        house.showRooms();
    }
}
