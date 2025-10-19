package service;
import java.sql.*; import java.util.*;
public interface GenericService<T> {
  T insertar(T t) throws SQLException; void actualizar(T t) throws SQLException;
  void eliminar(long id) throws SQLException; java.util.Optional<T> getById(long id) throws SQLException;
  java.util.List<T> getAll() throws SQLException;
}
