package studenttutoring;

import java.time.LocalDate;

public class Feedback {
    private static int counter = 1;

    private String feedbackID;
    private double rating;          // 1.0 - 5.0
    private String comment;
    private String feedbackDate;
    private Booking booking;

    public Feedback(Booking booking, double rating, String comment) {
        this.feedbackID = String.format("F%03d", counter++);
        this.booking = booking;
        this.rating = rating;
        this.comment = comment;
        this.feedbackDate = LocalDate.now().toString();
    }

    public String getFeedbackID()   { return feedbackID; }
    public double getRating()       { return rating; }
    public String getComment()      { return comment; }
    public String getFeedbackDate() { return feedbackDate; }
    public Booking getBooking()     { return booking; }

    public boolean submitFeedback() {
        if (!booking.getStatus().equals("Completed")) {
            System.out.println("Feedback can only be given for completed sessions.");
            return false;
        }
        if (booking.hasFeedback()) {
            System.out.println("Feedback has already been submitted for this booking.");
            return false;
        }
        if (rating < 1.0 || rating > 5.0) {
            System.out.println("Rating must be between 1 and 5.");
            return false;
        }
        booking.setFeedback(this);
        System.out.println("Feedback " + feedbackID + " submitted. Thank you!");
        return true;
    }

    @Override
    public String toString() {
        return String.format("[%s] Rating: %.1f | Comment: %s | Date: %s",
                feedbackID, rating, comment, feedbackDate);
    }
}