package studenttutoring;

import java.time.LocalDate;

public class Booking {
    private static int counter = 1;

    private String bookingID;
    private String bookingDate;
    private String sessionDate;
    private String sessionTime;
    private String status;          // Pending, Accepted, Rejected, Cancelled, Completed
    private Student student;
    private Tutor tutor;
    private Feedback feedback;      // 0..1

    public Booking(Student student, Tutor tutor, String sessionDate, String sessionTime) {
        this.bookingID = String.format("B%03d", counter++);
        this.bookingDate = LocalDate.now().toString();
        this.student = student;
        this.tutor = tutor;
        this.sessionDate = sessionDate;
        this.sessionTime = sessionTime;
        this.status = "Pending";
    }

    public String getBookingID()   { return bookingID; }
    public String getBookingDate() { return bookingDate; }
    public String getSessionDate() { return sessionDate; }
    public String getSessionTime() { return sessionTime; }
    public String getStatus()      { return status; }
    public Student getStudent()    { return student; }
    public Tutor getTutor()        { return tutor; }
    public Feedback getFeedback()  { return feedback; }
    public boolean hasFeedback()   { return feedback != null; }

    public void setFeedback(Feedback feedback) { this.feedback = feedback; }

    public void createBooking() {
        System.out.println("Booking created successfully!");
        System.out.println(this);
    }

    public void cancelBooking() {
        if (status.equals("Cancelled")) {
            System.out.println("Booking " + bookingID + " is already cancelled.");
        } else if (status.equals("Completed")) {
            System.out.println("Booking " + bookingID + " is completed and cannot be cancelled.");
        } else {
            status = "Cancelled";
            System.out.println("Booking " + bookingID + " has been cancelled.");
        }
    }

    public void updateBookingStatus(String newStatus) {
        switch (newStatus) {
            case "Pending":
            case "Accepted":
            case "Rejected":
            case "Cancelled":
            case "Completed":
                status = newStatus;
                System.out.println("Booking " + bookingID + " status updated to " + status + ".");
                break;
            default:
                System.out.println("Invalid status: " + newStatus);
        }
    }

    @Override
    public String toString() {
        return String.format("[%s] Tutor: %s | Date: %s | Time: %s | Status: %s%s",
                bookingID, tutor.getName(), sessionDate, sessionTime, status,
                hasFeedback() ? " | Feedback given" : "");
    }
}