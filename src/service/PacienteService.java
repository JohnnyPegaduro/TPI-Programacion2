package service;
import config.DatabaseConnection; import dao.*; import dao.impl.*; import entities.*;
import java.sql.*; import java.util.*;

public class PacienteService implements GenericService<Paciente> {
  private final PacienteDao pacienteDao = new PacienteDaoImpl();
  private final HistoriaClinicaDao hcDao = new HistoriaClinicaDaoImpl();

  private void validar(Paciente p){
    if(p==null) throw new IllegalArgumentException("Paciente null.");
    if(p.getNombre()==null||p.getNombre().isBlank()) throw new IllegalArgumentException("Nombre obligatorio.");
    if(p.getApellido()==null||p.getApellido().isBlank()) throw new IllegalArgumentException("Apellido obligatorio.");
    if(p.getDni()==null||p.getDni().isBlank()) throw new IllegalArgumentException("DNI obligatorio.");
    if(p.getHistoriaClinica()==null) throw new IllegalArgumentException("Historia clínica obligatoria (1->1).");
  }

  @Override public Paciente insertar(Paciente p) throws SQLException {
    validar(p);
    try(Connection con=DatabaseConnection.getConnection()){
      try{
        con.setAutoCommit(false);
        pacienteDao.create(p, con);
        ((HistoriaClinicaDaoImpl)hcDao).create(p.getHistoriaClinica(), con, p.getId());
        con.commit(); return p;
      }catch(Exception ex){
        con.rollback(); if(ex instanceof SQLException) throw (SQLException)ex;
        throw new SQLException("Error transaccional: "+ex.getMessage(), ex);
      }finally{ try{con.setAutoCommit(true);}catch(Exception ignore){} }
    }
  }

  @Override public void actualizar(Paciente p) throws SQLException {
    if(p.getId()==null) throw new IllegalArgumentException("Id requerido.");
    validar(p);
    try(Connection con=DatabaseConnection.getConnection()){
      try{
        con.setAutoCommit(false);
        pacienteDao.update(p, con);
        hcDao.update(p.getHistoriaClinica(), con);
        con.commit();
      }catch(Exception ex){
        con.rollback(); if(ex instanceof SQLException) throw (SQLException)ex;
        throw new SQLException("Error transaccional: "+ex.getMessage(), ex);
      }finally{ try{con.setAutoCommit(true);}catch(Exception ignore){} }
    }
  }

  @Override public void eliminar(long id) throws SQLException {
    try(Connection con=DatabaseConnection.getConnection()){
      try{
        con.setAutoCommit(false);
        pacienteDao.delete(id, con);
        try(PreparedStatement ps=con.prepareStatement("UPDATE historia_clinica SET eliminado=1 WHERE paciente_id=?")){
          ps.setLong(1,id); ps.executeUpdate();
        }
        con.commit();
      }catch(Exception ex){
        con.rollback(); if(ex instanceof SQLException) throw (SQLException)ex;
        throw new SQLException("Error transaccional: "+ex.getMessage(), ex);
      }finally{ try{con.setAutoCommit(true);}catch(Exception ignore){} }
    }
  }

  @Override public Optional<Paciente> getById(long id) throws SQLException {
    try(Connection con=DatabaseConnection.getConnection()){
      var opt=pacienteDao.read(id, con); if(opt.isEmpty()) return opt; var p=opt.get();
      try(PreparedStatement ps=con.prepareStatement("SELECT id FROM historia_clinica WHERE paciente_id=? AND eliminado=0")){
        ps.setLong(1, id);
        try(ResultSet rs=ps.executeQuery()){
          if(rs.next()){ long hcId=rs.getLong(1); var hOpt=hcDao.read(hcId,con); hOpt.ifPresent(p::setHistoriaClinica); }
        }
      }
      return Optional.of(p);
    }
  }

  @Override public java.util.List<Paciente> getAll() throws SQLException {
    try(Connection con=DatabaseConnection.getConnection()){
      var list=pacienteDao.readAll(con);
      for(var p:list){
        try(PreparedStatement ps=con.prepareStatement("SELECT id FROM historia_clinica WHERE paciente_id=? AND eliminado=0")){
          ps.setLong(1, p.getId());
          try(ResultSet rs=ps.executeQuery()){
            if(rs.next()){ long hcId=rs.getLong(1); var hOpt=hcDao.read(hcId,con); hOpt.ifPresent(p::setHistoriaClinica); }
          }
        }
      }
      return list;
    }
  }

  public Optional<Paciente> findByDni(String dni) throws SQLException { return pacienteDao.findByDni(dni); }
}

