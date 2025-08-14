public class Accomodation {
    private String studentName;
    private double distance;
    private String travelTime;

    public Accomodation(String studentName, double distance, String travelTime) {
        this.studentName = studentName;
        this.distance = distance;
        this.travelTime = travelTime;
    }

    // Getters
    public String getStudentName() {
        return studentName;
    }

    public double getDistance() {
        return distance;
    }

    public String getTravelTime() {
        return travelTime;
    }

    // Setters
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public void setTravelTime(String travelTime) {
        this.travelTime = travelTime;
    }
}
