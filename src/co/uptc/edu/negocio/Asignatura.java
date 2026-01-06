package co.uptc.edu.negocio;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
public class Asignatura {
	private String nombre;
    private String codigo;
    private String grupo;
    private String programa;
    private Profesor profesor;
    private ArrayList<Estudiante> estudiantesMatriculados;
    private Map<Estudiante, Double> notas = new HashMap<>();

    public Asignatura(String nombre, String codigo, String grupo, String programa) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.grupo = grupo;
        this.programa = programa;
        this.estudiantesMatriculados = new ArrayList<>();
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getGrupo() { return grupo; }
    public void setGrupo(String grupo) { this.grupo = grupo; }

    public String getPrograma() { return programa; }
    public void setPrograma(String programa) { this.programa = programa; }

    public Profesor getProfesor() { return profesor; }
    public void setProfesor(Profesor profesor) { this.profesor = profesor; }

    public ArrayList<Estudiante> getEstudiantesMatriculados() { return estudiantesMatriculados; }

    public void agregarEstudiante(Estudiante e) {
        if (!estudiantesMatriculados.contains(e)) {
            estudiantesMatriculados.add(e);
        }
    }

    public void mostrarInformacion() {
        System.out.println(" Asignatura: " + nombre + " | Código: " + codigo + " | Grupo: " + grupo + 
                           " | Programa: " + programa);
        if (profesor != null)
            System.out.println(" Profesor: " + profesor.getNombre());
        else
            System.out.println(" Profesor: No asignado");
    }

    public void mostrarEstudiantes() {
        System.out.println("\n Estudiantes matriculados en " + nombre + ":");
        if (estudiantesMatriculados.isEmpty())
            System.out.println(" No hay estudiantes matriculados.");
        else
            for (Estudiante e : estudiantesMatriculados)
                System.out.println("   - " + e.getNombre() + " (" + e.getDocumento() + ")");
    }
    
    public void registrarNota(Estudiante estudiante, double nota) {
        notas.put(estudiante, nota);
    }

    public Double obtenerNota(Estudiante estudiante) {
        return notas.get(estudiante);
    }

    public Map<Estudiante, Double> getNotas() {
        return notas;
    }
	

}
