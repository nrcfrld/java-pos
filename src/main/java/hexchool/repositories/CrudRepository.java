package hexchool.repositories;

import java.sql.ResultSet;

interface CrudRepository<T> {
    void add(T entity);
    ResultSet all();
    void delete(int id);
    void update(int id, T entity);
}
