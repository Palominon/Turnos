import java.util.*;

public class GestorTurnoMemoria implements GestorTurnos{

    private Cola cola = new Cola();
    private List<Turno> atendidos = new ArrayList<>();
    private List<Cliente> clientes = new ArrayList<>();
    private List<Empleado> empleados = new ArrayList<>();

    @Override
    public void registrarCliente(String nombre){
        clientes.add(new Cliente(nombre));
    }

    @Override
    public void registrarEmpleado(String nombre){
        empleados.add(new Empleado(nombre));
    }

    @Override
    public void agregarTurno(int indexCliente){
        Turno turno = new Turno(clientes.get(indexCliente));
        cola.encolar(turno);
    }

    @Override
    public void atenderSiguiente(int indexEmpleado){
        if (!cola.estaVacia()) {
            Turno turno = cola.desencolar();
            Empleado emp = empleados.get(indexEmpleado);
            emp.atenderTurno(turno);
            atendidos.add(turno);
        }
    }

    @Override
    public void mostrarPendientes(){
        cola.mostrarCola();
    }

    @Override
    public void mostrarAtendidos(){
        for (Turno t : atendidos){
            System.out.println(t);
        }
    }

    public List<Cliente> getClientes(){
        return clientes;
    }

    public List<Empleado> getEmpleados(){
        return empleados;
    }
}