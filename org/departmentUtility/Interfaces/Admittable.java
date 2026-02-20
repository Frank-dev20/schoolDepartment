package org.departmentUtility.Interfaces;

import org.departmentUtility.base.Applicant;
import org.departmentUtility.base.Student;

public interface Admittable {
    Student admit(Applicant applicant);
}

