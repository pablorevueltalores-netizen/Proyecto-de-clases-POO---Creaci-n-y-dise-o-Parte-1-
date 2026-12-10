package entornos_de_desarrollo.ProyectoPOO;

public class DesarrolladorJunior extends Empleado{
    private DesarrolladorSenior tutorAsignado;
    private ProyectoSoftware proyectoAsignado;
    
    public DesarrolladorJunior(String idEmpleado,
        String nombre,double tarifaHora,boolean disponible,DesarrolladorSenior tutorAsignado){
            super(idEmpleado, nombre, tarifaHora, disponible);
           this.tutorAsignado=tutorAsignado;
}
    @Override
    public void mostrarFicha() {
        System.out.println("Ficha del junior "+nombre);
if (tutorAsignado != null) {
        System.out.println("Tutor: " + tutorAsignado.getNombre());
    }

    if (proyectoAsignado != null) {
        System.out.println("Proyecto: " + proyectoAsignado.getNombreProyecto());
    }
}

    @Override
    public boolean puedeAsignarseAProyecto(int proyectosActuales){
    return proyectosActuales==0 && disponible;

}
public ProyectoSoftware getProyectoAsignado() {
        return proyectoAsignado;
    }
    public void setProyectoAsignado(ProyectoSoftware proyectoAsignado) {
        this.proyectoAsignado = proyectoAsignado;
    }

public DesarrolladorSenior getTutorAsignado() {
        return tutorAsignado;
    }    
public void setTutorAsignado(DesarrolladorSenior tutorAsignado) {
        this.tutorAsignado = tutorAsignado;
    }
    
}
