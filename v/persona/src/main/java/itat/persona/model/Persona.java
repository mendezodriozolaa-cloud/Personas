package itat.persona.model;

public class Persona {
    
    private Integer id; // <-- El ID que Thymeleaf estaba buscando
    private String nombre;
    private String apellido;
    private int edad;

    // Constructor vacío necesario para Spring Boot
    public Persona() {
    }

    // Constructor completo (ideal para cuando ya tienes el ID)
    public Persona(Integer id, String nombre, String apellido, int edad) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
    }

    // Constructor sin ID (útil para cuando creas una persona nueva)
    public Persona(String nombre, String apellido, int edad) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
    }

    // --- Getters y Setters ---
    
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
}
