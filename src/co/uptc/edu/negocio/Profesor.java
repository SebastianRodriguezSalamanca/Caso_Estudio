package co.uptc.edu.negocio;

public class Profesor {
    private String nombre;
    private int documento;
    private String correo;
    private String numeroCel;
    private String usuario;
    private String contrasena;

    public Profesor(String nombre, int documento, String correo, String numeroCel) {
        this.nombre = nombre;
        this.documento = documento;
        this.correo = correo;
        this.numeroCel = numeroCel;
        this.usuario = "prof" + documento;
        this.contrasena = generarContrasena();
    }

    private String generarContrasena() {
        int random = (int) (Math.random() * 9000) + 1000;
        return String.valueOf(random);
    }

    
    

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getDocumento() { return documento; }
    public void setDocumento(int documento) { this.documento = documento; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getNumeroCel() { return numeroCel; }
    public void setNumeroCel(String numeroCel) { this.numeroCel = numeroCel; }

    public String getUsuario() { return usuario; }
    public String getContrasena() { return contrasena; }



	public void MostrarInformacion() {
		System.out.println("Nombre Profesor:" + nombre + " ,Documento: " + documento +  " ,Correo: " +  correo + " ,Numero De Celular:" + numeroCel + "Usuario: "+ usuario + " Contraseña:" + contrasena ) ;  
	}


}

