package studenttutoring;

public class Tutor extends User {
    private String tutorID, expertise, availability;
    private double rating;

    public Tutor(String userID, String name, String email, String phoneNo,
                 String tutorID, String expertise, String availability) {
        super(userID, name, email, phoneNo);
        this.tutorID = tutorID;
        this.expertise = expertise;
        this.availability = availability;
    }

    public String getTutorID()      { return tutorID; }
    public String getExpertise()    { return expertise; }
    public String getAvailability() { return availability; }
    public double getRating()       { return rating; }

    @Override
    public String toString() {
        return getName() + " | " + expertise + " | " + availability + " | Rating: " + rating;
    }
}