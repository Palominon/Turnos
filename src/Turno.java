public class Turno {

    private static int contador = 1;

    private int numero;
    private boolean atendido;
    private Cliente cliente;
    private Empleado empleado;

    public Turno(Cliente cliente) {
        this.numero = contador++;
        this.atendido = false;
        this.cliente = cliente;
        this.empleado = null;
    }

    // constructor meketrefe
    public Turno(int numero, boolean atendido, Cliente cliente, Empleado empleado) {
        this.numero = numero;
        this.atendido = atendido;
        this.cliente = cliente;
        this.empleado = empleado;
        if (numero >= contador) {
            contador = numero + 1;
        }
    }

    public void asignarEmpleado(Empleado empleado){
        this.empleado = empleado;
}
public void marcarAtendido(){
    this.atendido = true;
}
public boolean isAtendido() {
        return atendido;
    }
    //tostring
     @Override
    public String toString() {
        return "Turno #" + numero + " - " + cliente +
               (empleado != null ? " - Atendido por: " + empleado.getNombre() : "");
    }



}
