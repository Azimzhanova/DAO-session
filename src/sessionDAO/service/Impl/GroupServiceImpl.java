package sessionDAO.service.Impl;

import sessionDAO.dao.GenericDaoCrud;
import sessionDAO.dao.impl.GroupDaoImpl;
import sessionDAO.models.Group;
import sessionDAO.service.GenericServiceCrud;

import java.util.List;

public class GroupServiceImpl implements GenericServiceCrud<Group, String,Long> {

    private final GenericDaoCrud<Group,String,Long >  genericDaoCrud = new GroupDaoImpl();

    @Override
    public void add(Group group) {
        genericDaoCrud.add(group);
    }

    @Override
    public List<Group> getAll() {
        return genericDaoCrud.getAll();
    }

    @Override
    public Group getById(Long aLong) {
        return genericDaoCrud.getById(aLong);
    }

    @Override
    public String updateById(Long aLong, Group group) {
        return genericDaoCrud.updateById(aLong,group);
    }

    @Override
    public String deleteById(Long aLong) {
        return genericDaoCrud.deleteById(aLong);
    }

    @Override
    public List<Group> sortByName(String ascOrDesc) {
        return genericDaoCrud.sortByName(ascOrDesc);
    }
}
