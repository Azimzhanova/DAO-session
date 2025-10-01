package sessionDAO.service;

import java.util.List;

public interface GenericServiceCrud <T, S, L >{
    void add(T t);
    List<T> getAll();
    T getById(L l );
    S updateById(L l, T t);
    S deleteById(L l);
    List<T> sortByName(S s);

}
