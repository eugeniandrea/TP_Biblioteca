package model;

public class Libro {
    private String isbn;
    private String titulo;
    private String autor;
    private int anio;
    private boolean disponible;

    // Constructor.
    public Libro(){
    }

    public Libro(String isbn, String titulo, String autor, int anio){
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.anio = anio;
        this.disponible = true;
    }

    // Getter y Setters.
    public String getIsbn(){return isbn;}
    public String getTitulo(){return titulo;}
    public boolean isDisponible(){return disponible;}
    public void setDisponible(boolean disponible){this.disponible = disponible;}

    @Override
    public String toString(){
        return "Libro: " + titulo + " (ISBN: " +  isbn + ")";
    }

}
