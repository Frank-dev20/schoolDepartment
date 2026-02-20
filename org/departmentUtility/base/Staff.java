package org.departmentUtility.base;

public abstract class Staff extends Person{
    private double salary;

    protected Staff(String id, String name, int age, double salary) {
        super(id, name, age);
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }
}
