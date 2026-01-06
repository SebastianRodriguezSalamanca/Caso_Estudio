package co.uptc.edu.negocio;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Prestamo {
	private Estudiante estudiante;
    private Libros libro;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;
    private LocalDate fechaEntregaReal;

    public Prestamo(Estudiante estudiante, Libros libro, LocalDate fechaPrestamo, LocalDate fechaDevolucion) {
        this.estudiante = estudiante;
        this.libro = libro;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = fechaDevolucion;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public Libros getLibro() {
        return libro;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public LocalDate getFechaEntregaReal() {
        return fechaEntregaReal;
    }

    public void registrarEntrega(LocalDate fechaEntrega) {
        this.fechaEntregaReal = fechaEntrega;
    }

    // Calcular multa (1000 por día de retraso)
    public long calcularMulta() {
        if (fechaEntregaReal == null) return 0;
        long diasRetraso = ChronoUnit.DAYS.between(fechaDevolucion, fechaEntregaReal);
        return diasRetraso > 0 ? diasRetraso * 1000 : 0;
    }

    public boolean estaPendiente() {
        return fechaEntregaReal == null;
    }

    public void mostrarInformacion() {
        System.out.println("Libro: " + libro.getTitulo() + 
                           " | Estudiante: " + estudiante.getNombre() +
                           " | Prestado: " + fechaPrestamo + 
                           " | Devolver antes de: " + fechaDevolucion +
                           (fechaEntregaReal != null ? " | Entregado: " + fechaEntregaReal : " | Pendiente"));
    }
}


