import java.io.*;
import java.net.*;
import java.util.*;
import java.util.concurrent.*;

public class TicketServer {
    private static final int SEAT_COUNT = 20;
    private static final List<Integer> availableSeats = new ArrayList<>();
    private static final Object lock = new Object();

    static {
        for (int i = 1; i <= SEAT_COUNT; i++) {
            availableSeats.add(i);
        }
    }

    public static void main(String[] args) {
        int port = 8080;
        ExecutorService threadPool = Executors.newFixedThreadPool(5);

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server started on port " + port);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("A client connected.");
                threadPool.execute(new TicketHandler(clientSocket));
            }
        } catch (IOException e) {
            System.err.println(e.getMessage());
        } finally {
            threadPool.shutdown();
        }
    }

    static class TicketHandler implements Runnable {
        private final Socket clientSocket;

        public TicketHandler(Socket clientSocket) {
            this.clientSocket = clientSocket;
        }

        @Override
        public void run() {
            try (Socket socket = clientSocket;
                 BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                 PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {

                socket.setSoTimeout(30000);
                while (true) {
                    List<Integer> seats;
                    synchronized (lock) {
                        seats = List.copyOf(availableSeats);
                    }
                    out.println("Available seats: " + seats);
                    if (seats.isEmpty() || out.checkError()) return;

                    String input = in.readLine();
                    if (input == null || input.trim().equalsIgnoreCase("EXIT")) return;

                    int chosenSeat;
                    try {
                        chosenSeat = Integer.parseInt(input.trim());
                        if (chosenSeat < 1 || chosenSeat > SEAT_COUNT) {
                            throw new NumberFormatException();
                        }
                    } catch (NumberFormatException e) {
                        out.println("Invalid input. Please provide a valid seat number.");
                        continue;
                    }

                    // 좌석을 배정한 시점의 잔여 목록을 복사한 후 잠금을 풀고 전송한다.
                    boolean booked;
                    synchronized (lock) {
                        booked = availableSeats.remove(Integer.valueOf(chosenSeat));
                        seats = List.copyOf(availableSeats);
                    }
                    if (booked) {
                        String message = "Seat " + chosenSeat + " booked successfully! Remaining seats: " + seats;
                        out.println(message);
                        System.out.println(message);
                        return;
                    }
                    out.println("Seat " + chosenSeat + " is already taken. Please choose another seat.");
                }
            } catch (IOException e) {
                System.err.println(e.getMessage());
            } finally {
                System.out.println("Client disconnected.");
            }
        }
    }
}
