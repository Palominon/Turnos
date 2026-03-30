public interface GestorTurnos {

    void registrarCliente(String nombre);
    void registrarEmpleado(String nombre);
    void agregarTurno(int indexCliente);
    void atenderSiguiente(int indexEmpleado);
    void mostrarPendientes();
    void mostrarAtendidos();
}