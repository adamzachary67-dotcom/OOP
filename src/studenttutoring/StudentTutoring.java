package studenttutoring;

import java.util.Scanner;

public class StudentTutoring {
    public static void main(String[] args) {
        Tutor[] tutors = new Tutor[10];
        tutors[0] = new Tutor("U10", "Aiman", "aiman@x.com", "011", "T01", "Java Programming", "Mon 2-5pm");
        tutors[1] = new Tutor("U11", "Siti", "siti@x.com", "012", "T02", "Computer Networking", "Tue 10-1pm");
        tutors[2] = new Tutor("U12", "Hafiz", "hafiz@x.com", "013", "T03", "Database", "Wed 3-6pm");

        Student s = new Student("U01", "Adam", "adam@x.com", "010", "S01", "CA23004", 3);
        s.showMenu(new Scanner(System.in), tutors);
    }
}