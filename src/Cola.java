import java.util.*;

public class Cola {
    private Queue<Turno> turnos = new LinkedList<>();
    private boolean estaVacia = true; 

    public void encolar(Turno turno){
        turnos.add(turno);
        estaVacia = false;
    }
    public Turno desencolar() {
        Turno t = turnos.poll();
        if (turnos.isEmpty()){
            estaVacia = true; 

        }
        return t;
    }
public boolean estaVacia(){
    return estaVacia;}

    public void mostrarCola(){
        for (Turno t : turnos){
            System.out.println(t);
        }
    }
}

