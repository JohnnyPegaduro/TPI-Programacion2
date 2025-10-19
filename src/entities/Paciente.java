package entities;
import java.time.LocalDate;

public class Paciente {
  private Long id;
  private boolean eliminado;
  private String nombre;
  private String apellido;
  private String dni;
  private LocalDate fechaNacimiento;
  private HistoriaClinica historiaClinica; // 1→1 unidireccional

  public Paciente() {}

  public Long getId(){return id;}
  public void setId(Long id){this.id=id;}
  public boolean isEliminado(){return eliminado;}
  public void setEliminado(boolean eliminado){this.eliminado=eliminado;}
  public String getNombre(){return nombre;}
  public void setNombre(String nombre){this.nombre=nombre;}
  public String getApellido(){return apellido;}
  public void setApellido(String apellido){this.apellido=apellido;}
  public String getDni(){return dni;}
  public void setDni(String dni){this.dni=dni;}
  public LocalDate getFechaNacimiento(){return fechaNacimiento;}
  public void setFechaNacimiento(LocalDate fechaNacimiento){this.fechaNacimiento=fechaNacimiento;}
  public HistoriaClinica getHistoriaClinica(){return historiaClinica;}
  public void setHistoriaClinica(HistoriaClinica historiaClinica){this.historiaClinica=historiaClinica;}

  @Override public String toString(){
    return "Paciente{id="+id+", dni='"+dni+"', nombre='"+nombre+"', apellido='"+apellido+
           "', hc="+(historiaClinica!=null?historiaClinica.brief():"null")+"}";
  }
}

