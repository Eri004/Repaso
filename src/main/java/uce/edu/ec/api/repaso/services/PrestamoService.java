package uce.edu.ec.api.repaso.services;

import java.util.ArrayList;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import uce.edu.ec.api.repaso.interceptor.Auditoria;
import uce.edu.ec.api.repaso.modelo.Libro;

@ApplicationScoped
public class PrestamoService {
    List<Libro>  PRESTADOS = new ArrayList<>();

    @Inject
    MensajesService mensajesService;

    @Inject
    RepositorioService repositorioService;

    @Auditoria
    public void prestarLibro(Libro libro) {
        // Lógica para prestar un libro
        if (libro.isDisponible() && repositorioService.buscarLibro(libro.getTitulo()) != null) {
            libro.setDisponible(false);
            PRESTADOS.add(libro);
            System.out.println(mensajesService.libroPrestado(libro.getTitulo()));
        } else {
            System.out.println(mensajesService.libroNoDisponible(libro.getTitulo()));
        }
    }

    @Auditoria
    public void devolverLibro(Libro libro) {
        // Lógica para devolver un libro
        if (PRESTADOS.remove(libro)) {
            libro.setDisponible(true);
            System.out.println(mensajesService.libroDevuelto(libro.getTitulo()));
        } else {
            System.out.println(mensajesService.libroNoPrestado(libro.getTitulo()));
        }
    }
}
