abstract class Course {
    private String courseId;
    private String title;
    private int duration;
    private double baseFee;

    public Course(String courseId, String title, int duration, double baseFee) {
        this.courseId = courseId;
        this.title = title;
        this.duration = duration;
        this.baseFee = baseFee;
    }

    public String getCourseId() { return courseId; }
    public String getTitle() { return title; }
    public int getDuration() { return duration; }
    public double getBaseFee() { return baseFee; }

    public abstract double calculateFee();

    public void displayCourseDetails() {
        System.out.println(courseId + " - " + title);
    }
}

