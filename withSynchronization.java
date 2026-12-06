import java.util.concurrent.Semaphore;

/**
 * Online Ticket Booking System WITH synchronization.
 * Mechanism: binary semaphore s (initial value 1). acquire() = P(s), release() = V(s).
 */

public class withSynchronization {
    static final int TOTAL_TICKETS = 5;
    static final int USERS = 10;

    // Shared resource
    static int availableTickets = TOTAL_TICKETS;

    // Binary semaphore: 1 = free, 0 = busy. "true" = fair (first come, first served)
    static Semaphore s = new Semaphore(1, true);

    static class UserThread extends Thread {
        boolean booked = false;

        UserThread(int id) {
            super("User-" + id);
        }

        public void run() {
            try {
                System.out.println(getName() + " WAITING  -> P(s)");
                s.acquire();   //P(s)
                try {
                    // ENTER Critical region
                    System.out.println(getName() + " ENTERED critical region");
                    if (availableTickets > 0) {
                        int seat = TOTAL_TICKETS - availableTickets + 1;
                        Thread.sleep(5);
                        availableTickets = availableTickets - 1;
                        booked = true;
                        System.out.println(getName() + " BOOKED seat " + seat);
                    } else {
                        System.out.println(getName() + " found SOLD OUT");
                    }
                    // EXIT Critical region
                } finally {
                    System.out.println(getName() + " RELEASED -> V(s)");
                    s.release();   // V(s)
                }
            } catch (InterruptedException e) {
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("\n=== Ticket Booking WITH synchronization (semaphore) ===");
        System.out.println("Tickets: " + TOTAL_TICKETS + ", Users: " + USERS + "\n");

        UserThread[] users = new UserThread[USERS];
        for (int i = 0; i < USERS; i++) {
            users[i] = new UserThread(i + 1);
            users[i].start();
        }
        for (int i = 0; i < USERS; i++) {
            users[i].join(); // waits until this user has finished
        }

        int bookings = 0;
        for (int i = 0; i < USERS; i++) {
            if (users[i].booked) {
                bookings++;
            }
        }

        System.out.println("\n=== RESULT ===");
        System.out.println("Tickets at start   : " + TOTAL_TICKETS);
        System.out.println("Bookings confirmed : " + bookings);
        System.out.println("Tickets remaining  : " + availableTickets);
        if (bookings == TOTAL_TICKETS && availableTickets == 0) {
            System.out.println("CORRECT: no overselling, no double booking.");
        } else {
            System.out.println("ERROR: data is inconsistent!");
        }
    }
}