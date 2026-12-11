
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.*;

class Bid {
    String bidderName;
    double amount;
    String timestamp;

    Bid(String bidderName, double amount) {
        this.bidderName = bidderName;
        this.amount = amount;

        DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("HH:mm:ss");

        this.timestamp =
            LocalDateTime.now().format(formatter);
    }
}

public class AuctionSystems {

    public static void main(String[] args)
            throws InterruptedException {

        Scanner sc = new Scanner(System.in);

        ConcurrentLinkedQueue<Bid> bids =
            new ConcurrentLinkedQueue<>();

        System.out.println("===== ONLINE AUCTION =====");

        System.out.print("Enter number of bidders: ");
        int n = sc.nextInt();
        sc.nextLine();

        ExecutorService executor =
            Executors.newFixedThreadPool(3);

        for (int i = 0; i < n; i++) {

            System.out.print("Enter bidder name: ");
            String name = sc.nextLine();

            System.out.print("Enter bid amount: ");
            double amount = sc.nextDouble();
            sc.nextLine();

            executor.submit(() -> {
                Bid bid = new Bid(name, amount);
                bids.add(bid);

                System.out.println(
                    name + " placed bid: " + amount
                );
            });
        }

        executor.shutdown();
        executor.awaitTermination(
            1, TimeUnit.MINUTES
        );

        System.out.println("\n===== ALL BIDS =====");

        for (Bid b : bids) {
            System.out.println(
                b.bidderName + " | " +
                b.amount + " | " +
                b.timestamp
            );
        }

        Bid winner = bids.stream()
            .max(Comparator.comparingDouble(
                b -> b.amount
            ))
            .orElse(null);

        if (winner != null) {
            System.out.println("\n===== WINNER =====");
            System.out.println(
                "Winner: " + winner.bidderName
            );
            System.out.println(
                "Winning Bid: " + winner.amount
            );
        }

        sc.close();
    }
}
