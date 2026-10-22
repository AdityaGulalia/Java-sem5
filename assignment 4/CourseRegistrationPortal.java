
import java.util.*;

class Course {
    String courseCode;
    int capacity;
    HashSet<String> enrolledStudents;
    ArrayList<String> prerequisites;
    LinkedList<String> waitlist;

    Course(String code, int capacity, ArrayList<String> prerequisites) {
        this.courseCode = code;
        this.capacity = capacity;
        this.prerequisites = prerequisites;
        enrolledStudents = new HashSet<>();
        waitlist = new LinkedList<>();
    }
}

public class CourseRegistrationPortal {
    HashMap<String, Course> courses = new HashMap<>();

    // Add a new course
    void addCourse(String code, int capacity, ArrayList<String> prerequisites) {
        courses.put(code, new Course(code, capacity, prerequisites));
        System.out.println("Course added: " + code);
    }

    // Register a student
    void registerStudent(String studentId, String code,
                         HashSet<String> completedCourses) {
        Course c = courses.get(code);

        if (c == null) {
            System.out.println("Course not found!");
            return;
        }

        if (c.enrolledStudents.contains(studentId)
                || c.waitlist.contains(studentId)) {
            System.out.println("Student already registered or waitlisted.");
            return;
        }

        if (!completedCourses.containsAll(c.prerequisites)) {
            System.out.println("Prerequisites not completed!");
            return;
        }

        if (c.enrolledStudents.size() < c.capacity) {
            c.enrolledStudents.add(studentId);
            System.out.println(studentId + " enrolled in " + code);
        } else {
            c.waitlist.addLast(studentId);
            System.out.println(studentId + " added to waitlist for " + code);
        }
    }

    // Drop a student and promote waitlisted students
    void dropStudent(String studentId, String code) {
        Course c = courses.get(code);

        if (c == null) {
            System.out.println("Course not found!");
            return;
        }

        if (!c.enrolledStudents.remove(studentId)) {
            System.out.println("Student is not enrolled.");
            return;
        }

        System.out.println(studentId + " dropped " + code);

        while (!c.waitlist.isEmpty()
                && c.enrolledStudents.size() < c.capacity) {
            String next = c.waitlist.removeFirst();
            c.enrolledStudents.add(next);
            System.out.println(next + " promoted from waitlist.");
        }
    }

    // Display course information
    void displayCourse(String code) {
        Course c = courses.get(code);

        if (c == null) {
            System.out.println("Course not found!");
            return;
        }

        System.out.println("\nCourse Code: " + c.courseCode);
        System.out.println("Capacity: " + c.capacity);
        System.out.println("Prerequisites: " + c.prerequisites);
        System.out.println("Enrolled Students: " + c.enrolledStudents);
        System.out.println("Waitlist: " + c.waitlist);
    }

    public static void main(String[] args) {
        CourseRegistrationPortal portal = new CourseRegistrationPortal();

        portal.addCourse("CS101", 2, new ArrayList<>());
        portal.addCourse("CS201", 2,
                new ArrayList<>(Arrays.asList("CS101")));

        HashSet<String> completed = new HashSet<>();
        completed.add("CS101");

        portal.registerStudent("S101", "CS201", completed);
        portal.registerStudent("S102", "CS201", completed);
        portal.registerStudent("S103", "CS201", completed);

        portal.displayCourse("CS201");

        portal.dropStudent("S101", "CS201");

        portal.displayCourse("CS201");
    }
}
