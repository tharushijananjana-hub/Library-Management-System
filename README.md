# Library Management System

A console-based library management application developed in Java. This project serves as a practical implementation of fundamental Data Structures and Algorithms concepts for the **Data Structures and Algorithms (ICT 143-2)** module.

## Description
The Library Management System (LMS) is an object-oriented application designed to automate core library operations. It provides a menu-driven console interface to manage books, members, and book transactions efficiently while ensuring fair handling of unavailable books using a queuing mechanism.

## Key Features
- **Book Management:** Add, view, delete, search, and sort book records.
- **Member Management:** Register, view, and remove library members.
- **Transaction Management:** Handle borrowing and returning of books with availability checks.
- **Queue Management:** Manage a FIFO (First-In, First-Out) waiting list for books that are currently unavailable.

## Technical Implementation
This system utilizes standard Java data structures and algorithms:

### Data Structures
- **ArrayList:** Used for `Book` management to provide efficient indexed access for searching and sorting.
- **LinkedList:** Used for `Member` management to support efficient insertion and deletion of member records.
- **Queue:** Used for the `Waiting List` to ensure fair, ordered borrowing requests.

### Algorithms
- **Bubble Sort:** Implemented to sort book records alphabetically by title.
- **Linear Search:** Implemented to locate books by title or keyword.

## Prerequisites
- **Java Development Kit (JDK):** Ensure JDK is installed on your system.

## How to Run
1. Open your terminal or command prompt.
2. Navigate to the `Library-System` directory.
3. Compile the Java file:
   ```bash
   javac Main.java
   ```

4. Run the application:
   ```bash
   java Main
   ```

## Author

**Y. T. J. Piyarathna**

Registration No: **UWU/ICT/24/039**

Course: **Data Structures and Algorithms (ICT 143-2)**

---

## Note

This project was developed for academic purposes as part of the **ICT 143-2 – Data Structures and Algorithms** module. It demonstrates the practical application of **ArrayList**, **LinkedList**, **Queue**, **Bubble Sort**, and **Linear Search** within a console-based Library Management System.