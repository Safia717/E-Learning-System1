import java.util.ArrayList;

class Student {
    private String studentId;
    private String name;
    private ArrayList<Course> courses = new ArrayList<>();

    public Student(String id, String name) {
        this.studentId = id;
        this.name = name;
    }

    public void enroll(Course c) {
        courses.add(c);
        System.out.println(name + " enrolled in " + c.getTitle());
    }

    public void viewCourses() {
        for (Course c : courses) {
            System.out.println(c.getTitle());
        }
    }
}

