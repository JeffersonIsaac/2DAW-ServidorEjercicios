package modelo.entidad;

import jakarta.persistence.*;

@Entity
@Table(name= "videojuegos")
public class Videojuego {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 80)
    private String nombre;

    private int nota;
    private double precio;

    public Videojuego() {
    }
    public Videojuego(String nombre, int nota, double precio) {

        this.nombre = nombre;
        this.nota = nota;
        this.precio = precio;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNota() {
        return nota;
    }

    public void setNota(int nota) {
        this.nota = nota;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
    @Override
    public String toString(){
        return " Videojuego { id = " + id +", nombre = " + nombre
                + ", nota = " + nota + ", precio = " + precio + " }";
    }
}

