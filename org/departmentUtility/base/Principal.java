package org.departmentUtility.base;

import org.departmentUtility.Interfaces.Admittable;
import org.departmentUtility.Interfaces.Expellable;

public class Principal extends Staff implements Expellable, Admittable {
    private static final int MINIMUM_ADMISSION_AGE = 16;

    public Principal(String id, String name, int age, double salary) {
        super(id, name, age, salary);
    }

    @Override
    public void expel(Student student) {
        student.setExpelled(true);
        System.out.println(student.getName() + " has been expelled.");
    }

    @Override
    public Student admit(Applicant applicant) {
        if (applicant.getAge() >= MINIMUM_ADMISSION_AGE) {
            return new Student(applicant.getId(),
                    applicant.getName(),
                    applicant.getAge());
        }
        throw new IllegalArgumentException("Applicant does not meet age requirement.");
    }
}
