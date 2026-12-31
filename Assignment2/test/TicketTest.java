import java.io.*;
import java.net.*;
import java.util.*;
import java.util.concurrent.*;

public class TicketTest {
    private static class Client implements Closeable {
        final Socket socket;
        final BufferedReader in;
        final PrintWriter out;

        Client(ServerSocket server, ExecutorService pool) throws IOException {
            socket = new Socket(server.getInetAddress(), server.getLocalPort());
            socket.setSoTimeout(5000);
            pool.execute(new TicketServer.TicketHandler(server.accept()));
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);
        }

        void expect(String message) throws IOException {
            String line = in.readLine();
            if (!Objects.equals(line, message)) throw new AssertionError(message + " / " + line);
        }

        public void close() throws IOException {
            socket.close();
        }
    }

    public static void main(String[] args) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(5);
        List<Client> clients = new ArrayList<>();
        List<Integer> seats = new ArrayList<>();
        for (int i = 1; i <= 20; i++) seats.add(i);
        try (ServerSocket server = new ServerSocket(0, 5, InetAddress.getLoopbackAddress())) {
            try (Client c = new Client(server, pool)) {
                for (String input : List.of("abc", "0", "21")) {
                    c.expect("Available seats: " + seats);
                    c.out.println(input);
                    c.expect("Invalid input. Please provide a valid seat number.");
                }
                c.expect("Available seats: " + seats);
                c.out.println("EXIT");
                c.expect(null);
            }

            // 다섯 연결이 같은 목록을 받은 뒤 응답을 기다리지 않고 1번을 요청한다.
            for (int i = 0; i < 5; i++) {
                Client c = new Client(server, pool);
                clients.add(c);
                c.expect("Available seats: " + seats);
            }
            for (Client c : clients) c.out.println(1);
            seats.remove(0);
            List<Client> retry = new ArrayList<>();
            for (Client c : clients) {
                String line = c.in.readLine();
                if ("Seat 1 is already taken. Please choose another seat.".equals(line)) {
                    c.expect("Available seats: " + seats);
                    retry.add(c);
                } else if (!("Seat 1 booked successfully! Remaining seats: " + seats).equals(line)) {
                    throw new AssertionError(line);
                }
            }
            if (retry.size() != 4) throw new AssertionError("중복 예약");
            while (!seats.isEmpty()) {
                Client c;
                if (retry.isEmpty()) {
                    c = new Client(server, pool);
                    clients.add(c);
                    c.expect("Available seats: " + seats);
                } else {
                    c = retry.remove(0);
                }
                int seat = seats.remove(0);
                c.out.println(seat);
                c.expect("Seat " + seat + " booked successfully! Remaining seats: " + seats);
                c.expect(null);
            }
            try (Client c = new Client(server, pool)) {
                c.expect("Available seats: []");
                c.expect(null);
            }
            System.out.println("TicketTest PASS");
        } finally {
            pool.shutdownNow();
            for (Client c : clients) c.close();
        }
    }
}
