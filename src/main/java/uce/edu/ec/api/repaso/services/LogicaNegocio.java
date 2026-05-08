package uce.edu.ec.api.repaso.services;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import uce.edu.ec.api.repaso.modelo.Libro;

@ApplicationScoped
public class LogicaNegocio {

    @Inject
    RepositorioService repositorioService;

    @Inject
    PrestamoService prestamoService;

    public void registrarLibro(Libro libro) {
        repositorioService.registrarLibro(libro);
    }

    public void listarLibros() {
        repositorioService.listarLibros();
    }

    public void borrarLibro(String titulo) {
        repositorioService.borrarLibro(titulo);
    }

    public Libro buscarLibro(String titulo) {
        return repositorioService.buscarLibro(titulo);
    }

    public void prestarLibro(Libro libro) {
        prestamoService.prestarLibro(libro);
    }

    public void devolverLibro(Libro libro) {
        prestamoService.devolverLibro(libro);
    }

}
