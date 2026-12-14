
/**
 * Online Ticket Booking System WITHOUT synchronization.
 * No semaphore, mutex or synchronized keyword is used.
 */

public class WithoutSynchronization {

    static final int TOTAL_TICKETS = 5;
    static final int USERS = 10;

    // Shared resource
    static int availableTickets = TOTAL_TICKETS;

    static class UserThread extends Thread {

        boolean booked = false;

        UserThread(int id) {
            super("User-" + id);
        }

        public void run() {

            System.out.println(
                getName() + " checking ticket availability..."
            );

            // Step 1: Check available tickets
            if (availableTickets > 0) {

                // Step 2: Select a seat
                int seat = TOTAL_TICKETS
                        - availableTickets + 1;

                System.out.println(
                    getName() + " sees "
                    + availableTickets + " ticket(s) left."
                );

                System.out.println(
                    getName() + " is taking seat " + seat
                );

                try {
                    // Simulate payment/database delay.
                    // Other threads may execute during this time.
                    Thread.sleep(5);

                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }

                // Step 3: Confirm booking
                booked = true;

                System.out.println(
                    getName() + " BOOKED seat " + seat
                );

                // Step 4: Update shared ticket count
                // No synchronization is used.
                availableTickets--;

            } else {

                System.out.println(
                    getName() + " found SOLD OUT"
                );
            }
        }
    }

    public static void main(String[] args)
            throws InterruptedException {

        System.out.println(
            "\n=== Ticket Booking WITHOUT Synchronization ==="
        );

        System.out.println(
            "Tickets: " + TOTAL_TICKETS
            + ", Users: " + USERS + "\n"
        );

        UserThread[] users = new UserThread[USERS];

        // Create and start ten customer threads.
        for (int i = 0; i < USERS; i++) {
            users[i] = new UserThread(i + 1);
            users[i].start();
        }

        // Wait for all customer threads to finish.
        for (int i = 0; i < USERS; i++) {
            users[i].join();
        }

        // Count successful bookings.
        int bookings = 0;

        for (int i = 0; i < USERS; i++) {
            if (users[i].booked) {
                bookings++;
            }
        }

        // Display final results.
        System.out.println("\n=== RESULT ===");

        System.out.println(
            "Tickets at start   : " + TOTAL_TICKETS
        );

        System.out.println(
            "Bookings confirmed : " + bookings
        );

        System.out.println(
            "Tickets remaining  : " + availableTickets
        );

        if (bookings > TOTAL_TICKETS) {

            System.out.println(
                "ERROR: OVERSELLING DETECTED!"
            );

        } else {

            System.out.println(
                "No overselling observed in this run."
            );
        }
    }
}
