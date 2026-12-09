package studenttutoring;

import java.util.Scanner;

public class Student extends User {
    private static final int MAX_BOOKINGS = 50;

    private String studentID;
    private String matricNo;
    private int year;
    private Booking[] bookings = new Booking[MAX_BOOKINGS];
    private int bookingCount = 0;

    public Student(String userID, String name, String email, String phoneNo,
                   String studentID, String matricNo, int year) {
        super(userID, name, email, phoneNo);
        this.studentID = studentID;
        this.matricNo = matricNo;
        setYear(year);
    }

    public String getStudentID() { return studentID; }
    public String getMatricNo()  { return matricNo; }
    public int getYear()         { return year; }

    public void setMatricNo(String matricNo) { this.matricNo = matricNo; }
    public void setYear(int year) {
        if (year >= 1 && year <= 4) this.year = year;
        else System.out.println("Invalid year. Must be 1-4.");
    }

    // Search tutors whose expertise contains the keyword (case-insensitive)
    public Tutor[] searchTutor(Tutor[] tutors, String keyword) {
        keyword = keyword.trim().toLowerCase();
        int matches = 0;
        for (Tutor t : tutors) {
            if (t != null && t.getExpertise().toLowerCase().contains(keyword)) matches++;
        }
        Tutor[] result = new Tutor[matches];
        int idx = 0;
        for (Tutor t : tutors) {
            if (t != null && t.getExpertise().toLowerCase().contains(keyword)) result[idx++] = t;
        }
        return result;
    }

    public void bookSession(Tutor tutor, String sessionDate, String sessionTime) {
        if (bookingCount >= MAX_BOOKINGS) {
            System.out.println("Booking limit reached.");
            return;
        }
        // Prevent double-booking the same tutor slot
        for (int i = 0; i < bookingCount; i++) {
            Booking b = bookings[i];
            boolean active = !b.getStatus().equals("Cancelled") && !b.getStatus().equals("Rejected");
            if (active && b.getTutor() == tutor
                    && b.getSessionDate().equals(sessionDate)
                    && b.getSessionTime().equals(sessionTime)) {
                System.out.println("You already have a booking with this tutor at that slot.");
                return;
            }
        }
        Booking booking = new Booking(this, tutor, sessionDate, sessionTime);
        bookings[bookingCount++] = booking;
        booking.createBooking();
    }

    // Returns an exact-size copy of the student's bookings
    public Booking[] viewBooking() {
        Booking[] copy = new Booking[bookingCount];
        for (int i = 0; i < bookingCount; i++) copy[i] = bookings[i];
        return copy;
    }

    public void displayBookings() {
        if (bookingCount == 0) {
            System.out.println("No bookings yet.");
            return;
        }
        for (int i = 0; i < bookingCount; i++) {
            System.out.println((i + 1) + ". " + bookings[i]);
        }
    }

    public void giveFeedback(Booking booking, double rating, String comment) {
        Feedback fb = new Feedback(booking, rating, comment);
        fb.submitFeedback();
    }

    // ---- Console menu ----
    public void showMenu(Scanner sc, Tutor[] tutors) {
        int choice;
        do {
            System.out.println("\n===== STUDENT MENU (" + getName() + ") =====");
            System.out.println("1. Search tutor by subject");
            System.out.println("2. Book a session");
            System.out.println("3. View my bookings");
            System.out.println("4. Cancel a booking");
            System.out.println("5. Give feedback");
            System.out.println("0. Back / Logout");
            choice = readInt(sc, "Choice: ");

            switch (choice) {
                case 1: menuSearch(sc, tutors); break;
                case 2: menuBook(sc, tutors);   break;
                case 3: displayBookings();      break;
                case 4: menuCancel(sc);         break;
                case 5: menuFeedback(sc);       break;
                case 0: System.out.println("Returning..."); break;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 0);
    }

    private void menuSearch(Scanner sc, Tutor[] tutors) {
        System.out.print("Enter subject/expertise: ");
        Tutor[] found = searchTutor(tutors, sc.nextLine());
        if (found.length == 0) {
            System.out.println("No tutors found.");
            return;
        }
        for (int i = 0; i < found.length; i++) System.out.println((i + 1) + ". " + found[i]);
    }

    private void menuBook(Scanner sc, Tutor[] tutors) {
        int n = 0;
        for (Tutor t : tutors) if (t != null) n++;
        if (n == 0) { System.out.println("No tutors available."); return; }

        for (int i = 0; i < n; i++) System.out.println((i + 1) + ". " + tutors[i]);
        int pick = readInt(sc, "Select tutor number: ");
        if (pick < 1 || pick > n) { System.out.println("Invalid tutor."); return; }

        System.out.print("Session date (YYYY-MM-DD): ");
        String date = sc.nextLine().trim();
        System.out.print("Session time (e.g. 14:00): ");
        String time = sc.nextLine().trim();
        if (date.isEmpty() || time.isEmpty()) { System.out.println("Date and time are required."); return; }

        bookSession(tutors[pick - 1], date, time);
    }

    private void menuCancel(Scanner sc) {
        displayBookings();
        if (bookingCount == 0) return;
        int pick = readInt(sc, "Booking number to cancel: ");
        if (pick < 1 || pick > bookingCount) { System.out.println("Invalid number."); return; }
        bookings[pick - 1].cancelBooking();
    }

    private void menuFeedback(Scanner sc) {
        displayBookings();
        if (bookingCount == 0) return;
        int pick = readInt(sc, "Booking number to review: ");
        if (pick < 1 || pick > bookingCount) { System.out.println("Invalid number."); return; }

        double rating;
        do {
            rating = readInt(sc, "Rating (1-5): ");
            if (rating < 1 || rating > 5) System.out.println("Rating must be 1-5.");
        } while (rating < 1 || rating > 5);

        System.out.print("Comment: ");
        giveFeedback(bookings[pick - 1], rating, sc.nextLine());
    }

    private int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }

    @Override
    public String toString() {
        return "Student: " + getName() + " (" + matricNo + ", Year " + year + ")";
    }
}