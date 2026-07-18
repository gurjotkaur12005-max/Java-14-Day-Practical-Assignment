package day12.practical03;

public class Enrollment {

    String enrollmentId;
    String learnerName;
    String courseName;
    double fee;
    String paymentStatus;

    
    public Enrollment(String enrollmentId, String learnerName, String courseName, double fee, String paymentStatus) {
        this.enrollmentId = enrollmentId;
        this.learnerName = learnerName;
        this.courseName = courseName;
        this.fee = fee;
        this.paymentStatus = paymentStatus;
    }

   
    public Enrollment(String enrollmentId, String learnerName, String courseName, double fee) {
        this(enrollmentId, learnerName, courseName, fee, "Pending");
    }

    public void displaySummary() {
        System.out.println();
        System.out.println("ENROLLMENT RECORD");
        System.out.println("ID: " + enrollmentId);
        System.out.println("Learner: " + learnerName);
        System.out.println("Course: " + courseName);
        System.out.printf("Fee: Rs. %.2f%n", fee);
        System.out.println("Payment Status: " + paymentStatus);
    }
}