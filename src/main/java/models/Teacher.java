package models;


public class Teacher extends Person {

    private String specialty;
    private double salary;
    private String employeeCode;

    public Teacher(String name, String lastName, String birthdate,
                   String gender, double stature, double weigth,
                   String specialty, double salary, String employeeCode) {

        super(name, lastName, birthdate, gender, stature, weigth);

        this.specialty = specialty;
        this.salary = salary;
        this.employeeCode = employeeCode;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getEmployeeCode() {
        return employeeCode;
    }

    public void setEmployeeCode(String employeeCode) {
        this.employeeCode = employeeCode;
    }

    @Override
    public String toString() {
        return "Teacher{" +
                "name='" + getName() + '\'' +
                ", lastName='" + getLastName() + '\'' +
                ", birthdate='" + getBirthdate() + '\'' +
                ", gender='" + getGender() + '\'' +
                ", stature=" + getStature() +
                ", weigth=" + getWeigth() +
                ", specialty='" + specialty + '\'' +
                ", salary=" + salary +
                ", employeeCode='" + employeeCode + '\'' +
                '}';
    }
}