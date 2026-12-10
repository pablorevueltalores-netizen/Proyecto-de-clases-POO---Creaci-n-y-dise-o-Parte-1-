package entornos_de_desarrollo.ProyectoPOO;

public class Main {
  

    public static void main(String[] args) {  
      
     ProjectManager manager= new ProjectManager("PM01","Carlos",
     30 ,true ,10);

   
    DesarrolladorSenior senior=new DesarrolladorSenior("S01", 
    "Laura", 25, true, 5);

    DesarrolladorJunior junior1=new DesarrolladorJunior("J01", 
    "Pablo", 15, true, senior);
    
    DesarrolladorJunior junior2=new DesarrolladorJunior("J02", "Ana", 15, true, senior);
ProyectoSoftware proyectoAlfa=new ProyectoSoftware("Proyecto Alfa", "A",
 10000, manager);

 ProyectoSoftware proyectoBeta= new ProyectoSoftware("Proyecto Beta", "Cliente B",
  15000, manager);

  Tarea tarea1 = new Tarea("T01", 
    "Diseño de interfaz", 10);

    tarea1.asignarEmpleado(junior1);

    tarea1.imputarHoras(8);

    proyectoAlfa.agregarTarea(tarea1);

  proyectoAlfa.agregarEmpleado(senior);

proyectoBeta.agregarEmpleado(senior);

proyectoAlfa.agregarEmpleado(junior1);

proyectoBeta.agregarEmpleado(junior1);

Tarea tarea2 = new Tarea("T02", 
    "Desarrollo de base de datos", 15);
    tarea2.asignarEmpleado(senior);

    tarea2.imputarHoras(12);

    proyectoBeta.agregarTarea(tarea2);

    proyectoBeta.agregarEmpleado(junior2);

tarea1.finalizarTarea();
tarea2.finalizarTarea();


System.out.println("\n--- PROYECTO ALFA ---");
proyectoAlfa.generarInforme();



System.out.println("Presupuesto aprobado: " +manager.aprobarPresupuesto(proyectoAlfa));

System.out.println("Riesgo: " +manager.evaluarRiesgoProyecto(proyectoAlfa));


System.out.println("\n--- PROYECTO BETA ---");
proyectoBeta.generarInforme();

System.out.println("Presupuesto aprobado: " +manager.aprobarPresupuesto(proyectoBeta));

System.out.println("Riesgo: " +manager.evaluarRiesgoProyecto(proyectoBeta));
}
}
