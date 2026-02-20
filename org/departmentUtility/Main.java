package org.departmentUtility;

import org.departmentUtility.base.*;

public class Main {
    public static void main(String[] args) {

        Department programmingDept = new Department("Science");

        Principal principal = new Principal("01", "Dr. Samuel", 55, 15000);

        programmingDept.addStaff(principal);

        Teacher teacher = new Teacher("05", "Mr. Segun", 40, 7000);

        programmingDept.addStaff(teacher);

        Course course = new Course("Java", "Java101");
        programmingDept.addCourse(course);

        teacher.teach(course);

        Applicant applicant = new Applicant("51", "Frank Joseph", 18);

        Student student = principal.admit(applicant);

        programmingDept.addStudent(student);

        student.enroll(course);

        principal.expel(student);

        student.enroll(course);

        System.out.println("Staff member: " + teacher.getName());


    }
}