# Online Ticket Booking System: Concurrent Processing Simulation
 
**Course:** CCA201 Operating Systems, Semester 2, 2026/2027

**Assignment 2 Part A:** Concurrent Processing-Algorithm Implementation
 
## About this project
 
This project simulates an online ticket booking system in which many users try to book from the same limited pool of tickets at the same time.
 
The project has two programs that run the same scenario:
 
| File | Description |
|---|---|
| `withoutSynchronization.java` | No protection on the shared ticket count. Shows the concurrency problems (race condition, overselling, duplicate seats). |
| `withSynchronization.java` | Uses a **binary semaphore** to protect the critical region. Shows the problems fixed. |
