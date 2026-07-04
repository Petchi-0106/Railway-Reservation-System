package model;

public class Passenger extends User {
    private int age;

    public Passenger(String userId, String name, int age) {
        super(userId, name);
        this.age = age;
    }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
}