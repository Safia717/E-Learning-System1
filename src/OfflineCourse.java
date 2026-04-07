class OfflineCourse extends Course implements Enroll, Certifiable, Schedulable {

    private String location;
    private double materialFee;

    public OfflineCourse(String id, String title, int duration, double fee,
                         String location, double materialFee) {
        super(id, title, duration, fee);
        this.location = location;
        this.materialFee = materialFee;
    }

    public double calculateFee() {
        return (getBaseFee() * getDuration()) + materialFee;
    }

    public void enrollStudent(String name) {
        System.out.println(name + " enrolled offline");
    }

    public void enrollStudent(String name, String email) {
        System.out.println(name + " (" + email + ")");
    }

    public void issueCertificate(String name) {
        System.out.println("Certificate for " + name);
    }

    public void scheduleClass(String date, String time) {
        System.out.println("Class on " + date + " at " + time);
    }
}

