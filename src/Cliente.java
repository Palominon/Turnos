public class Cliente extends Persona {
    public Cliente(String nombre){
        super(nombre);
    } 

    public void atenderTurno(Turno turno){}
//to String

    @Override
    public String toString() {
        return "Cliente: =" + getNombre();
    }

    
}