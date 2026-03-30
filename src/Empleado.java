public class Empleado extends Persona {
    public Empleado(String nombre){
        super(nombre);
    }
    public void atenderTurno(Turno turno) {
        turno.asignarEmpleado(this);
        turno.marcarAtendido();
    }
    //to string 
    @Override
    public String toString() {
        return "Empleado=" +getNombre();
    }
}
