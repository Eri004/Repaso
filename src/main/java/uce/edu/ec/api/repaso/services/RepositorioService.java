package uce.edu.ec.api.repaso.services;

import java.util.ArrayList;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import uce.edu.ec.api.repaso.modelo.Libro;

@ApplicationScoped
public class RepositorioService {
    
    List <Libro> libros = new ArrayList<>();

     {
        libros.add(new Libro(1, "Miguel de Cervantes"));
        libros.add(new Libro(2, "Cien Años de Soledad"));
        libros.add(new Libro(3, "La Sombra del Viento"));
    }

    @Inject
    MensajesService mensajesService;
    
    public void registrarLibro(Libro libro) {
        // Lógica para registrar un libro
        libros.add(libro);
        System.out.println(mensajesService.libroRegistrado(libro.getTitulo()));
    }

    public void listarLibros() {
        // Lógica para obtener la lista de libros
        libros.forEach(libro -> System.out.println(mensajesService.libroListoParaMostrar(libro.getTitulo())));
    }

    public void borrarLibro(String titulo) {
        // Lógica para borrar un libro
        libros.removeIf(libro -> libro.getTitulo().equals(titulo));
        System.out.println(mensajesService.libroBorrado(titulo));
    }

    public Libro buscarLibro(String titulo) {
        // Lógica para buscar un libro por título
        return libros.stream()
                .filter(libro -> libro.getTitulo().equals(titulo))
                .findFirst()
                .orElse(null);
    }

}
