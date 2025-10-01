package sessionDAO.dao.impl;

import sessionDAO.dao.GenericDaoCrud;
import sessionDAO.db.Database;
import sessionDAO.models.Group;
import sessionDAO.models.Student;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class GroupDaoImpl implements GenericDaoCrud<Group,String,Long> {


    @Override
    public void add(Group group) {
        Database.groups.add(group);

    }

    @Override
    public List<Group> getAll() {
        return Database.groups;
    }

    @Override
    public Group getById(Long aLong) {
        try {
            for (Group group : Database.groups) {
                if (group.getId().equals(aLong)){
                    return group;
        }else {
                    throw new RuntimeException("Not found group Id: " + group);
                }

            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return  null;
    }

    @Override
    public String updateById(Long id, Group group) {
        try {
            for (Group group1 : Database.groups) {
                if (group1.getId().equals(id)) {
                    group1.setGroupName(group.getGroupName());
                    group1.setInstructorName(group.getInstructorName());
                    return "Success update";
                }else {
                    throw new RuntimeException("Not fount id! " + group);
                }
            }
        }catch (Exception e){
            System.out.println( e.getMessage());
        }
        return null;
    }

    @Override
    public String deleteById(Long delId) {
           Database.groups.removeIf(g->g.getId().equals(delId));
           return "Success delete!";
    }


    @Override
    public List<Group> sortByName(String ascOrDess) {
        Comparator<Group> groupComparator = null;
        if (ascOrDess.equalsIgnoreCase("Asc")){
            groupComparator = Comparator.comparing(Group::getGroupName);
        } else if (ascOrDess.equalsIgnoreCase("Desc")) {
            groupComparator = Comparator.comparing(Group::getGroupName).reversed();
        }

        Database.groups.sort(groupComparator);
        return Database.groups;
    }
}