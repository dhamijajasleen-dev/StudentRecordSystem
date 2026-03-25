public class Student {
    private String studentId;
    private String fullName;
    private String course;
    private String unitsEnrolled;
    private String status;
    private double wam;

    public Student(String studentId, String fullName, String course, String unitsEnrolled, String status, double wam) {
        this.studentId = studentId;
        this.fullName = fullName;
        this.course = course;
        this.unitsEnrolled = unitsEnrolled;
        this.status = status;
        this.wam = wam;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getCourse() {
        return course;
    }

    public String getUnitsEnrolled() {
        return unitsEnrolled;
    }

    public String getStatus() {
        return status;
    }

    public double getWam() {
        return wam;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public void setUnitsEnrolled(String unitsEnrolled) {
        this.unitsEnrolled = unitsEnrolled;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setWam(double wam) {
        this.wam = wam;
    }

    @Override
    public String toString() {
        return studentId + "," + fullName + "," + course + "," + unitsEnrolled + "," + status + "," + wam;
    }
}
