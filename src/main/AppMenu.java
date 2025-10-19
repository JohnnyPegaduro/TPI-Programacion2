package main;
import entities.*; import entities.HistoriaClinica.GrupoSanguineo; import service.PacienteService;
import java.sql.SQLException; import java.time.LocalDate; import java.util.*; 

public class AppMenu {
  private final Scanner sc = new Scanner(System.in);
  private final PacienteService service = new PacienteService();

  public void start(){
    while(true){
      System.out.println("=== TPI :: Paciente -> Historia Clínica (1:1) ===");
      System.out.println("1) Crear Paciente + Historia Clínica");
      System.out.println("2) Listar Pacientes");
      System.out.println("3) Buscar por DNI");
      System.out.println("4) Actualizar Historia Clínica");
      System.out.println("5) Eliminar (baja lógica)");
      System.out.println("0) Salir");
      System.out.print("Opción: "); String op=sc.nextLine().trim();
      try{
        switch(op){
          case "1" -> crear();
          case "2" -> listar();
          case "3" -> buscarDni();
          case "4" -> actualizarHC();
          case "5" -> eliminar();
          case "0" -> { System.out.println("Chau!"); return; }
          default -> System.out.println("Opción inválida.");
        }
      }catch(Exception e){ System.out.println("Error: "+e.getMessage()); }
      System.out.println();
    }
  }

  private void crear() throws SQLException{
    System.out.println("== Alta Paciente ==");
    System.out.print("Nombre: "); String nombre=sc.nextLine();
    System.out.print("Apellido: "); String apellido=sc.nextLine();
    System.out.print("DNI: "); String dni=sc.nextLine();
    System.out.print("Fecha nacimiento (YYYY-MM-DD, opcional): "); String fn=sc.nextLine();
    LocalDate fNac = fn.isBlank()?null:LocalDate.parse(fn);

    System.out.println("== Historia Clínica ==");
    System.out.print("Nro historia (opcional): "); String nro=sc.nextLine();
    System.out.print("Grupo sanguíneo (A+,A-,B+,B-,AB+,AB-,O+,O- o vacío): "); String gs=sc.nextLine().trim().toUpperCase();
    GrupoSanguineo grupo = gs.isBlank()?null:GrupoSanguineo.fromDb(gs);
    System.out.print("Antecedentes (opcional): "); String ant=sc.nextLine();
    System.out.print("Medicación actual (opcional): "); String med=sc.nextLine();
    System.out.print("Observaciones (opcional): "); String obs=sc.nextLine();

    Paciente p=new Paciente();
    p.setNombre(nombre); p.setApellido(apellido); p.setDni(dni); p.setFechaNacimiento(fNac);
    HistoriaClinica h=new HistoriaClinica();
    h.setNroHistoria(nro); h.setGrupoSanguineo(grupo); h.setAntecedentes(ant); h.setMedicacionActual(med); h.setObservaciones(obs);
    h.setFechaApertura(LocalDate.now());
    p.setHistoriaClinica(h);

    service.insertar(p);
    System.out.println("Creado: "+p);
  }

  private void listar() throws SQLException{
    var list=service.getAll(); list.forEach(System.out::println);
    if(list.isEmpty()) System.out.println("(sin datos)");
  }

  private void buscarDni() throws SQLException{
    System.out.print("DNI: "); String dni=sc.nextLine();
    var opt=service.findByDni(dni);
    System.out.println(opt.map(Object::toString).orElse("(no encontrado)"));
  }

  private void actualizarHC() throws SQLException{
    System.out.print("ID de Paciente: "); long id=Long.parseLong(sc.nextLine());
    var pOpt=service.getById(id); if(pOpt.isEmpty()){ System.out.println("No existe."); return; }
    var p=pOpt.get(); var h=p.getHistoriaClinica(); System.out.println("Historia actual: "+h.brief());

    System.out.print("Nuevo grupo (A+,A-,B+,B-,AB+,AB-,O+,O- o vacío para dejar): "); String gs=sc.nextLine().trim().toUpperCase();
    if(!gs.isBlank()) h.setGrupoSanguineo(GrupoSanguineo.fromDb(gs));
    System.out.print("Nueva medicación (enter para dejar): "); String med=sc.nextLine(); if(!med.isBlank()) h.setMedicacionActual(med);
    System.out.print("Nuevas observaciones (enter para dejar): "); String obs=sc.nextLine(); if(!obs.isBlank()) h.setObservaciones(obs);

    service.actualizar(p);
    System.out.println("Actualizado.");
  }

  private void eliminar() throws SQLException{
    System.out.print("ID de Paciente a eliminar: "); long id=Long.parseLong(sc.nextLine());
    service.eliminar(id);
    System.out.println("Baja lógica realizada.");
  }
}

