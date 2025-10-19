package dao.impl;
import config.DatabaseConnection; import dao.PacienteDao; import entities.Paciente;
import java.sql.*; import java.util.*;

public class PacienteDaoImpl implements PacienteDao {
  private Paciente map(ResultSet rs) throws SQLException {
    Paciente p=new Paciente();
    p.setId(rs.getLong("id")); p.setEliminado(rs.getBoolean("eliminado"));
    p.setNombre(rs.getString("nombre")); p.setApellido(rs.getString("apellido"));
    p.setDni(rs.getString("dni"));
    java.sql.Date f = rs.getDate("fecha_nacimiento");
    p.setFechaNacimiento(f!=null?f.toLocalDate():null);
    return p;
  }
  @Override public Paciente create(Paciente p) throws SQLException { try(Connection c=DatabaseConnection.getConnection()){ return create(p,c);} }
  @Override public Optional<Paciente> read(long id) throws SQLException { try(Connection c=DatabaseConnection.getConnection()){ return read(id,c);} }
  @Override public java.util.List<Paciente> readAll() throws SQLException { try(Connection c=DatabaseConnection.getConnection()){ return readAll(c);} }
  @Override public void update(Paciente p) throws SQLException { try(Connection c=DatabaseConnection.getConnection()){ update(p,c);} }
  @Override public void delete(long id) throws SQLException { try(Connection c=DatabaseConnection.getConnection()){ delete(id,c);} }
  @Override public Optional<Paciente> findByDni(String dni) throws SQLException { try(Connection c=DatabaseConnection.getConnection()){ return findByDni(dni,c);} }

  @Override public Paciente create(Paciente p, Connection c) throws SQLException {
    String sql="INSERT INTO paciente (eliminado,nombre,apellido,dni,fecha_nacimiento) VALUES (?,?,?,?,?)";
    try(PreparedStatement ps=c.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
      ps.setBoolean(1,p.isEliminado()); ps.setString(2,p.getNombre()); ps.setString(3,p.getApellido());
      ps.setString(4,p.getDni());
      if(p.getFechaNacimiento()!=null) ps.setDate(5, java.sql.Date.valueOf(p.getFechaNacimiento())); else ps.setNull(5,Types.DATE);
      ps.executeUpdate();
      try(ResultSet rs=ps.getGeneratedKeys()){ if(rs.next()) p.setId(rs.getLong(1)); }
      return p;
    }
  }

  @Override public Optional<Paciente> read(long id, Connection c) throws SQLException {
    try(PreparedStatement ps=c.prepareStatement("SELECT * FROM paciente WHERE id=?")){
      ps.setLong(1,id);
      try(ResultSet rs=ps.executeQuery()){ if(rs.next()) return Optional.of(map(rs)); }
    }
    return Optional.empty();
  }

  @Override public java.util.List<Paciente> readAll(Connection c) throws SQLException {
    var list=new java.util.ArrayList<Paciente>();
    try(PreparedStatement ps=c.prepareStatement("SELECT * FROM paciente WHERE eliminado=0 ORDER BY id DESC");
        ResultSet rs=ps.executeQuery()){
      while(rs.next()) list.add(map(rs));
    }
    return list;
  }

  @Override public void update(Paciente p, Connection c) throws SQLException {
    String sql="UPDATE paciente SET eliminado=?, nombre=?, apellido=?, dni=?, fecha_nacimiento=? WHERE id=?";
    try(PreparedStatement ps=c.prepareStatement(sql)){
      ps.setBoolean(1,p.isEliminado()); ps.setString(2,p.getNombre()); ps.setString(3,p.getApellido());
      ps.setString(4,p.getDni());
      if(p.getFechaNacimiento()!=null) ps.setDate(5, java.sql.Date.valueOf(p.getFechaNacimiento())); else ps.setNull(5,Types.DATE);
      ps.setLong(6,p.getId());
      ps.executeUpdate();
    }
  }

  @Override public void delete(long id, Connection c) throws SQLException {
    try(PreparedStatement ps=c.prepareStatement("UPDATE paciente SET eliminado=1 WHERE id=?")){
      ps.setLong(1,id); ps.executeUpdate();
    }
  }

  @Override public Optional<Paciente> findByDni(String dni, Connection c) throws SQLException {
    try(PreparedStatement ps=c.prepareStatement("SELECT * FROM paciente WHERE dni=?")){
      ps.setString(1,dni);
      try(ResultSet rs=ps.executeQuery()){ if(rs.next()) return Optional.of(map(rs)); }
    }
    return Optional.empty();
  }
}


