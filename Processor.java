/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package O_Room;

/**
 *
 * @author Admin
 */
import java.util.Scanner;

public class Processor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RoomList list = new RoomList();
        int choice;

        do {
            System.out.println("\n===== ROOM MANAGEMENT =====");
            System.out.println("1. Add MeetingRoom");
            System.out.println("2. Add BedRoom");
            System.out.println("3. Update Room by ID");
            System.out.println("4. Delete Room by ID");
            System.out.println("5. Find Room by ID");
            System.out.println("6. Display all Rooms");
            System.out.println("7. Count rooms");
            System.out.println("0. Exit");
            System.out.print("Your choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    MeetingRoom mr = new MeetingRoom();
                    mr.addRoom();
                    list.addRoom(mr);
                    break;

                case 2:
                    BedRoom br = new BedRoom();
                    br.addRoom();
                    list.addRoom(br);
                    break;

                case 3:
                    System.out.print("Enter ID to update: ");
                    if (!list.updateRoomById(sc.nextLine()))
                        System.out.println("Not found!");
                    break;

                case 4:
                    System.out.print("Enter ID to delete: ");
                    if (!list.deleteRoomById(sc.nextLine()))
                        System.out.println("Not found!");
                    break;

                case 5:
                    System.out.print("Enter ID to find: ");
                    Room r = list.findRoomById(sc.nextLine());
                    if (r != null) r.displayDetails();
                    else System.out.println("Not found!");
                    break;

                case 6:
                    list.displayAllRooms();
                    break;

                case 7:
                    list.countRooms();
                    break;
            }

        } while (choice != 0);
    }
}
