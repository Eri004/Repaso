package uce.edu.ec.api.repaso.modelo;

public class Libro {
    int id;
    String titulo;
    boolean disponible;

    public Libro(int id, String titulo) {
        this.id = id;
        this.titulo = titulo;
        this.disponible = true;
    
    }

    public void setId(int id) {
        this.id = id;
    }
    public int getId() {
        return id;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public boolean isDisponible() {
        return disponible;
    }

}
