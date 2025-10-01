package sessionDAO.dao.impl;

import sessionDAO.dao.GenericDaoCrud;
import sessionDAO.db.Database;
import sessionDAO.models.Group;
import sessionDAO.models.Student;

import java.util.Comparator;
import java.util.List;

public class StudentDaoImpl implements GenericDaoCrud<Student,String,Long> {

    @Override
    public void add(Student student) {
        Database.students.add(student);
    }

    @Override
    public List<Student> getAll() {
        return Database.students;
    }

    @Override
    public Student getById(Long studentId) {
        try {
            for (Student student : Database.students) {
                if (student.getId().equals(studentId)){
                    return student;
                }else {
                    throw new RuntimeException("Not found student id " + studentId);
                }
            }
        }catch (Exception e){
            System.out.println( e.getMessage());
        }
        return null;
    }

    @Override
    public String updateById(Long aLong, Student student) {
        for (Student student1 : Database.students) {
            if (student1.getId().equals(aLong)){
                student1.setName(student1.getName());
                student1.setEmail(student1.getEmail());
                return "Success update!";
            }
        }
        return null;
    }

    @Override
    public String deleteById(Long delId) {
        Database.students.removeIf(student -> student.getId().equals(delId));
        return "Success!";
    }

    @Override
    public List<Student> sortByName(String ascOrDesc) {
        Comparator<Student> studentComparator = null;
        if (ascOrDesc.equalsIgnoreCase("Asc")){
            studentComparator = Comparator.comparing(Student::getName);
        }else if (ascOrDesc.equalsIgnoreCase("Desc")){
            studentComparator = Comparator.comparing(Student::getName).reversed();
        }
        Database.students.sort(studentComparator);
        return Database.students;
    }
}
