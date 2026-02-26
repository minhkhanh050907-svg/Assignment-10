package O_Room;

import java.util.Scanner;

public class BedRoom extends Room {

    private int numberOfBeds;
    private static Scanner sc = new Scanner(System.in);

    public BedRoom() {
    }

    public BedRoom(String id, String name, double baseCost, int numberOfBeds) {
        super(id, name, baseCost);
        this.numberOfBeds = numberOfBeds;
    }

    public int getNumberOfBeds() {
        return numberOfBeds;
    }

    public void setNumberOfBeds(int numberOfBeds) {
        this.numberOfBeds = numberOfBeds;
    }

    @Override
    public void addRoom() {
        System.out.print("Enter BedRoom ID: ");
        setId(sc.nextLine());
        System.out.print("Enter name: ");
        setName(sc.nextLine());
        System.out.print("Enter base cost: ");
        setBaseCost(Double.parseDouble(sc.nextLine()));
        System.out.print("Enter number of beds: ");
        numberOfBeds = Integer.parseInt(sc.nextLine());
    }

    @Override
    public void updateRoom() {
        System.out.print("Enter new name: ");
        setName(sc.nextLine());
        System.out.print("Enter new base cost: ");
        setBaseCost(Double.parseDouble(sc.nextLine()));
        System.out.print("Enter new number of beds: ");
        numberOfBeds = Integer.parseInt(sc.nextLine());
    }

    @Override
    public void displayDetails() {
        System.out.println("BedRoom | ID: " + getId()
                + " | Name: " + getName()
                + " | BaseCost: " + getBaseCost()
                + " | Beds: " + numberOfBeds);
    }
}
