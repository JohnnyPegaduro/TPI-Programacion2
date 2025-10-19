package dao;
import entities.Paciente; import java.sql.*; import java.util.Optional;
public interface PacienteDao extends GenericDao<Paciente> {
  Optional<Paciente> findByDni(String dni) throws SQLException;
  Optional<Paciente> findByDni(String dni, Connection con) throws SQLException;
}

