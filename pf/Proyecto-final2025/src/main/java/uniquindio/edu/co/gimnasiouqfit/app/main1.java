package uniquindio.edu.co.gimnasiouqfit.app;

import uniquindio.edu.co.gimnasiouqfit.model.*;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class main1 {

    // Listas globales para que todos los menús compartan datos
    private static final List<Clases> clasesGlobal = new ArrayList<>();
    private static final List<Entrenador> entrenadoresGlobal = new ArrayList<>();
    private static final List<Usuario> usuariosGlobal = new ArrayList<>();
    private static final List<Administrador> administradoresGlobal = new ArrayList<>();
    private static final List<Recepcionista> recepcionistasGlobal = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcionPrincipal;
        do {
            System.out.println("\n===== 🏋️ GIMNASIO UQ FIT =====");
            System.out.println("1. Registrar trabajador");
            System.out.println("2. Crear clase");
            System.out.println("3. Reservar clase");

            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            opcionPrincipal = leerEntero(sc);

            switch (opcionPrincipal) {
                case 1 -> registrarTrabajador(sc);
                case 2 -> crearClase(sc);
                case 3 -> reservarClase(sc);

                case 4 -> System.out.println("Cerrando sistema... ¡Hasta luego!");
                default -> System.out.println(" Opción inválida. Intente nuevamente.");
            }
        } while (opcionPrincipal != 4);
    }

    // =================== REGISTRO DE TRABAJADOR ===================
    private static void registrarTrabajador(Scanner sc) {
        System.out.println("\n=== 🧾 REGISTRO DE TRABAJADOR ===");
        System.out.println("1. Administrador");
        System.out.println("2. Recepcionista");
        System.out.print("Seleccione el tipo de trabajador: ");
        int tipo = leerEntero(sc);

        switch (tipo) {
            case 1 -> {
                System.out.println("\n--- Registro de Administrador ---");
                System.out.print("Nombre: ");
                String nombre = sc.nextLine();

                System.out.print("Identificación: ");
                String id = sc.nextLine();

                System.out.print("Edad: ");
                int edad = leerEntero(sc);

                System.out.print("Teléfono: ");
                String telefono = sc.nextLine();

                System.out.print("Sueldo: ");
                double sueldo = leerDouble(sc);

                System.out.print("Correo: ");
                String correo = sc.nextLine();

                System.out.print("Contraseña: ");
                String contrasena = sc.nextLine();

                List<Entrenador> listEntrenadores = new ArrayList<>();
                List<Clases> listClases = new ArrayList<>();
                List<Usuario> listUsuarios = new ArrayList<>();

                Administrador admin = new Administrador(nombre, id, telefono, sueldo, correo, contrasena, listEntrenadores, listClases, listUsuarios);
                administradoresGlobal.add(admin);
                System.out.println(" Administrador registrado correctamente.");
                menuAdministrador(sc, admin);
            }
            case 2 -> {
                System.out.println("\n--- Registro de Recepcionista ---");
                System.out.print("Nombre: ");
                String nombre = sc.nextLine();

                System.out.print("Identificación: ");
                String id = sc.nextLine();

                System.out.print("Edad: ");
                int edad = leerEntero(sc);

                System.out.print("Teléfono: ");
                String telefono = sc.nextLine();

                System.out.print("Sueldo: ");
                double sueldo = leerDouble(sc);

                List<Clases> listClases = new ArrayList<>();
                List<Usuario> listUsuarios = new ArrayList<>();

                Recepcionista recep = new Recepcionista(nombre, id, telefono, sueldo, listUsuarios, listClases);
                recepcionistasGlobal.add(recep);
                System.out.println(" Recepcionista registrado correctamente.");
                menuRecepcionista(sc, recep);
            }
            default -> System.out.println(" Opción inválida.");
        }
    }

    // =================== MENÚ ADMINISTRADOR ===================
    private static void menuAdministrador(Scanner sc, Administrador admin) {
        int opcion;
        do {
            System.out.println("\n===  MENÚ ADMINISTRADOR ===");
            System.out.println("1. Registrar entrenador");
            System.out.println("2. Modificar entrenador ");
            System.out.println("3. Eliminar entrenador");
            System.out.println("4. Asignar entrenador a clase");
            System.out.println("5. Login");
            System.out.println("6. Obtener total asistencias ");

            System.out.println("8. Clases más populares (método admin)");
            System.out.println("9. Volver al menú principal");
            System.out.print("Seleccione una opción: ");
            opcion = leerEntero(sc);

            switch (opcion) {
                case 1 -> {
                    System.out.println("\n--- Registro de Entrenador ---");
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("Identificación: ");
                    String id = sc.nextLine();

                    System.out.print("Teléfono: ");
                    String telefono = sc.nextLine();

                    System.out.print("Sueldo: ");
                    double sueldo = leerDouble(sc);

                    System.out.print("Especialidad: ");
                    String especialidad = sc.nextLine();

                    Entrenador entrenador = new Entrenador(nombre, id, telefono, sueldo, especialidad);
                    admin.registrarEntrenador(entrenador);
                    entrenadoresGlobal.add(entrenador);
                    System.out.println(" Entrenador registrado exitosamente.");
                }
                case 2 -> {
                    System.out.println("\n--- Modificar Entrenador ---");
                    System.out.print("Ingrese la identificación del entrenador a modificar: ");
                    String id = sc.nextLine();
                    System.out.print("Ingrese el nuevo número de teléfono: ");
                    String nuevoTelefono = sc.nextLine();

                    admin.modificarEntrenador(nuevoTelefono, id);
                    // actualizar en lista global si existe
                    for (Entrenador e : entrenadoresGlobal) {
                        if (e.getId().equalsIgnoreCase(id)) {
                            e.setTelefono(nuevoTelefono);
                            break;
                        }
                    }
                    System.out.println(" Teléfono del entrenador actualizado correctamente.");
                }
                case 3 -> {
                    System.out.println("\n--- Eliminar Entrenador ---");
                    System.out.print("Ingrese la identificación del entrenador a eliminar: ");
                    String idEliminar = sc.nextLine();

                    admin.eliminarEntrenador(idEliminar);
                    entrenadoresGlobal.removeIf(e -> e.getId().equalsIgnoreCase(idEliminar));
                    System.out.println("Entrenador eliminado correctamente (si existía).");
                }
                case 4 -> {
                    System.out.println("\n--- Asignar Entrenador a Clase ---");
                    if (clasesGlobal.isEmpty()) {
                        System.out.println(" No hay clases registradas.");
                        break;
                    }
                    System.out.print("Ingrese el nombre de la clase a asignar: ");
                    String nombreClase = sc.nextLine();
                    Clases claseEncontrada = null;
                    for (Clases c : clasesGlobal) {
                        if (c.getNombre().equalsIgnoreCase(nombreClase)) {
                            claseEncontrada = c;
                            break;
                        }
                    }
                    if (claseEncontrada == null) {
                        System.out.println(" No se encontró una clase con ese nombre.");
                        break;
                    }
                    if (entrenadoresGlobal.isEmpty()) {
                        System.out.println(" No hay entrenadores disponibles.");
                        break;
                    }

                    System.out.println("Entrenadores disponibles:");
                    for (Entrenador e : entrenadoresGlobal) {
                        System.out.printf("- %s (ID: %s)%n", e.getNombre(), e.getId());
                    }
                    System.out.print("Ingrese la identificación del entrenador: ");
                    String idEntrenador = sc.nextLine();
                    Entrenador ent = null;
                    for (Entrenador e : entrenadoresGlobal) {
                        if (e.getId().equalsIgnoreCase(idEntrenador)) {
                            ent = e;
                            break;
                        }
                    }
                    if (ent == null) {
                        System.out.println("No se encontró un entrenador con ese ID.");
                    } else {
                        claseEncontrada.setEntrenador(ent);
                        // intentar llamar al método del admin si existe
                        try {
                            admin.asignarEntrenadorAClase(idEntrenador, claseEncontrada);
                        } catch (Exception ignored) {}
                        System.out.println(" Entrenador asignado correctamente a la clase.");
                    }
                }
                case 5 -> {
                    System.out.println("\n--- Iniciar Sesión de Administrador ---");
                    System.out.print("Ingrese el correo: ");
                    String correo = sc.nextLine();

                    System.out.print("Ingrese la contraseña: ");
                    String contrasena = sc.nextLine();

                    String resultado = admin.login(correo, contrasena);
                    System.out.println("🟢 " + resultado);
                }
                case 6 -> {
                    admin.obtenerTotalAsistencias();
                    System.out.println(usuariosGlobal);
                     }


                case 8 -> {
                    admin.clasesMasPopulares();



                     }
                case 9 -> System.out.println(" Volviendo al menú principal...");
                default -> System.out.println(" Opción inválida.");
            }
        } while (opcion != 9);
    }

    // =================== MENÚ RECEPCIONISTA ===================
    private static void menuRecepcionista(Scanner sc, Recepcionista recep) {
        int opcion;
        do {
            System.out.println("\n=== 👩‍💼 MENÚ RECEPCIONISTA ===");
            System.out.println("1. Registrar usuario");
            System.out.println("2. Asignar membresía (método recep)");

            System.out.println("3. Obtener usuarios activos (método recep)");
            System.out.println("4. Clases más reservadas (método recep)");

            System.out.println("5. Volver al menú principal");
            System.out.print("Seleccione una opción: ");
            opcion = leerEntero(sc);

            switch (opcion) {
                case 1 -> {
                    System.out.println("\n--- Registrar Usuario ---");
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("Identificación: ");
                    String id = sc.nextLine();

                    System.out.print("Edad: ");
                    int edad = leerEntero(sc);

                    System.out.print("Teléfono: ");
                    String telefono = sc.nextLine();

                    System.out.println("Seleccione el tipo de membresía:");
                    System.out.println("1. Membresía Básica");
                    System.out.println("2. Membresía Premium");
                    System.out.println("3. Membresía VIP");
                    int tipoSel = leerEntero(sc);

                    TipoMembresia tipoMembresia = switch (tipoSel) {
                        case 2 -> TipoMembresia.MEMBRESIAPREMIUM;
                        case 3 -> TipoMembresia.MEMBRESIAVIP;
                        default -> TipoMembresia.MEMBRESIABASICA;
                    };

                    System.out.println("Seleccione el costo de la membresía:");
                    System.out.println("1. Mensual ($50.000)");
                    System.out.println("2. Trimestral ($100.000)");
                    System.out.println("3. Anual ($500.000)");
                    int costoSel = leerEntero(sc);

                    TipoCostoMembresia tipoCosto = switch (costoSel) {
                        case 2 -> TipoCostoMembresia.TRIMESTRE_100000;
                        case 3 -> TipoCostoMembresia.ANUAL_500000;
                        default -> TipoCostoMembresia.MENSUAL_50000;
                    };

                    System.out.print("Fecha de inicio (YYYY-MM-DD): ");
                    String fechaInicio = sc.nextLine();

                    System.out.print("Fecha de fin (YYYY-MM-DD): ");
                    String fechaFin = sc.nextLine();

                    Membresia membresia = new Membresia(tipoMembresia, tipoCosto, fechaInicio, fechaFin);
                    Usuario nuevoUsuario = new Usuario(nombre, id, telefono, edad, membresia);

                    recep.agregarUsuario(nuevoUsuario);
                    usuariosGlobal.add(nuevoUsuario);
                    System.out.println(" Usuario registrado correctamente con su membresía.");
                }
                case 2 -> {
                    try { recep.asignarMembresia(); } catch (Exception e) { System.out.println("Método asignarMembresia no implementado/usa parámetros."); }
                }

                case 3 -> {
                    try { recep.obtenerUsuariosActivos(); } catch (Exception e) { System.out.println(" Método no implementado."); }
                }
                case 4 -> {
                    try { recep.clasesMasReservadas(); } catch (Exception e) { System.out.println(" Método no implementado."); }
                }

                case 5 -> System.out.println(" Volviendo al menú principal...");
                default -> System.out.println(" Opción inválida.");
            }
        } while (opcion != 5);
    }


    // =================== CREAR CLASE ===================
    private static void crearClase(Scanner sc) {
        System.out.println("\n--- Crear Clase ---");
        System.out.print("Nombre de la clase: ");
        String nombre = sc.nextLine().trim();
        if (nombre.isEmpty()) {
            System.out.println("Nombre inválido.");
            return;
        }

        System.out.print("Horario : ");
        String horario = sc.nextLine().trim();

        System.out.print("Cupo máximo: ");
        int cupoMaximo = leerEntero(sc);

        Entrenador entrenadorAsignado = null;
        if (!entrenadoresGlobal.isEmpty()) {
            System.out.println("Entrenadores disponibles:");
            for (Entrenador e : entrenadoresGlobal) {
                System.out.printf("- %s (ID: %s)%n", e.getNombre(), e.getId());
            }
            System.out.print("Ingrese identificación del entrenador a asignar: ");
            String idEntr = sc.nextLine().trim();
            if (!idEntr.isEmpty()) {
                for (Entrenador e : entrenadoresGlobal) {
                    if (e.getId().equalsIgnoreCase(idEntr)) {
                        entrenadorAsignado = e;
                        break;
                    }
                }
                if (entrenadorAsignado == null) System.out.println("Entrenador no encontrado. La clase se creará sin entrenador.");
            }
        } else {
            System.out.println(" No hay entrenadores registrados. Puede asignarlo después.");
        }

        Clases nueva = new Clases(nombre, horario, cupoMaximo, 0, new ArrayList<>(), entrenadorAsignado);
        clasesGlobal.add(nueva);
        System.out.println(" Clase creada correctamente.");
    }

    // =================== RESERVAR CLASE ===================
    private static void reservarClase(Scanner sc) {
        System.out.println("\n--- Reservar Clase ---");
        if (clasesGlobal.isEmpty()) {
            System.out.println(" No hay clases disponibles.");
            return;
        }

        System.out.println("Clases disponibles:");
        for (int i = 0; i < clasesGlobal.size(); i++) {
            Clases c = clasesGlobal.get(i);
            System.out.printf("%d) %s | %s | Cupo: %d | Inscritos: %d | Entrenador: %s%n",
                    i + 1,
                    c.getNombre(),
                    c.getHorario(),
                    c.getCupoMaximo(),
                    c.getNumeroInscritos(),
                    c.getEntrenador()!= null ? c.getEntrenador().getNombre() : "Sin asignar");
        }

        System.out.print("Seleccione número de clase a reservar: ");
        int seleccion = leerEntero(sc);
        if (seleccion < 1 || seleccion > clasesGlobal.size()) {
            System.out.println(" Selección inválida.");
            return;
        }

        Clases clase = clasesGlobal.get(seleccion - 1);
        if (clase.getNumeroInscritos() >= clase.getCupoMaximo()) {
            System.out.println(" La clase está llena.");
            return;
        }

        System.out.print("Ingrese identificación del usuario que reserva: ");
        String idUsuario = sc.nextLine().trim();
        Usuario usuario = buscarUsuarioPorId(idUsuario);
        if (usuario == null) {
            System.out.println(" Usuario no encontrado. Regístrelo desde Recepcionista.");
            return;
        }

        // verificar si ya está inscrito
        for (Usuario u : clase.getListUsuario()) {
            if (u.getId().equalsIgnoreCase(idUsuario)) {
                System.out.println(" El usuario ya está inscrito en esta clase.");
                return;
            }
        }

        clase.getListUsuario().add(usuario);
        clase.setNumeroInscritos(clase.getNumeroInscritos() + 1);
        System.out.println(" Reserva registrada: " + usuario.getNombre() + " en " + clase.getNombre());
    }


    // =================== HELPERS ===================
    private static int leerEntero(Scanner sc) {
        while (true) {
            try {
                String line = sc.nextLine().trim();
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("Entrada inválida. Ingrese un número entero: ");
            }
        }
    }

    private static double leerDouble(Scanner sc) {
        while (true) {
            try {
                String line = sc.nextLine().trim();
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.print("Entrada inválida. Ingrese un número decimal: ");
            }
        }
    }

    private static Usuario buscarUsuarioPorId(String id) {
        for (Usuario u : usuariosGlobal) {
            if (u.getId().equalsIgnoreCase(id)) return u;
        }
        return null;
    }

    private static Clases buscarClasePorNombre(String nombre) {
        for (Clases c : clasesGlobal) {
            if (c.getNombre().equalsIgnoreCase(nombre)) return c;
        }
        return null;
    }
}