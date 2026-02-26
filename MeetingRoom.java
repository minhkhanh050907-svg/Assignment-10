package O_Room;

import java.util.Scanner;

import java.util.Scanner;

public class MeetingRoom extends Room {

    private int capacity;
    private static Scanner sc = new Scanner(System.in);

    public MeetingRoom() {
    }

    public MeetingRoom(String id, String name, double baseCost, int capacity) {
        super(id, name, baseCost);
        this.capacity = capacity;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    @Override
    public void addRoom() {
        System.out.print("Enter MeetingRoom ID: ");
        setId(sc.nextLine());
        System.out.print("Enter name: ");
        setName(sc.nextLine());
        System.out.print("Enter base cost: ");
        setBaseCost(Double.parseDouble(sc.nextLine()));
        System.out.print("Enter capacity: ");
        capacity = Integer.parseInt(sc.nextLine());
    }

    @Override
    public void updateRoom() {
        System.out.print("Enter new name: ");
        setName(sc.nextLine());
        System.out.print("Enter new base cost: ");
        setBaseCost(Double.parseDouble(sc.nextLine()));
        System.out.print("Enter new capacity: ");
        capacity = Integer.parseInt(sc.nextLine());
    }

    @Override
    public void displayDetails() {
        System.out.println("MeetingRoom | ID: " + getId()
                + " | Name: " + getName()
                + " | BaseCost: " + getBaseCost()
                + " | Capacity: " + capacity);
    }
}
