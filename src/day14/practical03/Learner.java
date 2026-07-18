package day14.practical03;

public class Learner {

    String learnerId;
    String name;
    double courseFee;
    double amountPaid;
    int[] attendance;

    public Learner(String learnerId, String name, double courseFee, double amountPaid, int[] attendance) {
        this.learnerId = learnerId;
        this.name = name;
        this.courseFee = courseFee;
        this.amountPaid = amountPaid;
        this.attendance = attendance;
    }

    public double calculatePendingFee() {
        return courseFee - amountPaid;
    }

    public double calculateAttendancePercentage() {
        int present = 0;
        for (int i = 0; i < attendance.length; i++) {
            if (attendance[i] == 1) {
                present++;
            }
        }
        return (present / (double) attendance.length) * 100;
    }

    public boolean isCertificateEligible() {
        return calculatePendingFee() == 0 && calculateAttendancePercentage() >= 75;
    }

    public String getEligibilityReason() {
        boolean feePending = calculatePendingFee() > 0;
        boolean attendanceShortage = calculateAttendancePercentage() < 75;

        if (!feePending && !attendanceShortage) {
            return "Eligible";
        }
        if (feePending && attendanceShortage) {
            return "Not Eligible (fee pending, attendance shortage)";
        }
        if (feePending) {
            return "Not Eligible (fee pending)";
        }
        return "Not Eligible (attendance shortage)";
    }

    public void displayReport() {
        System.out.println();
        System.out.println("LEARNER REPORT");
        System.out.println("ID: " + learnerId);
        System.out.println("Name: " + name);
        System.out.printf("Pending Fee: Rs. %.2f%n", calculatePendingFee());
        System.out.printf("Attendance: %.2f%%%n", calculateAttendancePercentage());
        System.out.println("Certificate Eligibility: " + getEligibilityReason());
    }
}
