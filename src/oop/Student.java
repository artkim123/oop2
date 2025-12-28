package oop;

public final class Student extends Human implements ILearn {
    private String major;
    private float gpa;

    public static int studentCount = 0;
    private final String studentId;

    public Student(String name, int age, boolean alive, String major, float gpa, String studentId) {
        super(name, age, alive);
        this.major = major;
        this.gpa = gpa;
        this.studentId = studentId;
        studentCount++;
    }

    public String getMajor() { return major; }
    public void setMajor(String major) { this.major = major; }

    public float getGpa() { return gpa; }
    public void setGpa(float gpa) { this.gpa = gpa; }

    public final String getStudentId() {
        return studentId;
    }

    @Override
    public String getInfo() {
        return "Student: name=" + name + ", age=" + age + ", alive=" + alive
                + ", major=" + major + ", gpa=" + gpa + ", id=" + studentId;
    }
    @Override
    public void study() {
        System.out.println(name + " is studying " + major);
    }
    @Override
    public void exam() {
        System.out.println(name + " is taking an exam");
    }
}
