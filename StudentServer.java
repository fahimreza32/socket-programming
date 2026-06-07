package server;

import java.io.*;
import java.net.*;
import java.util.Arrays;
import java.util.HashMap;

/**
 * StudentServer.java
 * Course: SE-409 - Advanced Enterprise Java
 * Student: Fahim Reza | ID: 1032
 *
 * Receives student data over Socket.
 * Stores Marks in HashMap<Integer, Integer[]>
 * Stores Names in a String Array
 */
public class StudentServer {

    private static final int PORT = 5000;

    // Collections to store student data as required by assignment
    private static HashMap<Integer, Integer[]> studentMarksMap = new HashMap<>(); // ID -> Marks
    private static String[] studentNames;                                          // Array for names

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║   Student Info Transfer System       ║");
        System.out.println("║   SE-409 | Server Side               ║");
        System.out.println("╚══════════════════════════════════════╝");
        System.out.println("\n[Server] Waiting for client on port " + PORT + "...\n");

        try (ServerSocket serverSocket = new ServerSocket(PORT);
             Socket clientSocket = serverSocket.accept();
             BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
             PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)) {

            System.out.println("[Server] Client connected: " + clientSocket.getInetAddress());

            // Read number of students
            int count = Integer.parseInt(in.readLine().trim());
            studentNames = new String[count]; // Initialize names array

            for (int i = 0; i < count; i++) {
                String line = in.readLine();
                if (line == null) break;

                // Parse: ID,Name,mark1;mark2;mark3
                String[] parts = line.split(",", 3);
                int studentId = Integer.parseInt(parts[0].trim());
                String studentName = parts[1].trim();
                String[] marksStrArr = parts[2].trim().split(";");

                Integer[] marks = new Integer[marksStrArr.length];
                for (int j = 0; j < marksStrArr.length; j++) {
                    marks[j] = Integer.parseInt(marksStrArr[j].trim());
                }

                // Store in collections
                studentNames[i] = studentName;
                studentMarksMap.put(studentId, marks);

                System.out.println("[Server] Received -> ID: " + studentId
                        + " | Name: " + studentName
                        + " | Marks: " + Arrays.toString(marks));
            }

            // Display all records
            displayAllStudents();

            // Send confirmation back to client
            out.println("All " + count + " student record(s) received and stored successfully!");

        } catch (IOException e) {
            System.err.println("[Server Error]: " + e.getMessage());
        }
    }

    private static void displayAllStudents() {
        System.out.println("\n╔══════════════════════════════════════════════════════╗");
        System.out.println("║           ALL RECEIVED STUDENT RECORDS               ║");
        System.out.println("╠══════════╦════════════════════╦═════════════════════╣");
        System.out.printf( "║ %-8s ║ %-18s ║ %-19s ║%n", "ID", "Name", "Marks");
        System.out.println("╠══════════╬════════════════════╬═════════════════════╣");

        int nameIndex = 0;
        for (HashMap.Entry<Integer, Integer[]> entry : studentMarksMap.entrySet()) {
            int id = entry.getKey();
            Integer[] marks = entry.getValue();
            String name = (nameIndex < studentNames.length) ? studentNames[nameIndex++] : "N/A";

            // Calculate average
            int sum = 0;
            for (int m : marks) sum += m;
            double avg = (double) sum / marks.length;

            System.out.printf("║ %-8d ║ %-18s ║ %-19s ║%n",
                    id, name, Arrays.toString(marks));
            System.out.printf("║ %-8s ║ %-18s ║ Avg: %-14.2f ║%n",
                    "", "", avg);
            System.out.println("╠══════════╬════════════════════╬═════════════════════╣");
        }

        System.out.println("╚══════════╩════════════════════╩═════════════════════╝");
        System.out.println("Total Records Stored: " + studentMarksMap.size());

        // Show raw collections
        System.out.println("\n[HashMap - studentMarksMap]: " + studentMarksMap.toString()
                .replace("=", " -> "));
        System.out.println("[Array   - studentNames]  : " + Arrays.toString(studentNames));
    }
}
