interface Enroll {
    void enrollStudent(String name);
    void enrollStudent(String name, String email);
}

interface Certifiable {
    void issueCertificate(String studentName);
}

interface Trackable {
    void trackProgress(String studentName, int progressPercentage);
}

interface Schedulable {
    void scheduleClass(String date, String time);
}

