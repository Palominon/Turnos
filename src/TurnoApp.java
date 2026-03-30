import java.util.Scanner;

public class TurnoApp{

    public static void main(String[] args){

        GestorTurnoMemoria sistema = new GestorTurnoMemoria();

        int opcion;

        try (Scanner sc = new Scanner(System.in)){
            do {
                System.out.println("\n################## SISTEMA DE TURNOS ##################");
                System.out.println();
                System.out.println("1. Registrar cliente");
                System.out.println("2. Registrar empleado");
                System.out.println("3. Crear turno");
                System.out.println("4. Atender turno");
                System.out.println("5. Ver pendientes");
                System.out.println("6. Ver atendidos");
                System.out.println("0. Salir");
                System.out.println("\n#########################################################");

                opcion = sc.nextInt();
                sc.nextLine();

            switch (opcion){
                case 1 -> {
                    System.out.print("Nombre cliente: ");
                    sistema.registrarCliente(sc.nextLine());
                }

                case 2->{
                    System.out.print("Nombre empleado: ");
                    sistema.registrarEmpleado(sc.nextLine());
                }

                case 3->{
                    var clientes = sistema.getClientes();
                    for (int i = 0; i < clientes.size(); i++) {
                        System.out.println(i + ". " + clientes.get(i));
                    }
                    int i = sc.nextInt();
                    sistema.agregarTurno(i);
                }

                case 4->{
                    var empleados = sistema.getEmpleados();
                    for (int i = 0; i < empleados.size(); i++) {
                        System.out.println(i + ". " + empleados.get(i));
                    }
                    int i = sc.nextInt();
                    sistema.atenderSiguiente(i);
                }

                case 5-> sistema.mostrarPendientes();
                case 6-> sistema.mostrarAtendidos();
            }

        } while (opcion != 0);
    }
}
}