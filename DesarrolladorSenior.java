package entornos_de_desarrollo.ProyectoPOO;

import java.util.ArrayList;

public class DesarrolladorSenior extends Empleado {
     private double plusEspecialidad;
     private ArrayList<ProyectoSoftware> listaProyectos;
        public DesarrolladorSenior(String idEmpleado,
        String nombre,double tarifaHora,boolean disponible,double plusEspecialidad){
            super(idEmpleado, nombre, tarifaHora, disponible);
            this.plusEspecialidad=plusEspecialidad;
            this.listaProyectos= new ArrayList<>();
        }
       
        @Override 
         public  void mostrarFicha(){
            System.out.println("Ficha del Senior "+nombre
               +" Plus especialidad: " + plusEspecialidad+
               " Proyectos asignados: " + listaProyectos.size()
            );
         }
           @Override 
 public  boolean puedeAsignarseAProyecto(int proyectosActuales){
    return disponible;
 }
   @Override 
 public double calcularCosteJornada(int horas){
    return horas*(tarifaHora+plusEspecialidad);
 }
 public double getPlusEspecialidad() {
         return plusEspecialidad;
      }
        public void setPlusEspecialidad(double plusEspecialidad) {
           this.plusEspecialidad = plusEspecialidad;
        }
        public ArrayList<ProyectoSoftware> getListaProyectos() {
           return listaProyectos;
        }
      
      }
