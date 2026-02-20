package org.departmentUtility.base;

import java.util.ArrayList;
import java.util.List;

public class Department {
    private String name;

    private List<Student> students = new ArrayList<>();
    private List<Staff> staffs = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();

    public Department(String name) {
        this.name = name;
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void addStaff(Staff staff) {
        staffs.add(staff);
    }

    public void addCourse(Course course) {
        courses.add(course);
    }
}
