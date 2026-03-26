package entity;

public class Customer {

    private int id;
    private String name;
    private int age;
    private double salary;
    private int creditScore;

    public Customer() {}

    public Customer(String name, int age, double salary, int creditScore) {
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.creditScore = creditScore;
    }

    public Customer(int id, String name, int age, double salary, int creditScore) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.creditScore = creditScore;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public int getCreditScore() { return creditScore; }
    public void setCreditScore(int creditScore) { this.creditScore = creditScore; }
}