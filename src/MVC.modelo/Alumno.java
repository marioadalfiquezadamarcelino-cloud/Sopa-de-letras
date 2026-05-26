
package mvc.modelo;

public class Alumno {
    private int id;
    private String nombre;
    private String email;

    public Alumno(String nombre, String email) {
        this.nombre = nombre;
        this.email = email;
    }

    public Alumno(int id, String nombre, String email) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEmail() { return email; }
}