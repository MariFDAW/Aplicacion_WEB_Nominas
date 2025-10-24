package empresa.model.entidad;

public class Persona {
    public String nombre;
    public String dni;
    public char sexo;

    //Para poder acceder a la información en los archivos jsp es necesario los getters
    public String getNombre() {
        return nombre;
    }

    public char getSexo() {
        return sexo;
    }

    public String getDni() {
        return dni;
    }

    public Persona(String nombre, String dni, char sexo) {
        this.nombre = nombre;
        this.dni = dni;
        this.sexo = sexo;
    }

    public Persona(String nombre, char sexo) {
        this.nombre = nombre;
        this.sexo = sexo;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public void imprime() {
        System.out.println(nombre);
        System.out.println(dni);
    }
}
