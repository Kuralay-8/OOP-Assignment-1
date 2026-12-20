import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        LockerRoom room = new LockerRoom(6);

        int[] sizes = {10, 20, 20, 30, 50, 80};

        for (int size : sizes) {
            room.addLocker(size);
        }

        System.out.println("=== Locker Management System ===");
        System.out.print(room.status());

        while (true) {
            System.out.print("Enter command: ");

            if (!scanner.hasNextLine()) {
                break;
            }

            String input = scanner.nextLine().trim();
            String[] words = input.split("\\s+");

            try {
                switch (words[0]) {

                    case "put":
                        if (words.length != 3) {
                            System.out.println("Error: Invalid command");
                            break;
                        }

                        String name = words[1];
                        int bagSize = Integer.parseInt(words[2]);

                        Student student = new Student(name, bagSize);
                        Locker locker = room.put(student);

                        System.out.println(name + " -> locker "
                                + locker.getNumber()
                                + " (" + locker.getSize() + " l)");
                        break;

                    case "take":
                        if (words.length != 2) {
                            System.out.println("Error: Invalid command");
                            break;
                        }

                        Locker taken = room.take(words[1]);

                        System.out.println(words[1]
                                + " took the bag from locker "
                                + taken.getNumber());
                        break;

                    case "where":
                        if (words.length != 2) {
                            System.out.println("Error: Invalid command");
                            break;
                        }

                        Locker found = room.findLocker(words[1]);

                        if (found == null) {
                            System.out.println("Error: "
                                    + words[1] + " has no locker");
                        } else {
                            System.out.println(words[1]
                                    + ": locker " + found.getNumber());
                        }
                        break;

                    case "status":
                        System.out.print(room.status());
                        break;

                    case "report":
                        System.out.println(room.report());
                        break;

                    case "exit":
                        scanner.close();
                        return;

                    default:
                        System.out.println("Error: Unknown command");
                }

            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid number");
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}