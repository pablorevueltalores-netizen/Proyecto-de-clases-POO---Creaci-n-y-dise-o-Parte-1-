package entornos_de_desarrollo.ProyectoPOO;

import java.util.ArrayList;

public class ProjectManager extends Empleado {
   
    private double plusGestion;
    private ArrayList<ProyectoSoftware> listaProyectosLiderados;
     public ProjectManager(String idEmpleado, String nombre,
            double tarifaHora, boolean disponible, double plusGestion){
                super(idEmpleado, nombre, tarifaHora, disponible);

                this.plusGestion=plusGestion;
                this.listaProyectosLiderados=new ArrayList<>();
            }
           
            @Override
            public void mostrarFicha() {
                System.out.println("Ficha del Project Manager: " + nombre+
  " Plus de gestión: " + plusGestion+
" Proyectos liderados: " + listaProyectosLiderados.size());
            }
            @Override
public boolean puedeAsignarseAProyecto(int proyectosActuales) {
    return disponible;
}

            public double getPlusGestion() {
                return plusGestion;
            }

            public void setPlusGestion(double plusGestion) {
                this.plusGestion = plusGestion;
            }

            public ArrayList<ProyectoSoftware> getListaProyectosLiderados() {
                return listaProyectosLiderados;
            }
            public boolean aprobarPresupuesto(ProyectoSoftware proyecto) {
             return proyecto.calcularCosteTotal() <= proyecto.getPresupuestoMaximo();
            }
            public boolean evaluarRiesgoProyecto(ProyectoSoftware proyecto) {
             return proyecto.calcularCosteTotal() >=
            proyecto.getPresupuestoMaximo() * 0.75;
            }
        }



