package org.departmentUtility.base;

import org.departmentUtility.Interfaces.Teachable;

import java.util.ArrayList;
import java.util.List;

public class Teacher extends Staff implements Teachable {
    private List<Course> courses = new ArrayList<>();

    public Teacher(String id, String name, int age, double salary) {
        super(id, name, age, salary);
    }

    @Override
    public void teach(Course course) {
        courses.add(course);
        System.out.println(getName() + " is teaching " + course.getTitle());
    }

    public List<Course> getCourses() {
        return courses;
    }
}
