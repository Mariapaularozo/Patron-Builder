public class Builder {
    private String nombre;
    private int    edad = 0;
    private String ciudad = "Sin ciudad";

    public Builder(String nombre) {
        this.nombre = nombre;
    }

    public Builder edad(int edad) {
        this.edad = edad;
        return this;
    }

    public Builder ciudad(String ciudad) {
        this.ciudad = ciudad;
        return this;
    }

    public Persona build() {
        return new Persona(nombre, edad, ciudad );
    }
}
