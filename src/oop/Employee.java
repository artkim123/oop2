package oop;

public class Employee extends Human implements IWork, ILearn {
    private String position;
    private float salary;

    public Employee(String name, int age, boolean alive, String position, float salary) {
        super(name, age, alive);
        this.position = position;
        this.salary = salary;
    }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
    public float getSalary() { return salary; }
    public void setSalary(float salary) { this.salary = salary; }

    @Override
    public String getInfo() {
        return "Employee: name=" + name + ", age=" + age + ", alive=" + alive
                + ", position=" + position + ", salary=" + salary;
    }
    @Override
    public void work() {
        System.out.println(name + " is working as " + position);
    }
    @Override
    public void meet() {
        System.out.println(name + " is in a meeting");
    }
    @Override
    public void study() {
        System.out.println(name + " is learning for work");
    }
    @Override
    public void exam() {
        System.out.println(name + " passed an exam");
    }
}
