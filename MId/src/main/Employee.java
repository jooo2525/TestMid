package main;

public class Employee {
    private String code;
    private String name;
    private String gender;
    private String position;
    private double salary;

    public Employee(String code, String name, String gender, String position, double salary) {
        this.code = code;
        this.name = name;
        this.gender = gender;
        this.position = position;
        this.salary = salary;
    }

    public String getCode() { return code; }
    public String getName() { return name; }
    public String getGender() { return gender; }
    public String getPosition() { return position; }
    public double getSalary() { return salary; }

    public void setName(String name) { this.name = name; }
    public void setGender(String gender) { this.gender = gender; }
    public void setPosition(String position) { this.position = position; }
    public void setSalary(double salary) { this.salary = salary; }
}