package client;

import java.io.*;
import java.net.*;
import java.util.Scanner;

/**
 * StudentClient.java
 * Course: SE-409 - Advanced Enterprise Java
 * Student: Fahim Reza | ID: 1032
 *
 * Collects student info via Scanner and sends it to the server via Socket.
 */
public class StudentClient {

    private static final String SERVER_HOST = "localhost";
    private static final int SERVER_PORT = 5000;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║   Student Info Transfer System       ║");
        System.out.println("║   SE-409 | Client Side               ║");
        System.out.println("╚══════════════════════════════════════╝");

        System.out.print("\nHow many students do you want to enter? ");
        int count = scanner.nextInt();
        scanner.nextLine(); // consume newline

        try (Socket socket = new Socket(SERVER_HOST, SERVER_PORT);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            System.out.println("\n[Connected to server at " + SERVER_HOST + ":" + SERVER_PORT + "]\n");

            // Send number of students first
            out.println(count);

            for (int i = 1; i <= count; i++) {
                System.out.println("--- Student " + i + " ---");

                System.out.print("Enter Student ID   : ");
                int id = scanner.nextInt();
                scanner.nextLine();

                System.out.print("Enter Student Name : ");
                String name = scanner.nextLine();

                System.out.print("Enter Number of Subjects: ");
                int subjectCount = scanner.nextInt();

                int[] marks = new int[subjectCount];
                for (int j = 0; j < subjectCount; j++) {
                    System.out.print("  Marks for Subject " + (j + 1) + ": ");
                    marks[j] = scanner.nextInt();
                }
                scanner.nextLine();

                // Build message: ID,Name,mark1;mark2;mark3
                StringBuilder marksStr = new StringBuilder();
                for (int j = 0; j < marks.length; j++) {
                    marksStr.append(marks[j]);
                    if (j < marks.length - 1) marksStr.append(";");
                }

                String message = id + "," + name + "," + marksStr;
                out.println(message);
                System.out.println("[Sent to server]: " + message + "\n");
            }

            // Receive acknowledgment from server
            String response = in.readLine();
            System.out.println("\n[Server Response]: " + response);

        } catch (IOException e) {
            System.err.println("[Error] Could not connect to server: " + e.getMessage());
        }

        scanner.close();
    }
}
