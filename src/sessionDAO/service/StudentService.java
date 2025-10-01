package sessionDAO.service;

import sessionDAO.models.Student;

public interface StudentService {
    void addStudentGroupId(Long group, Student newStudent);

}
