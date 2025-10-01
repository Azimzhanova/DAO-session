package sessionDAO.models;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Group {
    private Long id;
    private String GroupName;
    private List<Student> students = new ArrayList<>();
    private String instructorName;
    private LocalDate date;


    public Group(){}

    public Group(Long id, String groupName, String instructorName, LocalDate date) {
        this.id = id;
        GroupName = groupName;
        this.instructorName = instructorName;
        this.date = date;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getGroupName() {
        return GroupName;
    }

    public void setGroupName(String groupName) {
        GroupName = groupName;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    public String getInstructorName() {
        return instructorName;
    }

    public void setInstructorName(String instructorName) {
        this.instructorName = instructorName;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "Group{" +
                "id=" + id +
                ", GroupName='" + GroupName + '\'' +
                ", students=" + students +
                ", instructorName='" + instructorName + '\'' +
                ", date='" + date + '\'' +
                '}';
    }
}
