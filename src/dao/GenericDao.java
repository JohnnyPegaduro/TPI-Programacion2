package dao;
import java.sql.*; import java.util.*;
public interface GenericDao<T> {
  T create(T t) throws SQLException;
  java.util.Optional<T> read(long id) throws SQLException;
  java.util.List<T> readAll() throws SQLException;
  void update(T t) throws SQLException;
  void delete(long id) throws SQLException;
  T create(T t, Connection c) throws SQLException;
  java.util.Optional<T> read(long id, Connection c) throws SQLException;
  java.util.List<T> readAll(Connection c) throws SQLException;
  void update(T t, Connection c) throws SQLException;
  void delete(long id, Connection c) throws SQLException;
}
