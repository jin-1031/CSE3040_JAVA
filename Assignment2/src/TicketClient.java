import java.io.*;
import java.net.*;
import java.util.Random;

public class TicketClient {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            String clientName = "Client-" + i;
            new Thread(new ClientTask(clientName)).start();
        }
    }

    static class ClientTask implements Runnable {
        private final String clientName;
        private final Random random = new Random();

        public ClientTask(String clientName) {
            this.clientName = clientName;
        }

        @Override
        public void run() {
            try (Socket socket = new Socket("localhost", 8080);
                 BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                 PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {

                System.out.println(clientName + " connected to the server.");
                socket.setSoTimeout(30000);

                while (true) {
                    String availableSeats = readMessage(in);
                    System.out.println(clientName + " received: " + availableSeats);

                    String[] seats = availableSeats.replace("Available seats: ", "").replace("[", "").replace("]", "").split(", ");
                    if (seats.length == 0 || seats[0].isEmpty()) {
                        System.out.println(clientName + ": No seats available.");
                        break;
                    }

                    sleepRandomTime();

                    int randomIndex = random.nextInt(seats.length);
                    String chosenSeat = seats[randomIndex].trim();
                    System.out.println(clientName + " choosing seat: " + chosenSeat);

                    out.println(chosenSeat);

                    String response = readMessage(in);
                    System.out.println(clientName + " received: " + response);

                    if (response.contains("booked successfully")) {
                        return;
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } catch (IOException e) {
                System.err.println(clientName + ": " + e.getMessage());
            }
        }

        private String readMessage(BufferedReader in) throws IOException {
            String message = in.readLine();
            if (message == null) {
                throw new EOFException("Server disconnected.");
            }
            return message;
        }

        private void sleepRandomTime() throws InterruptedException {
            Thread.sleep(5000 + random.nextInt(5001));
        }
    }
}
