package org.departmentUtility.base;

import org.departmentUtility.Interfaces.Enrollable;

import java.util.ArrayList;
import java.util.List;

public class Student extends Person implements Enrollable {
    private List<Course> courses = new ArrayList<>();
    private boolean expelled = false;

    public Student(String id, String name, int age) {
        super(id, name, age);
    }

    @Override
    public void enroll(Course course) {
        if (!expelled) {
            courses.add(course);
            System.out.println(getName() + " enrolled in " + course.getTitle());
        }
    }

    public void setExpelled(boolean expelled) {
        this.expelled = expelled;
    }

    public boolean isExpelled() {
        return expelled;
    }
}
