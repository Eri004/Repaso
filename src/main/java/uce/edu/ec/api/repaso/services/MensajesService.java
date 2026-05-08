package uce.edu.ec.api.repaso.services;

import jakarta.enterprise.context.Dependent;

@Dependent
public class MensajesService {

	public String libroRegistrado(String titulo) {
		return "Libro registrado: " + titulo;
	}

	public String libroListoParaMostrar(String titulo) {
		return "Libro: " + titulo;
	}

	public String libroPrestado(String titulo) {
		return "Libro prestado: " + titulo;
	}

	public String libroNoDisponible(String titulo) {
		return "El libro no esta disponible: " + titulo;
	}

	public String libroDevuelto(String titulo) {
		return "Libro devuelto: " + titulo;
	}

	public String libroNoPrestado(String titulo) {
		return "El libro no estaba prestado: " + titulo;
	}

    public String libroBorrado(String titulo) {
        return "Libro borrado: " + titulo;
    }

}


