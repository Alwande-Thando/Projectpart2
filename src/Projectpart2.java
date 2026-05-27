/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Student
 */
  import java.util.Random;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class Projectpart2 {

    // ================= LOGIN CLASS =================
    public static class Login {
        private String username;
        private String password;
        private String cellphone;
        private String firstName;
        private String lastName;

        public Login(String u, String p, String c, String f, String l) {
            username = u;
            password = p;
            cellphone = c;
            firstName = f;
            lastName = l;
        }

        public String checkUserName() {
            if (username.contains("_") && username.length() <= 5) {
                return "Username successfully captured.";
            }
            return "Username must contain '_' and be ≤ 5 characters.";
        }

        public String checkPassword() {
            boolean hasCap = false, hasNum = false, hasSpecial = false;

            for (char c : password.toCharArray()) {
                if (Character.isUpperCase(c)) hasCap = true;
                if (Character.isDigit(c)) hasNum = true;
                if (!Character.isLetterOrDigit(c)) hasSpecial = true;
            }

            if (password.length() >= 8 && hasCap && hasNum && hasSpecial) {
                return "Password successfully captured.";
            }

            return "Password must be ≥8 chars, include uppercase, number, and special character.";
        }

        public String checkCell() {
            if (cellphone.matches("\\+27[0-9]{9}")) {
                return "Cell phone number successfully captured.";
            }
            return "Cell number incorrectly formatted.";
        }

        public boolean loginUser(String u, String p) {
            return u.equals(username) && p.equals(password);
        }

        public String loginStatus(boolean success) {
            if (success) {
                return "Welcome " + firstName + " " + lastName + "!";
            }
            return "Login failed. Incorrect username or password.";
        }
    }

    // ================= MESSAGE CLASS =================
    public static class Message {

        private static int messageCount = 0;

        private String recipient;
        private String messageText;
        private String messageID;
        private String messageHash;
        private int messageNumber;

        public Message(String recipient, String messageText) {
            this.recipient = recipient;
            this.messageText = messageText;

            this.messageID = generateID();
            this.messageNumber = messageCount;

            this.messageHash = createHash();

            messageCount++;
        }

        private String generateID() {
            Random rand = new Random();
            return String.valueOf(1000000000L + (long)(rand.nextDouble() * 9000000000L));
        }

        private String createHash() {
            String[] words = messageText.trim().split(" ");
            String first = words[0].toUpperCase();
            String last = words[words.length - 1].toUpperCase();

            return messageID.substring(0, 2) + ":" + messageNumber + ":" + first + last;
        }

        public String checkRecipient() {
            if (recipient.matches("\\+27[0-9]{9}")) {
                return "Cell phone number successfully captured. ";
            }
            return "Cell phone number is incorrectly formatted or does not contain an international code"
                    + "Please correct the number and try again";
        }

        public String checkLength() {
            if (messageText.length() <= 250) {
                return "Message ready to send";
            }
            return "Message exceeds 250 characters.Please reduce the size";
        }

        public void printDetails() {
            System.out.println("\n--- MESSAGE SENT ---");
            System.out.println("ID: " + messageID);
            System.out.println("Hash: " + messageHash);
            System.out.println("Recipient: " + recipient);
            System.out.println("Message: " + messageText);
        }

        public void storeMessage() {
            try {
                FileWriter file = new FileWriter("messages.json", true);

                file.write("{\n");
                file.write("\"MessageID\": \"" + messageID + "\",\n");
                file.write("\"MessageHash\": \"" + messageHash + "\",\n");
                file.write("\"Recipient\": \"" + recipient + "\",\n");
                file.write("\"Message\": \"" + messageText + "\"\n");
                file.write("}\n\n");

                file.close();

                System.out.println("Message stored successfully.");
            } catch (IOException e) {
                System.out.println("File error.");
            }
        }

        public static int getTotalMessages() {
            return messageCount;
        }
    }

    // ================= MAIN =================
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== REGISTRATION ===");

        System.out.print("First name: ");
        String first = input.nextLine();

        System.out.print("Last name: ");
        String last = input.nextLine();

        System.out.print("Username: ");
        String user = input.nextLine();

        System.out.print("Password: ");
        String pass = input.nextLine();

        System.out.print("Cell (+27...): ");
        String cell = input.nextLine();

        Login login = new Login(user, pass, cell, first, last);

        System.out.println(login.checkUserName());
        System.out.println(login.checkPassword());
        System.out.println(login.checkCell());

        System.out.println("\n=== LOGIN ===");

        System.out.print("Username: ");
        String u = input.nextLine();

        System.out.print("Password: ");
        String p = input.nextLine();

        boolean success = login.loginUser(u, p);
        System.out.println(login.loginStatus(success));

        if (!success) {
            System.out.println("Exiting program...");
            return;
        }

        System.out.println("\n=== QUICKCHAT ===");

        System.out.print("How many messages? ");
        int limit = input.nextInt();
        input.nextLine();

        int sent = 0;
        boolean running = true;

        while (running) {

            System.out.println("\n1) Send Message");
            System.out.println("2) View Stats");
            System.out.println("3) Exit");
            System.out.print("Choice: ");

            int option = input.nextInt();
            input.nextLine();

            switch (option) {

                case 1:
                    if (sent >= limit) {
                        System.out.println("Message limit reached.");
                        break;
                    }

                    System.out.print("Recipient (+27...): ");
                    String r = input.nextLine();

                    System.out.print("Message: ");
                    String text = input.nextLine();

                    Message msg = new Message(r, text);

                    if (!msg.checkRecipient().equals("Cell phone number successfully captured.")) {
                        System.out.println("Invalid recipient.");
                        break;
                    }

                    if (!msg.checkLength().equals("Message ready to send.")) {
                        System.out.println("Message too long.");
                        break;
                    }

                    System.out.println("1) Send 2) Discard 3) Store");
                    int choice = input.nextInt();
                    input.nextLine();

                    if (choice == 1) {
                        msg.printDetails();
                        sent++;
                    } else if (choice == 2) {
                        System.out.println("Discarded.");
                    } else if (choice == 3) {
                        msg.storeMessage();
                    }

                    break;

                case 2:
                    System.out.println("Total created: " + Message.getTotalMessages());
                    System.out.println("Sent: " + sent);
                    break;

                case 3:
                    System.out.println("Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }

        input.close();
    }
}
    

