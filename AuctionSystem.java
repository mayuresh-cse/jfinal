
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.*;

class Bid {
    String bidder;
    double amount;
    String timestamp;

    Bid(String bidder, double amount) {
        this.bidder = bidder;
        this.amount = amount;

        DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss.SSS");

        timestamp = LocalDateTime.now().format(formatter);
    }

    public String toString() {
        return bidder + " | Rs." + amount +
               " | " + timestamp;
    }
}

class Auction {
    ConcurrentLinkedQueue<Bid> bids =
        new ConcurrentLinkedQueue<>();

    void placeBid(String bidder, double amount) {
        Bid bid = new Bid(bidder, amount);
        bids.add(bid);

        System.out.println("Bid received: " + bid);
    }

    void displayWinner() {
        Optional<Bid> winner = bids.stream()
            .max(Comparator.comparingDouble(b -> b.amount));

        System.out.println("\n--- AUCTION RESULT ---");

        if (winner.isPresent()) {
            System.out.println("Winner: " +
                               winner.get().bidder);

            System.out.println("Winning Amount: Rs." +
                               winner.get().amount);

            System.out.println("Winning Bid Time: " +
                               winner.get().timestamp);
        } else {
            System.out.println("No bids received!");
        }
    }

    void displayAllBids() {
        System.out.println("\n--- ALL BIDS ---");

        bids.stream()
            .sorted(Comparator.comparingDouble(
                (Bid b) -> b.amount).reversed())
            .forEach(System.out::println);
    }
}

class Bidder implements Runnable {
    Auction auction;
    String name;
    double amount;

    Bidder(Auction auction, String name, double amount) {
        this.auction = auction;
        this.name = name;
        this.amount = amount;
    }

    public void run() {
        auction.placeBid(name, amount);
    }
}

public class AuctionSystem {
    public static void main(String[] args)
            throws InterruptedException {

        Auction auction = new Auction();

        ExecutorService executor =
            Executors.newFixedThreadPool(4);

        System.out.println("--- LIVE AUCTION STARTED ---");

        executor.submit(new Bidder(auction, "Amit", 5000));
        executor.submit(new Bidder(auction, "Rahul", 7500));
        executor.submit(new Bidder(auction, "Priya", 9000));
        executor.submit(new Bidder(auction, "Sneha", 8500));
        executor.submit(new Bidder(auction, "Rohan", 10000));

        executor.shutdown();

        if (!executor.awaitTermination(
                10, TimeUnit.SECONDS)) {
            executor.shutdownNow();
        }

        auction.displayAllBids();
        auction.displayWinner();

        System.out.println("\nAuction Completed!");
    }
}
