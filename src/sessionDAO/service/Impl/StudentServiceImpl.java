package sessionDAO.service.Impl;

import sessionDAO.dao.GenericDaoCrud;
import sessionDAO.dao.impl.GroupDaoImpl;
import sessionDAO.dao.impl.StudentDaoImpl;
import sessionDAO.db.Database;
import sessionDAO.models.Group;
import sessionDAO.models.Student;
import sessionDAO.service.GenericServiceCrud;
import sessionDAO.service.StudentService;

import java.util.List;

public class StudentServiceImpl implements GenericServiceCrud<Student,String,Long>, StudentService {

    private final GenericDaoCrud<Student,String,Long> genericDaoCrud = new StudentDaoImpl();

    @Override
    public void add(Student student) {
        genericDaoCrud.add(student);
    }

    @Override
    public List<Student> getAll() {
        return genericDaoCrud.getAll();
    }

    @Override
    public Student getById(Long aLong) {
        return genericDaoCrud.getById(aLong);
    }

    @Override
    public String updateById(Long aLong, Student student) {
        return genericDaoCrud.updateById(aLong,student);
    }

    @Override
    public String deleteById(Long aLong) {
        return genericDaoCrud.deleteById(aLong);
    }

    @Override
    public List<Student> sortByName(String ascOrDesc) {
        return genericDaoCrud.sortByName(ascOrDesc);
    }

    @Override
    public void addStudentGroupId(Long groupId, Student newStudent) {
        for (Group g : Database.groups){
            if (g.getId().equals(groupId)){
                g.getStudents().add(newStudent);
            }
        }
    }
}

