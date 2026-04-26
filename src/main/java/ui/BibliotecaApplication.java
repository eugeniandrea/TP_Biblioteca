package ui;

/* La biblioteca de la facultad necesita modernizar su sistema de
préstamos. Se requiere una aplicación de consola que permita
gestionar libros, estudiantes y préstamos aplicando buenas prácticas
de POO y manejo de errores. */

// ui = interfaz de usuario.

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import model.*;
import service.BibliotecaService;
import exception.*;

@SpringBootApplication
public class BibliotecaApplication {

	public static void main(String[] args) {
		
		BibliotecaService service = new BibliotecaService();

		// cargar datos
		service.agregarLibro(new Libro("101", "Fisica universitaria", "Autor A", 2023));
		service.agregarLibro(new Libro("102", "Analisis Matematico", "Autor B", 2024));
		service.registrarEstudiante(new Estudiante("A1", "Andrea", "Sistemas", "mail@unlar.edu.ar"));
		
		// probar registrar prestamo con captura de error:
		try{
			service.registrarPrestamo("A1", "101");
			System.out.println("Prestamo registrado con exito.");	
		} catch(Exception e){
			System.out.println("Error: " + e.getMessage());
		}

		// probar la multa recursiva
		double multa = service.calcularMulta(15, 5000);
		System.out.println("Multa por 15 días de retraso: $" + multa);

	}

}
