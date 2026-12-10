package entornos_de_desarrollo.ProyectoPOO;

import java.util.ArrayList;

public class ProyectoSoftware {

   private String nombreProyecto;
   private String cliente;
   private double presupuestoMaximo;
   private ProjectManager managerResponsable;
   private ArrayList<Empleado> equipoTrabajo;
   private ArrayList<Tarea> listaTareas;

public ProyectoSoftware(String nombreProyecto, String cliente, double presupuestoMaximo,
        ProjectManager managerResponsable) {
    this.nombreProyecto = nombreProyecto;
    this.cliente = cliente;
    this.presupuestoMaximo = presupuestoMaximo;
    this.managerResponsable = managerResponsable;
    this.equipoTrabajo = new ArrayList<>();
    this.listaTareas = new ArrayList<>();
    if (managerResponsable != null) {
        managerResponsable.getListaProyectosLiderados().add(this);
    }
}
public void agregarEmpleado(Empleado empleado){
   
    if (empleado instanceof DesarrolladorJunior) {
        DesarrolladorJunior junior=(DesarrolladorJunior) empleado;
        
        if (junior.getProyectoAsignado()==null && junior.puedeAsignarseAProyecto(0)) {
            this.equipoTrabajo.add(junior);
        junior.setProyectoAsignado(this); 
        }
       
        else{ System.out.println("El empleado "+junior.getNombre()+" no puede ser asignado");

       }
    }
    else if (empleado instanceof DesarrolladorSenior) {
        DesarrolladorSenior senior=(DesarrolladorSenior) empleado;
       
        if (senior.puedeAsignarseAProyecto(
                senior.getListaProyectos().size())) {
        
                    if (!senior.getListaProyectos().contains(this) ){
        this.equipoTrabajo.add(senior);
        senior.getListaProyectos().add(this);
                }
                else{ System.out.println("El Senior ya está asignado a este proyecto");
                }
                
            }
            else {
        System.out.println("El Senior "+senior.getNombre()+" no puede ser asignado");
      }
            
    }
    else {
    System.out.println("Este empleado no puede añadirse al equipo.");
}
    } 
   
    public void agregarTarea(Tarea tarea){
this.listaTareas.add(tarea);

    }
   
    public double calcularCosteTotal(){

        double total=0;

for(int i = 0; i < listaTareas.size(); i++) {
    total = total + listaTareas.get(i).calcularCosteTarea();
    }
   
    return total;
     }
   
   
     public double calcularProgreso(){
       
        if (listaTareas.isEmpty()) {
            return 0.0;
        }
       
        int finalizadas = 0;

        for (int i = 0; i < listaTareas.size(); i++) {
   
    if (listaTareas.get(i).getEstado() == EstadoTarea.FINALIZADA) {
        finalizadas++;}    
   
    }
   
    return (finalizadas * 100.0) / listaTareas.size();
}
 
    
  
public void generarInforme(){
       
         System.out.println("Presupuesto máximo: " + presupuestoMaximo);
    System.out.println("Coste total: " + calcularCosteTotal());
    System.out.println("Progreso: " + calcularProgreso() + "%");

    for (int i = 0; i < equipoTrabajo.size(); i++) {
        equipoTrabajo.get(i).mostrarFicha();
}
    }
    
    public String getNombreProyecto() {
        return nombreProyecto;
    }
    
    public void setNombreProyecto(String nombreProyecto) {
        this.nombreProyecto = nombreProyecto;
    }
   
    public String getCliente() {
        return cliente;
    }
    
    public void setCliente(String cliente) {
        this.cliente = cliente;
    }
    
    public double getPresupuestoMaximo() {
        return presupuestoMaximo;
    }
    
    public void setPresupuestoMaximo(double presupuestoMaximo) {
        this.presupuestoMaximo = presupuestoMaximo;
    }
   
    public ProjectManager getManagerResponsable() {
        return managerResponsable;
    }
   
    public void setManagerResponsable(ProjectManager managerResponsable) {
        if (this.managerResponsable != null){
        this.managerResponsable.getListaProyectosLiderados().remove(this);
    }
        this.managerResponsable = managerResponsable;
          
        if (managerResponsable != null &&
        !managerResponsable.getListaProyectosLiderados().contains(this)) {

        managerResponsable.getListaProyectosLiderados().add(this);
    }
}
    
    public ArrayList<Empleado> getEquipoTrabajo() {
        return equipoTrabajo;
    }
    public ArrayList<Tarea> getListaTareas() {
        return listaTareas;
    }
   
    
}