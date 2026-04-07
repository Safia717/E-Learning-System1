public class ELearningSystem {
    public static void main(String[] args) {

        // Discount Strategy object
        DiscountStrategy discount = new PercentageDiscount();

        // Courses (Polymorphism)
        Course c1 = new OnlineCourse("C1", "Java", 12, 10, "Zoom", discount);
        Course c2 = new OfflineCourse("C2", "Networking", 8, 15, "Mogadishu", 50);

        // Students
        Student s1 = new Student("S1", "Ali");
        Student s2 = new Student("S2", "Amina");

        // Enroll
        s1.enroll(c1);
        s2.enroll(c2);

        // Polymorphism
        System.out.println("Fee1: " + c1.calculateFee());
        System.out.println("Fee2: " + c2.calculateFee());

        // Online feature
        ((OnlineCourse)c1).trackProgress("Ali", 80);

        // Offline feature
        ((OfflineCourse)c2).scheduleClass("10-Apr", "10AM");
        ((OfflineCourse)c2).issueCertificate("Amina");

        // View
        s1.viewCourses();
        s2.viewCourses();
    }
}
