package uce.edu.ec.api.repaso.interceptor;

import jakarta.inject.Singleton;

@Singleton
public class ContadorGlobal {

    private int contadorPrestamos = 0;
    private int contadorDevoluciones = 0;

    public void incrementarPrestamos() {
        contadorPrestamos++;
    }

    public void incrementarDevoluciones() {
        contadorDevoluciones++;
    }

    public int getContadorPrestamos() {
        return contadorPrestamos;
    }

    public int getContadorDevoluciones() {
        return contadorDevoluciones;
    }
}
