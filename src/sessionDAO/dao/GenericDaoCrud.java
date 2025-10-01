package sessionDAO.dao;

import sessionDAO.models.Group;

import java.util.List;

public interface GenericDaoCrud<T,S,L> {

    void add(T t);
    List<T> getAll();
    T getById(L l);
    S updateById(L l, T t);
    S deleteById(L l);

    List<T> sortByName(S s);




}
