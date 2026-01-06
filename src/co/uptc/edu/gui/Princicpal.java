package co.uptc.edu.gui;

import java.util.ArrayList;
import java.util.Scanner;
import co.uptc.edu.negocio.Profesor;
import co.uptc.edu.negocio.Asignatura;
import co.uptc.edu.negocio.Estudiante;
import co.uptc.edu.negocio.Libros;
import co.uptc.edu.negocio.Prestamo;

public class Princicpal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
       System.out.println("URL VIDEO: https://youtu.be/_8bDDJYuS6s");

        ArrayList<Estudiante> estudiantes = new ArrayList<>();
        ArrayList<Profesor> profesores = new ArrayList<>();
        ArrayList<Libros> libros = new ArrayList<>();
        ArrayList<Asignatura> asignaturas = new ArrayList<>();
        ArrayList<Prestamo> prestamos = new ArrayList<>();

        // Credenciales de administrador
        final String usuarioAdmin = "admin";
        final String contrasenaAdmin = "12345";

        boolean salirSistema = false; 

        while (!salirSistema) { 
        	
        	 if (sc.hasNextLine()) {
        		 sc.nextLine();
        	 }
        	 

        	 

        	 System.out.println("Usiario: admin \nContraseña:12345");
        	 
            System.out.println("**************************************");
            System.out.println(" SISTEMA DE GESTIÓN ACADÉMICA - LOGIN ");
            System.out.println("**************************************");

            boolean accesoPermitido = false;
            int intentos = 0;
            String usuarioActual = "";
            String tipoUsuario = "";

            // LOGIN
            while (intentos < 3 && !accesoPermitido) {
                System.out.print("Usuario: ");
                String usuario = sc.nextLine();
                System.out.print("Contraseña: ");
                String contrasena = sc.nextLine();

                // Admin
                if (usuario.equals(usuarioAdmin) && contrasena.equals(contrasenaAdmin)) {
                    accesoPermitido = true;
                    usuarioActual = "Administrador";
                    tipoUsuario = "admin";
                }

                // Buscar en profesores
                for (Profesor p : profesores) {
                    if (p.getUsuario().equals(usuario) && p.getContrasena().equals(contrasena)) {
                        accesoPermitido = true;
                        usuarioActual = p.getNombre();
                        tipoUsuario = "profesor";
                        break;
                    }
                }

                // Buscar en estudiantes
                for (Estudiante e : estudiantes) {
                    if (e.getUsuario().equals(usuario) && e.getContrasena().equals(contrasena)) {
                        accesoPermitido = true;
                        usuarioActual = e.getNombre();
                        tipoUsuario = "estudiante";
                        break;
                    }
                }

                if (!accesoPermitido) {
                    intentos++;
                    System.out.println(" Usuario o contraseña incorrectos. Intento " + intentos + " de 3.\n");
                }
            }

            if (!accesoPermitido) {
                System.out.println(" Acceso denegado. Cerrando el sistema...");
                break; 
            }

            System.out.println("\n Bienvenido, " + usuarioActual + " (" + tipoUsuario + ")\n");

            
            switch (tipoUsuario) {
                case "admin":
                    menuAdmin(sc, estudiantes, profesores, libros, asignaturas);
                    break;
                case "profesor":
                    menuProfesor(sc, profesores, asignaturas);
                    break;
                case "estudiante":
                    menuEstudianteSimple(sc, estudiantes, asignaturas, libros, prestamos);
                    break;
            }

            //Pregunta si desea cerrar todo o volver al login
            System.out.print("\n¿Desea cerrar completamente el sistema? (s/n): ");
            if(sc.hasNextLine()) sc.nextLine();
            String respuesta = sc.nextLine();
            if (respuesta.equalsIgnoreCase("s")) {
                salirSistema = true;
                System.out.println("Sistema cerrado correctamente.");
            } else {
                System.out.println(" Volviendo al inicio de sesión...\n");
            }
        }

        sc.close();
    }

    //MENU ADMIN
    private static void menuAdmin(Scanner sc, ArrayList<Estudiante> estudiantes, ArrayList<Profesor> profesores,
            ArrayList<Libros> libros, ArrayList<Asignatura> asignaturas) {

        int opcionPrincipal;
        do {
            System.out.println("\n===== MENÚ PRINCIPAL (ADMINISTRADOR) =====");
            System.out.println("1. Gestión de Estudiantes");
            System.out.println("2. Gestión de Profesores");
            System.out.println("3. Gestión de Libros");
            System.out.println("4. Gestión de Asignaturas");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            opcionPrincipal = sc.nextInt();
            sc.nextLine();

            switch (opcionPrincipal) {
                case 1:
                    menuEstudiantes(sc, estudiantes);
                    break;
                case 2:
                    menuProfesores(sc, profesores);
                    break;
                case 3:
                    menuLibros(sc, libros);
                    break;
                case 4:
                    menuAsignaturas(sc, asignaturas, profesores, estudiantes);
                    break;
                case 5:
                    System.out.println(" Cerrando sesión del administrador...");
                    break;
                default:
                    System.out.println(" Opción inválida. Intente nuevamente.");
            }
        } while (opcionPrincipal != 5);
    }

    // MENÚ ESTUDIANTE
    private static void menuEstudianteSimple(Scanner sc, ArrayList<Estudiante> estudiantes, ArrayList<Asignatura> asignaturas,  ArrayList<Libros> libros, ArrayList<Prestamo> prestamos) {
        int opcion;
        do {
            System.out.println("\n===== MENÚ PRINCIPAL (ESTUDIANTE) =====");
            System.out.println("1. Mirar notas académicas");
            System.out.println("2. Biblioteca");
            System.out.println("3. Cerrar sesión");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese su documento para ver sus notas: ");
                    int docEst = sc.nextInt();
                    sc.nextLine();

                    boolean tieneNotas = false;
                    for (Asignatura a : asignaturas) {
                        for (Estudiante e : a.getEstudiantesMatriculados()) {
                            if (e.getDocumento() == docEst) {
                                Double nota = a.obtenerNota(e);
                                if (nota != null) {
                                    tieneNotas = true;
                                    String mensaje;
                                    if (nota == 10 || nota == 20)
                                        mensaje = " Reprobó";
                                    else if (nota == 30)
                                        mensaje = " Pasó raspando";
                                    else if (nota == 40 || nota == 50)
                                        mensaje = " Aprobado";
                                    else
                                        mensaje = " Nota no válida";
                                    System.out.println("- " + a.getNombre() + ": " + nota + " → " + mensaje);
                                }
                            }
                        }
                    }
                    if (!tieneNotas)
                        System.out.println("No tiene notas registradas aún.");
                    break;

                case 2:
                	int opcionBiblio;
                    do {
                        System.out.println("\n===== BIBLIOTECA =====");
                        System.out.println("1. Ver libros disponibles");
                        System.out.println("2. Solicitar préstamo");
                        System.out.println("3. Registrar devolución");
                        System.out.println("4. Ver mis préstamos e historial");
                        System.out.println("5. Volver");
                        System.out.print("Seleccione una opción: ");
                        opcionBiblio = sc.nextInt();
                        sc.nextLine();

                        switch (opcionBiblio) {
                            case 1: // Ver libros disponibles
                                System.out.println("\n--- LIBROS DISPONIBLES ---");
                                boolean hayLibros = false;
                                for (Libros l : libros) {
                                    boolean prestado = prestamos.stream()
                                        .anyMatch(p -> p.getLibro().equals(l) && p.estaPendiente());
                                    System.out.println("- " + l.getTitulo() + " (" + (prestado ? "Prestado" : "Disponible") + ")");
                                    hayLibros = true;
                                }
                                if (!hayLibros) System.out.println("No hay libros registrados.");
                                break;

                            case 2: // Solicitar préstamo
                                System.out.print("Ingrese su documento: ");
                                int docEst1 = sc.nextInt();
                                sc.nextLine();

                                Estudiante estudiantePrestamo = null;
                                for (Estudiante e : estudiantes) {
                                    if (e.getDocumento() == docEst1) {
                                        estudiantePrestamo = e;
                                        break;
                                    }
                                }

                                if (estudiantePrestamo == null) {
                                    System.out.println("Estudiante no encontrado.");
                                    break;
                                }

                                System.out.println("\nLibros disponibles:");
                                ArrayList<Libros> disponibles = new ArrayList<>();
                                for (Libros l : libros) {
                                    boolean prestado = prestamos.stream()
                                        .anyMatch(p -> p.getLibro().equals(l) && p.estaPendiente());
                                    if (!prestado) {
                                        System.out.println("- " + l.getCodigoUnico() + " | " + l.getTitulo());
                                        disponibles.add(l);
                                    }
                                }
                                if (disponibles.isEmpty()) {
                                    System.out.println("No hay libros disponibles para préstamo.");
                                    break;
                                }

                                System.out.print("Ingrese el código del libro a prestar: ");
                                double codLibro = sc.nextDouble();
                                sc.nextLine();

                                Libros libroSel = null;
                                for (Libros l : disponibles) {
                                    if (l.getCodigoUnico() == codLibro) {
                                        libroSel = l;
                                        break;
                                    }
                                }

                                if (libroSel == null) {
                                    System.out.println("Libro no encontrado o ya está prestado.");
                                    break;
                                }

                                java.time.LocalDate hoy = java.time.LocalDate.now();
                                java.time.LocalDate fechaDev = hoy.plusDays(7); // préstamo de 7 días
                                prestamos.add(new Prestamo(estudiantePrestamo, libroSel, hoy, fechaDev));
                                System.out.println(" Préstamo registrado. Fecha de devolución: " + fechaDev);
                                break;

                            case 3: // Registrar devolución
                                System.out.print("Ingrese su documento: ");
                                int docDev = sc.nextInt();
                                sc.nextLine();
                                boolean encontrado = false;
                                for (Prestamo p : prestamos) {
                                    if (p.getEstudiante().getDocumento() == docDev && p.estaPendiente()) {
                                        encontrado = true;
                                        p.mostrarInformacion();
                                        System.out.print("Ingrese fecha de entrega real (YYYY-MM-DD): ");
                                        String fechaStr = sc.nextLine();
                                        java.time.LocalDate fechaEnt = java.time.LocalDate.parse(fechaStr);
                                        p.registrarEntrega(fechaEnt);
                                        long multa = p.calcularMulta();
                                        if (multa > 0)
                                            System.out.println(" Entrega con retraso. Multa: $" + multa);
                                        else
                                            System.out.println(" Entrega realizada sin multa.");
                                    }
                                }
                                if (!encontrado) System.out.println("No tiene préstamos pendientes.");
                                break;

                            case 4: // Ver historial del estudiante
                                System.out.print("Ingrese su documento: ");
                                int docHist = sc.nextInt();
                                sc.nextLine();
                                boolean tienePrestamos = false;
                                for (Prestamo p : prestamos) {
                                    if (p.getEstudiante().getDocumento() == docHist) {
                                        p.mostrarInformacion();
                                        tienePrestamos = true;
                                    }
                                }
                                if (!tienePrestamos) System.out.println("No tiene historial de préstamos.");
                                break;

                            case 5:
                                System.out.println("Volviendo al menú del estudiante...");
                                break;

                            default:
                                System.out.println("Opción inválida.");
                        }
                    } while (opcionBiblio != 5);
                    break;

                case 3:
                    System.out.println(" Cerrando sesión del estudiante...");
                    break;

                default:
                    System.out.println(" Opción inválida.");
            }
        } while (opcion != 3);
    }

    //MENÚ PROFESOR
    private static void menuProfesor(Scanner sc, ArrayList<Profesor> profesores, ArrayList<Asignatura> asignaturas) {
        int opcion;
        do {
            System.out.println("\n===== MENÚ PRINCIPAL (PROFESOR) =====");
            System.out.println("1. Ver asignaturas asignadas");
            System.out.println("2. Registrar notas");
            System.out.println("3. Cerrar sesión");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
            case 1:
                System.out.print("Ingrese su documento para ver sus asignaturas: ");
                int docProf = sc.nextInt();
                sc.nextLine();
                boolean tieneAsig = false;
                for (Asignatura a : asignaturas) {
                    if (a.getProfesor() != null && a.getProfesor().getDocumento() == docProf) {
                        a.mostrarInformacion();
                        tieneAsig = true;
                    }
                }
                if (!tieneAsig)
                    System.out.println(" No tiene asignaturas asignadas.");
                break;

            case 2:
                System.out.print("Ingrese su documento: ");
                int docP = sc.nextInt();
                sc.nextLine();

                // Buscar asignaturas del profesor
                ArrayList<Asignatura> misAsignaturas = new ArrayList<>();
                for (Asignatura a : asignaturas) {
                    if (a.getProfesor() != null && a.getProfesor().getDocumento() == docP) {
                        misAsignaturas.add(a);
                    }
                }

                if (misAsignaturas.isEmpty()) {
                    System.out.println(" No tiene asignaturas registradas.");
                    break;
                }

                System.out.println("\nSus asignaturas:");
                for (Asignatura a : misAsignaturas) {
                    System.out.println("- " + a.getNombre() + " (" + a.getCodigo() + ")");
                }

                System.out.print("\nIngrese el código de la asignatura donde desea registrar notas: ");
                String codAsig = sc.nextLine();
                Asignatura seleccionada = null;
                for (Asignatura a : misAsignaturas) {
                    if (a.getCodigo().equals(codAsig)) {
                        seleccionada = a;
                        break;
                    }
                }

                if (seleccionada == null) {
                    System.out.println(" Asignatura no encontrada o no pertenece a usted.");
                    break;
                }

                if (seleccionada.getEstudiantesMatriculados().isEmpty()) {
                    System.out.println("No hay estudiantes matriculados en esta asignatura.");
                    break;
                }

                System.out.println("\nEstudiantes matriculados:");
                for (Estudiante e : seleccionada.getEstudiantesMatriculados()) {
                    Double notaActual = seleccionada.obtenerNota(e);
                    System.out.println("- " + e.getNombre() + " (Documento: " + e.getDocumento() + ")"
                            + (notaActual != null ? " | Nota actual: " + notaActual : ""));
                }

                System.out.print("\nIngrese documento del estudiante para registrar nota: ");
                int docEst = sc.nextInt();
                sc.nextLine();

                Estudiante estSeleccionado = null;
                for (Estudiante e : seleccionada.getEstudiantesMatriculados()) {
                    if (e.getDocumento() == docEst) {
                        estSeleccionado = e;
                        break;
                    }
                }

                if (estSeleccionado == null) {
                    System.out.println(" Estudiante no encontrado en esta asignatura.");
                    break;
                }

                System.out.print("Ingrese la nota del estudiante (10, 20, 30, 40 o 50): ");
                double nota = sc.nextDouble();
                sc.nextLine();

                seleccionada.registrarNota(estSeleccionado, nota);

                // Mostrar mensaje según nota
                String mensaje;
                if (nota == 10 || nota == 20) {
                    mensaje = " Reprobó";
                } else if (nota == 30) {
                    mensaje = " Pasó raspando";
                } else if (nota == 40 || nota == 50) {
                    mensaje = " Aprobado";
                } else {
                    mensaje = " Nota fuera del rango esperado (10-50).";
                }

                System.out.println(" Nota registrada correctamente: " + nota + " → " + mensaje);
                break;

            case 3:
                System.out.println("Cerrando sesión del profesor...");
                break;

            default:
                System.out.println(" Opción inválida. Intente nuevamente.");
        }
    } while (opcion != 3);
}


    //MENÚS ORIGINALES 
  

    private static void menuEstudiantes(Scanner sc, ArrayList<Estudiante> estudiantes) {
        int opcion;
        do {
            System.out.println("\n--- MENÚ DE ESTUDIANTES ---");
            System.out.println("1. Crear Estudiante");
            System.out.println("2. Consultar Estudiantes");
            System.out.println("3. Actualizar Estudiante");
            System.out.println("4. Eliminar Estudiante");
            System.out.println("5. Volver al menú principal");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese nombre: ");
                    String nombreEst = sc.nextLine();
                    System.out.print("Ingrese documento: ");
                    int docEst = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Ingrese correo: ");
                    String correoEst = sc.nextLine();
                    System.out.print("Ingrese número de celular: ");
                    String celEst = sc.nextLine();
                    Estudiante nuevoEst = new Estudiante(nombreEst, docEst, correoEst, celEst);
                    estudiantes.add(nuevoEst);
                    System.out.println(" Estudiante creado con éxito.");
                    System.out.println(" Usuario: " + nuevoEst.getUsuario() + " | Contraseña: " + nuevoEst.getContrasena());
                    break;
                case 2:
                    if (estudiantes.isEmpty())
                        System.out.println("No hay estudiantes registrados.");
                    else
                        for (Estudiante e : estudiantes)
                            e.MostrarInformacion();
                    break;
                case 3:
                    System.out.print("Ingrese documento del estudiante a actualizar: ");
                    int docBuscar = sc.nextInt();
                    sc.nextLine();
                    boolean encontrado = false;
                    for (Estudiante e : estudiantes) {
                        if (e.getDocumento() == docBuscar) {
                            System.out.print("Nuevo nombre: ");
                            e.setNombre(sc.nextLine());
                            System.out.print("Nuevo correo: ");
                            e.setCorreo(sc.nextLine());
                            System.out.print("Nuevo celular: ");
                            e.setNumeroCel(sc.nextLine());
                            System.out.println("Estudiante actualizado.");
                            encontrado = true;
                            break;
                        }
                    }
                    if (!encontrado)
                        System.out.println("Estudiante no encontrado.");
                    break;
                case 4:
                    System.out.print("Ingrese documento del estudiante a eliminar: ");
                    int docEliminar = sc.nextInt();
                    boolean eliminado = estudiantes.removeIf(e -> e.getDocumento() == docEliminar);
                    if (eliminado)
                        System.out.println("Estudiante eliminado.");
                    else
                        System.out.println("No se encontró el estudiante.");
                    break;
                case 5:
                    System.out.println("Volviendo al menú principal...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 5);
    }

    private static void menuProfesores(Scanner sc, ArrayList<Profesor> profesores) {
        int opcion;
        do {
            System.out.println("\n--- MENÚ DE PROFESORES ---");
            System.out.println("1. Crear Profesor");
            System.out.println("2. Consultar Profesores");
            System.out.println("3. Actualizar Profesor");
            System.out.println("4. Eliminar Profesor");
            System.out.println("5. Volver al menú principal");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese nombre: ");
                    String nombreProf = sc.nextLine();
                    System.out.print("Ingrese documento: ");
                    int docProf = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Ingrese correo: ");
                    String correoProf = sc.nextLine();
                    System.out.print("Ingrese número de celular: ");
                    String celProf = sc.nextLine();
                    Profesor nuevoProf = new Profesor(nombreProf, docProf, correoProf, celProf);
                    profesores.add(nuevoProf);
                    System.out.println("✅ Profesor creado con éxito.");
                    System.out.println("🔐 Usuario: " + nuevoProf.getUsuario() + " | Contraseña: " + nuevoProf.getContrasena());
                    break;
                case 2:
                    if (profesores.isEmpty())
                        System.out.println("No hay profesores registrados.");
                    else
                        for (Profesor p : profesores)
                            p.MostrarInformacion();
                    break;
                case 3:
                    System.out.print("Ingrese documento del profesor a actualizar: ");
                    int docBuscar = sc.nextInt();
                    sc.nextLine();
                    boolean encontrado = false;
                    for (Profesor p : profesores) {
                        if (p.getDocumento() == docBuscar) {
                            System.out.print("Nuevo nombre: ");
                            p.setNombre(sc.nextLine());
                            System.out.print("Nuevo correo: ");
                            p.setCorreo(sc.nextLine());
                            System.out.print("Nuevo celular: ");
                            p.setNumeroCel(sc.nextLine());
                            System.out.println("Profesor actualizado.");
                            encontrado = true;
                            break;
                        }
                    }
                    if (!encontrado)
                        System.out.println("Profesor no encontrado.");
                    break;
                case 4:
                    System.out.print("Ingrese documento del profesor a eliminar: ");
                    int docEliminar = sc.nextInt();
                    boolean eliminado = profesores.removeIf(p -> p.getDocumento() == docEliminar);
                    if (eliminado)
                        System.out.println("Profesor eliminado.");
                    else
                        System.out.println("No se encontró el profesor.");
                    break;
                case 5:
                    System.out.println("Volviendo al menú principal...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 5);
    }

    // Menús de libros
    private static void menuLibros(Scanner sc, ArrayList<Libros> libros) {
    	int opcion;
		do {
			System.out.println("\n--- MENÚ DE LIBROS ---");
			System.out.println("1. Registrar Libro");
			System.out.println("2. Consultar Libros");
			System.out.println("3. Actualizar Libro");
			System.out.println("4. Eliminar Libro");
			System.out.println("5. Volver al menú principal");
			System.out.print("Seleccione una opción: ");
			opcion = sc.nextInt();
			sc.nextLine();

			switch (opcion) {
			case 1:
				System.out.print("Ingrese título del libro: ");
				String titulo = sc.nextLine();
				System.out.print("Ingrese autor: ");
				String autor = sc.nextLine();
				System.out.print("Ingrese año de publicación: ");
				int anio = sc.nextInt();
				System.out.print("Ingrese código único: ");
				double codigo = sc.nextDouble();
				sc.nextLine();
				libros.add(new Libros(titulo, autor, anio, codigo));
				System.out.println("Libro registrado con éxito.");
				break;

			case 2:
				System.out.println("\n--- Lista de Libros ---");
				if (libros.isEmpty())
					System.out.println("No hay libros registrados.");
				else
					for (Libros l : libros)
						l.MostrarInformacion();
				break;

			case 3:
				System.out.print("Ingrese código del libro a actualizar: ");
				double codBuscar = sc.nextDouble();
				sc.nextLine();
				boolean encontrado = false;
				for (Libros l : libros) {
					if (l.getCodigoUnico() == codBuscar) {
						System.out.print("Nuevo título: ");
						l.setTitulo(sc.nextLine());
						System.out.print("Nuevo autor: ");
						l.setAutor(sc.nextLine());
						System.out.print("Nuevo año de publicación: ");
						l.setAnioPublicado(sc.nextInt());
						sc.nextLine();
						System.out.println("Libro actualizado.");
						encontrado = true;
						break;
					}
				}
				if (!encontrado)
					System.out.println("Libro no encontrado.");
				break;

			case 4:
				System.out.print("Ingrese código del libro a eliminar: ");
				double codEliminar = sc.nextDouble();
				boolean eliminado = libros.removeIf(l -> l.getCodigoUnico() == codEliminar);
				if (eliminado)
					System.out.println("Libro eliminado.");
				else
					System.out.println("No se encontró el libro.");
				break;

			case 5:
				System.out.println("Volviendo al menú principal...");
				break;

			default:
				System.out.println("Opción inválida.");
			}
		} while (opcion != 5);
    }

    private static void menuAsignaturas(Scanner sc, ArrayList<Asignatura> asignaturas,
            ArrayList<Profesor> profesores, ArrayList<Estudiante> estudiantes) {
    	int opcion;
		do {
			System.out.println("\n--- MENÚ DE ASIGNATURAS ---");
			System.out.println("1. Crear Asignatura");
			System.out.println("2. Asignar Profesor a Asignatura");
			System.out.println("3. Matricular Estudiante en Asignatura");
			System.out.println("4. Consultar Estudiantes por Asignatura");
			System.out.println("5. Consultar Asignaturas de un Estudiante");
			System.out.println("6. Volver al menú principal");
			System.out.print("Seleccione una opción: ");
			opcion = sc.nextInt();
			sc.nextLine();

			switch (opcion) {
			case 1: // Crear asignatura
				System.out.print("Nombre: ");
				String nombre = sc.nextLine();
				System.out.print("Código: ");
				String codigo = sc.nextLine();
				System.out.print("Grupo: ");
				String grupo = sc.nextLine();
				System.out.print("Programa académico: ");
				String programa = sc.nextLine();
				asignaturas.add(new Asignatura(nombre, codigo, grupo, programa));
				System.out.println(" Asignatura creada con éxito.");
				break;

			case 2: // Asignar profesor
				if (asignaturas.isEmpty() || profesores.isEmpty()) {
					System.out.println(" No hay asignaturas o profesores registrados.");
					break;
				}
				System.out.print("Ingrese código de la asignatura: ");
				String codBuscar = sc.nextLine();
				Asignatura asigEncontrada = null;
				for (Asignatura a : asignaturas) {
					if (a.getCodigo().equals(codBuscar)) {
						asigEncontrada = a;
						break;
					}
				}
				if (asigEncontrada == null) {
					System.out.println(" Asignatura no encontrada.");
					break;
				}
				System.out.println("Profesores disponibles:");
				for (Profesor p : profesores)
					System.out.println("- " + p.getNombre() + " (" + p.getDocumento() + ")");
				System.out.print("Ingrese documento del profesor: ");
				int docProf = sc.nextInt();
				sc.nextLine();
				Profesor profEncontrado = null;
				for (Profesor p : profesores) {
					if (p.getDocumento() == docProf) {
						profEncontrado = p;
						break;
					}
				}
				if (profEncontrado != null) {
					asigEncontrada.setProfesor(profEncontrado);
					System.out.println(" Profesor asignado correctamente.");
				} else {
					System.out.println(" Profesor no encontrado.");
				}
				break;

			case 3: // Matricular estudiante
				if (asignaturas.isEmpty() || estudiantes.isEmpty()) {
					System.out.println(" No hay asignaturas o estudiantes registrados.");
					break;
				}
				System.out.print("Ingrese código de la asignatura: ");
				String codMat = sc.nextLine();
				Asignatura asigMat = null;
				for (Asignatura a : asignaturas) {
					if (a.getCodigo().equals(codMat)) {
						asigMat = a;
						break;
					}
				}
				if (asigMat == null) {
					System.out.println(" Asignatura no encontrada.");
					break;
				}
				System.out.print("Ingrese documento del estudiante: ");
				int docEst = sc.nextInt();
				sc.nextLine();
				Estudiante estEncontrado = null;
				for (Estudiante e : estudiantes) {
					if (e.getDocumento() == docEst) {
						estEncontrado = e;
						break;
					}
				}
				if (estEncontrado != null) {
					asigMat.agregarEstudiante(estEncontrado);
					System.out.println(" Estudiante matriculado correctamente.");
				} else {
					System.out.println(" Estudiante no encontrado.");
				}
				break;

			case 4: // Consultar estudiantes por asignatura
				System.out.print("Ingrese código de la asignatura: ");
				String codConsulta = sc.nextLine();
				Asignatura asigConsulta = null;
				for (Asignatura a : asignaturas) {
					if (a.getCodigo().equals(codConsulta)) {
						asigConsulta = a;
						break;
					}
				}
				if (asigConsulta != null) {
					asigConsulta.mostrarEstudiantes();
				} else {
					System.out.println(" Asignatura no encontrada.");
				}
				break;

			case 5: // Consultar asignaturas de un estudiante
				System.out.print("Ingrese documento del estudiante: ");
				int docBuscado = sc.nextInt();
				sc.nextLine();
				boolean encontrado = false;
				for (Asignatura a : asignaturas) {
					for (Estudiante e : a.getEstudiantesMatriculados()) {
						if (e.getDocumento() == docBuscado) {
							if (!encontrado) {
								System.out.println("\n Asignaturas del estudiante:");
								encontrado = true;
							}
							a.mostrarInformacion();
						}
					}
				}
				if (!encontrado)
					System.out.println(" El estudiante no está matriculado en ninguna asignatura.");
				break;

			case 6:
				System.out.println("Volviendo al menú principal...");
				break;

			default:
				System.out.println("Opción inválida.");
			}
		} while (opcion != 6);
	}

        
    }
