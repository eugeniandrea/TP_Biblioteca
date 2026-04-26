package service;

import model.*;
import exception.*;
import java.util.*;
import java.time.LocalDate;

public class BibliotecaService {
    private List<Libro> catalogo = new ArrayList<>();
    private Map<String, Estudiante> estudiantes = new HashMap<>();
    private Set<Prestamo> prestamosActivos = new HashSet<>();
    
    public void agregarLibro(Libro l){
        catalogo.add(l);
    }

    public void registrarEstudiante(Estudiante e){
        estudiantes.put(e.getLegajo(), e);
    }

    public void registrarPrestamo(String legajo, String isbn)
        throws EstudianteNoEncontradoException, LibroNoDisponibleException, LimitePrestamosExcedidosException {
            
        // para buscar el estudiante
        Estudiante est = estudiantes.get(legajo);
        if (est == null) {
            throw new EstudianteNoEncontradoException("Legajo no encontrado");
        }

        // para contar los libros
        int contador = 0;
        for (Prestamo p : prestamosActivos) {
            if (p.getEstudiante().getLegajo().equals(legajo)) {
                contador++;
            }
        }

        if (contador >= 3) {
            throw new LimitePrestamosExcedidosException("El estudiante ya tiene 3 libros");
        }

        // para buscar el libro en la lista
        Libro libroEncontrado = null;
        for (Libro l : catalogo) {
            if (l.getIsbn().equals(isbn) && l.isDisponible()) {
                libroEncontrado = l;
                break; 
            }
        }

        if (libroEncontrado == null) {
            throw new LibroNoDisponibleException("Libro no disponible o inexistente");
        }

        libroEncontrado.setDisponible(false);
        prestamosActivos.add(new Prestamo(libroEncontrado, est, LocalDate.now()));
    }

    // MULTA
    public double calcularMulta(int diasRetraso, double valorLibro){
        if (diasRetraso <= 0 || diasRetraso > 30) return 0;
        return (valorLibro * 0.01) + calcularMulta(diasRetraso - 1, valorLibro);
    }
}
