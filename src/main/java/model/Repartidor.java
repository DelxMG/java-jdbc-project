package model;

/**
 * Entidad Repartidor.
 * Representa a un repartidor y su zona de reparto.
 */
public class Repartidor {

    private int id;              // PK
    private String nombre;
    private String email;
    private String telefono;
    private String zona;

    public Repartidor() {}

    public Repartidor(int id, String nombre, String email, String telefono, String zona) {
        this.id = id; this.nombre = nombre; this.email = email;
        this.telefono = telefono; this.zona = zona;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getZonaReparto() { return zona; }
    public void setZonaReparto(String zona) { this.zona = zona; }

    @Override public String toString() {
        return "Repartidor{id=%d, nombre='%s', email='%s', tel='%s', zona='%s'}"
                .formatted(id, nombre, email, telefono, zona);
    }
}