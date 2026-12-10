package entornos_de_desarrollo.ProyectoPOO;

public class Tarea {
    private String codigo;
private String descripcion;
private int horasEstimadas;
private int horasReales;
private EstadoTarea estado;
 private Empleado empleadoAsignado;
 
    public Tarea(String codigo, String descripcion, int horasEstimadas) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.horasEstimadas = horasEstimadas;
        this.horasReales = 0;
        this.estado = EstadoTarea.PENDIENTE;
        this.empleadoAsignado = null;
    }
    public void imputarHoras(int horas){
        if (horas <= 0) {
        System.out.println("Las horas deben ser mayores que cero.");
        return;
    }
        this.horasReales+=horas;
        if (this.estado==EstadoTarea.PENDIENTE) {
            this.estado=EstadoTarea.EN_PROCESO;
            
        }
    }
    public void finalizarTarea(){
        this.estado=EstadoTarea.FINALIZADA;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getHorasEstimadas() {
        return horasEstimadas;
    }

    public void setHorasEstimadas(int horasEstimadas) {
        this.horasEstimadas = horasEstimadas;
    }

    public int getHorasReales() {
        return horasReales;
    }

    public void setHorasReales(int horasReales) {
        this.horasReales = horasReales;
    }

    public EstadoTarea getEstado() {
        return estado;
    }

    public void setEstado(EstadoTarea estado) {
        this.estado = estado;
    }

    public Empleado getEmpleadoAsignado() {
        return empleadoAsignado;
    }

    public void setEmpleadoAsignado(Empleado empleadoAsignado) {
        this.empleadoAsignado= empleadoAsignado;
    }

    public void asignarEmpleado(Empleado empleado){
        this.empleadoAsignado=empleado;
    }
    public double calcularCosteTarea(){
        if (empleadoAsignado==null) {
            return 0;
        }
    return empleadoAsignado.calcularCosteJornada(horasReales);
    }

 
}
