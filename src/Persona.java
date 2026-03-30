public class Persona {
//Atributos
private String nombre; 
//cosntructor 
public Persona(String nombre){
    this.nombre = nombre; 
}
//gtts y stts
public void setNombre(String nombre) {
    this.nombre = nombre;
}
public String getNombre() {
    return nombre;
}
//Tostring por si las moscas
@Override
public String toString() {
    return "Persona [nombre=" + nombre + "]";
}

}