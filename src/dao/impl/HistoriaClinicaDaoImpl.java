package dao.impl;
import config.DatabaseConnection; import dao.HistoriaClinicaDao; import entities.HistoriaClinica;
import java.sql.*; import java.util.*;

public class HistoriaClinicaDaoImpl implements HistoriaClinicaDao {
  private HistoriaClinica map(ResultSet rs) throws SQLException {
    HistoriaClinica h=new HistoriaClinica();
    h.setId(rs.getLong("id")); h.setEliminado(rs.getBoolean("eliminado"));
    h.setNroHistoria(rs.getString("nro_historia"));
    String gs = rs.getString("grupo_sanguineo");
    h.setGrupoSanguineo(HistoriaClinica.GrupoSanguineo.fromDb(gs));
    h.setAntecedentes(rs.getString("antecedentes"));
    h.setMedicacionActual(rs.getString("medicacion_actual"));
    h.setObservaciones(rs.getString("observaciones"));
    java.sql.Date f = rs.getDate("fecha_apertura");
    h.setFechaApertura(f!=null?f.toLocalDate():null);
    return h;
  }

  @Override public HistoriaClinica create(HistoriaClinica h) throws SQLException {
    try(Connection c=DatabaseConnection.getConnection()){ return create(h,c); }
  }
  @Override public Optional<HistoriaClinica> read(long id) throws SQLException {
    try(Connection c=DatabaseConnection.getConnection()){ return read(id,c); }
  }
  @Override public java.util.List<HistoriaClinica> readAll() throws SQLException {
    try(Connection c=DatabaseConnection.getConnection()){ return readAll(c); }
  }
  @Override public void update(HistoriaClinica h) throws SQLException {
    try(Connection c=DatabaseConnection.getConnection()){ update(h,c); }
  }
  @Override public void delete(long id) throws SQLException {
    try(Connection c=DatabaseConnection.getConnection()){ delete(id,c); }
  }

  @Override public HistoriaClinica create(HistoriaClinica h, Connection c) throws SQLException {
    throw new SQLException("Use create(h, c, pacienteId)");
  }

  public HistoriaClinica create(HistoriaClinica h, Connection c, long pacienteId) throws SQLException {
    String sql="INSERT INTO historia_clinica (eliminado,nro_historia,grupo_sanguineo,antecedentes,medicacion_actual,observaciones,fecha_apertura,paciente_id) VALUES (?,?,?,?,?,?,?,?)";
    try(PreparedStatement ps=c.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
      ps.setBoolean(1,h.isEliminado());
      ps.setString(2,h.getNroHistoria());
      if(h.getGrupoSanguineo()!=null) ps.setString(3,h.getGrupoSanguineo().db()); else ps.setNull(3, Types.VARCHAR);
      ps.setString(4,h.getAntecedentes());
      ps.setString(5,h.getMedicacionActual());
      ps.setString(6,h.getObservaciones());
      if(h.getFechaApertura()!=null) ps.setDate(7, java.sql.Date.valueOf(h.getFechaApertura())); else ps.setNull(7,Types.DATE);
      ps.setLong(8,pacienteId);
      ps.executeUpdate();
      try(ResultSet rs=ps.getGeneratedKeys()){ if(rs.next()) h.setId(rs.getLong(1)); }
      return h;
    }
  }

  @Override public Optional<HistoriaClinica> read(long id, Connection c) throws SQLException {
    try(PreparedStatement ps=c.prepareStatement("SELECT * FROM historia_clinica WHERE id=?")){
      ps.setLong(1,id);
      try(ResultSet rs=ps.executeQuery()){ if(rs.next()) return Optional.of(map(rs)); }
    }
    return Optional.empty();
  }

  @Override public java.util.List<HistoriaClinica> readAll(Connection c) throws SQLException {
    var list=new java.util.ArrayList<HistoriaClinica>();
    try(PreparedStatement ps=c.prepareStatement("SELECT * FROM historia_clinica WHERE eliminado=0 ORDER BY id DESC");
        ResultSet rs=ps.executeQuery()){
      while(rs.next()) list.add(map(rs));
    }
    return list;
  }

  @Override public void update(HistoriaClinica h, Connection c) throws SQLException {
    String sql="UPDATE historia_clinica SET eliminado=?, nro_historia=?, grupo_sanguineo=?, antecedentes=?, medicacion_actual=?, observaciones=?, fecha_apertura=? WHERE id=?";
    try(PreparedStatement ps=c.prepareStatement(sql)){
      ps.setBoolean(1,h.isEliminado());
      ps.setString(2,h.getNroHistoria());
      if(h.getGrupoSanguineo()!=null) ps.setString(3,h.getGrupoSanguineo().db()); else ps.setNull(3, Types.VARCHAR);
      ps.setString(4,h.getAntecedentes());
      ps.setString(5,h.getMedicacionActual());
      ps.setString(6,h.getObservaciones());
      if(h.getFechaApertura()!=null) ps.setDate(7, java.sql.Date.valueOf(h.getFechaApertura())); else ps.setNull(7,Types.DATE);
      ps.setLong(8,h.getId());
      ps.executeUpdate();
    }
  }

  @Override public void delete(long id, Connection c) throws SQLException {
    try(PreparedStatement ps=c.prepareStatement("UPDATE historia_clinica SET eliminado=1 WHERE id=?")){
      ps.setLong(1,id); ps.executeUpdate();
    }
  }
}


