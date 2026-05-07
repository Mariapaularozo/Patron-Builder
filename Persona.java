public class Persona {
    private final String nombre;
    private final int    edad;
    private final String ciudad;

    Persona(String nombre, int edad, String ciudad) {
        this.nombre = nombre;
        this.edad   = edad;
        this.ciudad = ciudad;
    }

    @Override
    public String toString() {
        return "Persona { nombre='" + nombre
                + "', edad=" + edad
                + ", ciudad='" + ciudad + "' }";
    }
}