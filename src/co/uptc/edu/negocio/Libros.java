package co.uptc.edu.negocio;

public class Libros {
	private String titulo;
	private String autor;
	private int anioPublicado;
	public String getTitulo() {
		return titulo;
	}
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	public String getAutor() {
		return autor;
	}
	public void setAutor(String autor) {
		this.autor = autor;
	}
	public int getAnioPublicado() {
		return anioPublicado;
	}
	public void setAnioPublicado(int anioPublicado) {
		this.anioPublicado = anioPublicado;
	}
	public double getCodigoUnico() {
		return codigoUnico;
	}
	public void setCodigoUnico(double codigoUnico) {
		this.codigoUnico = codigoUnico;
	}
	private double codigoUnico;
	
	public Libros(String titulo, String autor, int anioPublicacion, double codigoUnico) {
        this.titulo = titulo;
        this.autor = autor;
        this.anioPublicado = anioPublicacion;
        this.codigoUnico = codigoUnico;
	}
	
	public void MostrarInformacion() {
		System.out.println("Titulo: "+ titulo + " ,Autor:" + autor+ " ,Año publicado:" + anioPublicado + " ,Codigo Unico:" + codigoUnico);
	}


}
