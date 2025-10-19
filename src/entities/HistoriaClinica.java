package entities;
import java.time.LocalDate;

public class HistoriaClinica {
  public enum GrupoSanguineo {
    A_POS("A+"), A_NEG("A-"), B_POS("B+"), B_NEG("B-"),
    AB_POS("AB+"), AB_NEG("AB-"), O_POS("O+"), O_NEG("O-");
    private final String db;
    GrupoSanguineo(String db){ this.db=db; }
    public String db(){ return db; }
    public static GrupoSanguineo fromDb(String s){
      if(s==null) return null;
      for(GrupoSanguineo g: values()) if(g.db.equalsIgnoreCase(s)) return g;
      throw new IllegalArgumentException("Grupo sanguíneo inválido: "+s);
    }
  }

  private Long id;
  private boolean eliminado;
  private String nroHistoria;        // UNIQUE
  private GrupoSanguineo grupoSanguineo;
  private String antecedentes;
  private String medicacionActual;
  private String observaciones;
  private LocalDate fechaApertura;

  public HistoriaClinica(){}

  public Long getId(){return id;}
  public void setId(Long id){this.id=id;}
  public boolean isEliminado(){return eliminado;}
  public void setEliminado(boolean eliminado){this.eliminado=eliminado;}
  public String getNroHistoria(){return nroHistoria;}
  public void setNroHistoria(String nroHistoria){this.nroHistoria=nroHistoria;}
  public GrupoSanguineo getGrupoSanguineo(){return grupoSanguineo;}
  public void setGrupoSanguineo(GrupoSanguineo grupoSanguineo){this.grupoSanguineo=grupoSanguineo;}
  public String getAntecedentes(){return antecedentes;}
  public void setAntecedentes(String antecedentes){this.antecedentes=antecedentes;}
  public String getMedicacionActual(){return medicacionActual;}
  public void setMedicacionActual(String medicacionActual){this.medicacionActual=medicacionActual;}
  public String getObservaciones(){return observaciones;}
  public void setObservaciones(String observaciones){this.observaciones=observaciones;}
  public LocalDate getFechaApertura(){return fechaApertura;}
  public void setFechaApertura(LocalDate fechaApertura){this.fechaApertura=fechaApertura;}

  public String brief(){ return "HC{nro='"+nroHistoria+"', grupo="+(grupoSanguineo!=null?grupoSanguineo.db():"-")+"}"; }
}

