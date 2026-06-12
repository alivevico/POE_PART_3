import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.util.Random;

class Chat {

    public static void startChat() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Welcome to Quick Chat:");
            System.out.println("Select transaction:");
            System.out.println("Option 1- Select Quick Chat:");
            System.out.println("Option 2- Send Quick Chat:");
            System.out.println("Quit:");
            System.out.println("Enter your choice(1,2 or 3):");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("You selection:Selection Quick Chat");
                    System.out.println("This feature is coming soon, please stay tuned");
                    System.out.println("1.Display message recipients");
                    System.out.println("2.Display longest message");
                    System.out.println("3.Search message ID");
                    System.out.println("4.Search recipient");
                    System.out.println("5.Delete message hash");
                    System.out.println("6.Display full report");
                    System.out.println("7.Return to main menu");
                    int manager = scanner.nextInt();
                    scanner.nextLine();
                    switch (manager) {
                        case 1:
                            Manager.displaysendersandrecipients();
                            break;
                        case 2:
                            Manager.displaylongestmessage();
                            break;
                        case 3:
                            System.out.println("Enter message ID to search");
                            String ID = scanner.nextLine();
                            Manager.searchmesssageID(ID);
                            break;
                        case 4:
                            System.out.println("Enter message recipient to search");
                            String recipients = scanner.nextLine();
                            Manager.searchRecipient(recipients);
                            break;
                        case 5:
                            System.out.println("Enter message hash to delete");
                            String hash = scanner.nextLine();
                            Manager.deletemessagehash(hash);
                            break;
                        case 6:
                            Manager.displayfullreport();
                            break;
                        case 7:
                            System.out.println("Return to main menu");
                            break;
                    }
                    break;

                case 2:
                    System.out.println("You selected: Send Quickchat");

                    String recipient;
                    do {
                        System.out.print("Enter your number (must start with +27 and be exactly 12 characters): ");
                        recipient = scanner.nextLine();
                    } while (!(recipient.startsWith("+27") && recipient.length() == 12));

                    System.out.print("Enter your Quickchat (must be 250 characters or less): ");
                    String message = scanner.nextLine();

                    if (message.length() > 250) {
                        System.out.println("Please enter a Quickchat of less than 250 characters.");
                        break;
                    }

                    String messageId = generateMessageId();
                    int messageCount = 0;
                    int currentMessageCount = ++messageCount;
                    String messageHash = generateMessageHash(messageId, currentMessageCount, message);

                    System.out.println("Message Hash: " + messageHash);

                    System.out.println("Choose an option:");
                    System.out.println("Option 1 - Send Quick chat");
                    System.out.println("Option 2 - Disregard Quick chat");
                    System.out.println("Option 3 - Store Quick chat to send later");

                    int subChoice = scanner.nextInt();
                    scanner.nextLine();
                    switch (subChoice) {
                        case 1:
                            System.out.println("Sent and stored");
                            Manager.addmessage(recipient, message, messageHash,"Sender", messageId);
                            StoreMessage(messageId, recipient, message, messageHash);
                            break;

                        case 2:
                            System.out.println("Message deleted");
                            break;

                        case 3:
                            System.out.println("Stored");
                            StoreMessage(messageId, recipient, message, messageHash);
                            break;
                    }
                    break;

                case 3:
                    System.out.println("Quit");
                    return;

                default:
                    System.out.println("Invalid choice, try again");
            }
        }
    }

    static String generateMessageHash(String messageId, int count, String message) {
        String[] words = message.trim().split("\\s+");
        String first = words.length > 0 ? words[0] : "";
        String last = words.length > 1 ? words[words.length - 1] : first;

        return messageId.substring(0, 2) + ":" + count + ":" + first.toUpperCase() + last.toUpperCase();
    }

    static String generateMessageId() {
        Random random = new Random();
        String id = "";

        for (int i = 0; i < 10; i++) {
            id += random.nextInt(10);
        }
        return id;
    }

    public static void StoreMessage(String id, String recipient, String message, String hash) {
        try (FileWriter file = new FileWriter("Stored_message.txt", true)) {
            file.write("MessageId:" + id + "\n");
            file.write("Recipient:" + recipient + "\n");
            file.write("Message:" + message + "\n");
            file.write("Hash:" + hash + "\n");
            file.write("----\n");// Separator

            System.out.println("Message stored successfully in text file");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
