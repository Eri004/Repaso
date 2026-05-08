package uce.edu.ec.api.repaso;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import uce.edu.ec.api.repaso.interceptor.ContadorGlobal;
import uce.edu.ec.api.repaso.modelo.Libro;
import uce.edu.ec.api.repaso.services.LogicaNegocio;

@QuarkusMain
public class Main {
    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {
       
        @Inject
        LogicaNegocio logicaNegocio;

        @Inject
        ContadorGlobal contadorGlobal;

        @Override
        public int run(String... args) throws Exception {
            System.out.println("=== DEMO BIBLIOTECA ===");

            Libro libro1 = new Libro(4, "Noches Blancas");
            Libro cervantes = logicaNegocio.buscarLibro("Miguel de Cervantes");

            logicaNegocio.registrarLibro(libro1);
            logicaNegocio.listarLibros();

            Libro encontrado = logicaNegocio.buscarLibro("Noches Blancas");
            System.out.println(encontrado != null ? "Encontrado: " + encontrado.getTitulo() : "No encontrado");

                logicaNegocio.prestarLibro(cervantes);
                logicaNegocio.devolverLibro(cervantes);
            
            System.out.println("\n Intentar prestar libro no disponible");
            logicaNegocio.prestarLibro(libro1);
            logicaNegocio.prestarLibro(libro1);

            logicaNegocio.borrarLibro("Noches Blancas");

            System.out.println("\nContadores de auditoria");
            System.out.println("Prestamos auditados: " + contadorGlobal.getContadorPrestamos());
            System.out.println("Devoluciones auditadas: " + contadorGlobal.getContadorDevoluciones());

            return 0;
        }
    } 
}
