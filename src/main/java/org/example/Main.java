package org.example;

import org.example.model.*;
import org.example.repository.*;
import org.example.util.JpaUtil;
import jakarta.persistence.EntityManager;

import com.lowagie.text.*;
import com.lowagie.text.pdf.*;

import java.io.FileOutputStream;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static EntityManager em;

    private static UsuarioRepository usuarioRepo;
    private static LibroRepository libroRepo;
    private static EquipoRepository equipoRepo;
    private static ReservaLibroRepository resLibroRepo;
    private static ReservaEquipoRepository resEquipoRepo;
    private static DevolucionRepository devolucionRepo;
    private static TicketRepository ticketRepo;

    public static void main(String[] args) {
        em = JpaUtil.getEntityManager();
        usuarioRepo    = new UsuarioRepository(em);
        libroRepo      = new LibroRepository(em);
        equipoRepo     = new EquipoRepository(em);
        resLibroRepo   = new ReservaLibroRepository(em);
        resEquipoRepo  = new ReservaEquipoRepository(em);
        devolucionRepo = new DevolucionRepository(em);
        ticketRepo     = new TicketRepository(em);

        boolean exit = false;
        while (!exit) {
            System.out.println("\n========= MENÚ PRINCIPAL - NEXOU =========");
            System.out.println("1. Gestionar Usuarios");
            System.out.println("2. Gestionar Libros");
            System.out.println("3. Gestionar Equipos Tecnológicos");
            System.out.println("4. Gestionar Reservas de Libros");
            System.out.println("5. Gestionar Reservas de Equipos");
            System.out.println("6. Gestionar Devoluciones");
            System.out.println("7. Gestionar Tickets de Soporte");
            System.out.println("8. Exportar Inventario a PDF");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            int option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1 -> menuUsuarios();
                case 2 -> menuLibros();
                case 3 -> menuEquipos();
                case 4 -> menuReservasLibros();
                case 5 -> menuReservasEquipos();
                case 6 -> menuDevoluciones();
                case 7 -> menuTickets();
                case 8 -> generarPDFInventario();
                case 0 -> exit = true;
                default -> System.out.println("Opción no válida.");
            }
        }

        JpaUtil.close();
        System.out.println("Saliendo del sistema NEXOU...");
    }

    // ══════════════════════════════════════════
    // USUARIOS
    // ══════════════════════════════════════════
    private static void menuUsuarios() {
        System.out.println("\n--- GESTIÓN DE USUARIOS ---");
        System.out.println("1. Crear");
        System.out.println("2. Listar");
        System.out.println("3. Buscar por ID");
        System.out.println("4. Actualizar");
        System.out.println("5. Eliminar");
        System.out.print("Opción: ");
        int opt = scanner.nextInt();
        scanner.nextLine();

        switch (opt) {
            case 1 -> {
                Usuario u = new Usuario();
                System.out.print("ID (ej: USR001): ");
                u.setIdUsuario(scanner.nextLine());
                System.out.print("Nombre de usuario: ");
                u.setNomUsuario(scanner.nextLine());
                System.out.print("Correo: ");
                u.setCorreo(scanner.nextLine());
                System.out.print("Contraseña: ");
                u.setContrasena(scanner.nextLine());
                System.out.print("Rol (Estudiante/Admin): ");
                u.setRol(scanner.nextLine());
                System.out.print("Programa: ");
                u.setPrograma(scanner.nextLine());
                System.out.print("Semestre (1-12): ");
                u.setSemestre(scanner.nextInt());
                scanner.nextLine();
                System.out.print("Código estudiante: ");
                u.setCodigoEstudiante(scanner.nextLine());
                usuarioRepo.save(u);
                System.out.println("✅ Usuario guardado: " + u.getNomUsuario());
            }
            case 2 -> {
                System.out.println("\n--- Lista de Usuarios ---");
                usuarioRepo.findAll().forEach(u ->
                    System.out.println("ID: " + u.getIdUsuario()
                        + " | " + u.getNomUsuario()
                        + " | " + u.getCorreo()
                        + " | Semestre: " + u.getSemestre()
                        + " | Estado: " + u.getEstado())
                );
            }
            case 3 -> {
                System.out.print("ID a buscar: ");
                String id = scanner.nextLine();
                usuarioRepo.findById(id).ifPresentOrElse(
                    u -> System.out.println("Encontrado → " + u.getNomUsuario()
                        + " | " + u.getCorreo()
                        + " | Programa: " + u.getPrograma()),
                    () -> System.out.println("Usuario no encontrado.")
                );
            }
            case 4 -> {
                System.out.print("ID a actualizar: ");
                String id = scanner.nextLine();
                usuarioRepo.findById(id).ifPresentOrElse(u -> {
                    System.out.print("Nuevo programa: ");
                    u.setPrograma(scanner.nextLine());
                    System.out.print("Nuevo semestre: ");
                    u.setSemestre(scanner.nextInt());
                    scanner.nextLine();
                    System.out.print("Nuevo teléfono: ");
                    u.setTelefono(scanner.nextLine());
                    usuarioRepo.update(u);
                    System.out.println("✅ Usuario actualizado.");
                }, () -> System.out.println("Usuario no encontrado."));
            }
            case 5 -> {
                System.out.print("ID a eliminar: ");
                String id = scanner.nextLine();
                usuarioRepo.findById(id).ifPresentOrElse(u -> {
                    usuarioRepo.delete(u);
                    System.out.println("✅ Usuario eliminado.");
                }, () -> System.out.println("Usuario no encontrado."));
            }
        }
    }

    // ══════════════════════════════════════════
    // LIBROS
    // ══════════════════════════════════════════
    private static void menuLibros() {
        System.out.println("\n--- GESTIÓN DE LIBROS ---");
        System.out.println("1. Crear");
        System.out.println("2. Listar");
        System.out.println("3. Buscar por ID");
        System.out.println("4. Actualizar");
        System.out.println("5. Eliminar");
        System.out.print("Opción: ");
        int opt = scanner.nextInt();
        scanner.nextLine();

        switch (opt) {
            case 1 -> {
                Libro l = new Libro();
                System.out.print("ID (ej: LIB01): ");
                l.setIdLibro(scanner.nextLine());
                System.out.print("Nombre del libro: ");
                l.setNomLibro(scanner.nextLine());
                System.out.print("Autor: ");
                l.setAutor(scanner.nextLine());
                System.out.print("Editorial: ");
                l.setEditorial(scanner.nextLine());
                System.out.print("Categoría: ");
                l.setCategoria(scanner.nextLine());
                System.out.print("Cantidad total: ");
                l.setCantidadTotal(scanner.nextInt());
                System.out.print("Cantidad disponible: ");
                l.setCantidadDisponible(scanner.nextInt());
                scanner.nextLine();
                libroRepo.save(l);
                System.out.println("✅ Libro guardado: " + l.getNomLibro());
            }
            case 2 -> {
                System.out.println("\n--- Lista de Libros ---");
                libroRepo.findAll().forEach(l ->
                    System.out.println("ID: " + l.getIdLibro()
                        + " | " + l.getNomLibro()
                        + " | " + l.getAutor()
                        + " | Disponibles: " + l.getCantidadDisponible())
                );
            }
            case 3 -> {
                System.out.print("ID a buscar: ");
                String id = scanner.nextLine();
                libroRepo.findById(id).ifPresentOrElse(
                    l -> System.out.println("Encontrado → " + l.getNomLibro()
                        + " | Autor: " + l.getAutor()
                        + " | Editorial: " + l.getEditorial()),
                    () -> System.out.println("Libro no encontrado.")
                );
            }
            case 4 -> {
                System.out.print("ID a actualizar: ");
                String id = scanner.nextLine();
                libroRepo.findById(id).ifPresentOrElse(l -> {
                    System.out.print("Nueva cantidad disponible: ");
                    l.setCantidadDisponible(scanner.nextInt());
                    scanner.nextLine();
                    System.out.print("Nueva categoría: ");
                    l.setCategoria(scanner.nextLine());
                    libroRepo.update(l);
                    System.out.println("✅ Libro actualizado.");
                }, () -> System.out.println("Libro no encontrado."));
            }
            case 5 -> {
                System.out.print("ID a eliminar: ");
                String id = scanner.nextLine();
                libroRepo.findById(id).ifPresentOrElse(l -> {
                    libroRepo.delete(l);
                    System.out.println("✅ Libro eliminado.");
                }, () -> System.out.println("Libro no encontrado."));
            }
        }
    }

    // ══════════════════════════════════════════
    // EQUIPOS
    // ══════════════════════════════════════════
    private static void menuEquipos() {
        System.out.println("\n--- GESTIÓN DE EQUIPOS TECNOLÓGICOS ---");
        System.out.println("1. Crear");
        System.out.println("2. Listar");
        System.out.println("3. Buscar por ID");
        System.out.println("4. Actualizar");
        System.out.println("5. Eliminar");
        System.out.print("Opción: ");
        int opt = scanner.nextInt();
        scanner.nextLine();

        switch (opt) {
            case 1 -> {
                EquipoTecnologico eq = new EquipoTecnologico();
                System.out.print("ID (ej: EQ001): ");
                eq.setIdEquipo(scanner.nextLine());
                System.out.print("Nombre del equipo: ");
                eq.setNomEquipo(scanner.nextLine());
                System.out.print("Marca: ");
                eq.setMarca(scanner.nextLine());
                System.out.print("Modelo: ");
                eq.setModelo(scanner.nextLine());
                System.out.print("Tipo (Laptop/Tablet/Proyector/Audifonos/Camara/Monitor/Otro): ");
                eq.setTipoEquipo(scanner.nextLine());
                System.out.print("Cantidad total: ");
                eq.setCantidadTotal(scanner.nextInt());
                System.out.print("Cantidad disponible: ");
                eq.setCantidadDisponible(scanner.nextInt());
                scanner.nextLine();
                equipoRepo.save(eq);
                System.out.println("✅ Equipo guardado: " + eq.getNomEquipo());
            }
            case 2 -> {
                System.out.println("\n--- Lista de Equipos ---");
                equipoRepo.findAll().forEach(eq ->
                    System.out.println("ID: " + eq.getIdEquipo()
                        + " | " + eq.getNomEquipo()
                        + " | " + eq.getMarca()
                        + " | Tipo: " + eq.getTipoEquipo()
                        + " | Disponibles: " + eq.getCantidadDisponible())
                );
            }
            case 3 -> {
                System.out.print("ID a buscar: ");
                String id = scanner.nextLine();
                equipoRepo.findById(id).ifPresentOrElse(
                    eq -> System.out.println("Encontrado → " + eq.getNomEquipo()
                        + " | " + eq.getMarca() + " | Estado: " + eq.getEstadoEquipo()),
                    () -> System.out.println("Equipo no encontrado.")
                );
            }
            case 4 -> {
                System.out.print("ID a actualizar: ");
                String id = scanner.nextLine();
                equipoRepo.findById(id).ifPresentOrElse(eq -> {
                    System.out.print("Nuevo estado (Excelente/Bueno/Regular/En Mantenimiento): ");
                    eq.setEstadoEquipo(scanner.nextLine());
                    System.out.print("Nueva cantidad disponible: ");
                    eq.setCantidadDisponible(scanner.nextInt());
                    scanner.nextLine();
                    equipoRepo.update(eq);
                    System.out.println("✅ Equipo actualizado.");
                }, () -> System.out.println("Equipo no encontrado."));
            }
            case 5 -> {
                System.out.print("ID a eliminar: ");
                String id = scanner.nextLine();
                equipoRepo.findById(id).ifPresentOrElse(eq -> {
                    equipoRepo.delete(eq);
                    System.out.println("✅ Equipo eliminado.");
                }, () -> System.out.println("Equipo no encontrado."));
            }
        }
    }

    // ══════════════════════════════════════════
    // RESERVAS LIBROS
    // ══════════════════════════════════════════
    private static void menuReservasLibros() {
        System.out.println("\n--- GESTIÓN DE RESERVAS DE LIBROS ---");
        System.out.println("1. Crear");
        System.out.println("2. Listar");
        System.out.println("3. Buscar por ID");
        System.out.println("4. Actualizar estado");
        System.out.println("5. Eliminar");
        System.out.print("Opción: ");
        int opt = scanner.nextInt();
        scanner.nextLine();

        switch (opt) {
            case 1 -> {
                ReservaLibro rl = new ReservaLibro();
                System.out.print("ID reserva (ej: RL001): ");
                rl.setIdReservaLibro(scanner.nextLine());

                System.out.print("ID del usuario: ");
                String idUsuario = scanner.nextLine();
                usuarioRepo.findById(idUsuario).ifPresentOrElse(
                    rl::setUsuario,
                    () -> System.out.println("⚠️ Usuario no encontrado.")
                );

                System.out.print("ID del libro: ");
                String idLibro = scanner.nextLine();
                libroRepo.findById(idLibro).ifPresentOrElse(
                    rl::setLibro,
                    () -> System.out.println("⚠️ Libro no encontrado.")
                );

                System.out.print("Tipo préstamo (Presencial/Domiciliario): ");
                rl.setTipoPrestamo(scanner.nextLine());
                System.out.print("Propósito (Materia/Trabajo/Investigacion/Estudio/Otro): ");
                rl.setProposito(scanner.nextLine());
                System.out.print("Días hasta entrega esperada: ");
                int dias = scanner.nextInt();
                scanner.nextLine();
                rl.setFechaEntregaEsperada(LocalDate.now().plusDays(dias));

                resLibroRepo.save(rl);
                System.out.println("✅ Reserva de libro guardada: " + rl.getIdReservaLibro());
            }
            case 2 -> {
                System.out.println("\n--- Lista de Reservas de Libros ---");
                resLibroRepo.findAll().forEach(rl ->
                    System.out.println("ID: " + rl.getIdReservaLibro()
                        + " | Usuario: " + rl.getUsuario().getNomUsuario()
                        + " | Libro: " + rl.getLibro().getNomLibro()
                        + " | Estado: " + rl.getEstadoReserva()
                        + " | Entrega: " + rl.getFechaEntregaEsperada())
                );
            }
            case 3 -> {
                System.out.print("ID a buscar: ");
                String id = scanner.nextLine();
                resLibroRepo.findById(id).ifPresentOrElse(
                    rl -> System.out.println("Encontrado → Usuario: "
                        + rl.getUsuario().getNomUsuario()
                        + " | Libro: " + rl.getLibro().getNomLibro()
                        + " | Estado: " + rl.getEstadoReserva()),
                    () -> System.out.println("Reserva no encontrada.")
                );
            }
            case 4 -> {
                System.out.print("ID a actualizar: ");
                String id = scanner.nextLine();
                resLibroRepo.findById(id).ifPresentOrElse(rl -> {
                    System.out.print("Nuevo estado (Activa/Devuelto/Vencido/Cancelada): ");
                    rl.setEstadoReserva(scanner.nextLine());
                    System.out.print("Fecha devolución real (YYYY-MM-DD) o Enter para omitir: ");
                    String fecha = scanner.nextLine();
                    if (!fecha.isEmpty()) rl.setFechaDevolucionReal(LocalDate.parse(fecha));
                    resLibroRepo.update(rl);
                    System.out.println("✅ Reserva actualizada.");
                }, () -> System.out.println("Reserva no encontrada."));
            }
            case 5 -> {
                System.out.print("ID a eliminar: ");
                String id = scanner.nextLine();
                resLibroRepo.findById(id).ifPresentOrElse(rl -> {
                    resLibroRepo.delete(rl);
                    System.out.println("✅ Reserva eliminada.");
                }, () -> System.out.println("Reserva no encontrada."));
            }
        }
    }

    // ══════════════════════════════════════════
    // RESERVAS EQUIPOS
    // ══════════════════════════════════════════
    private static void menuReservasEquipos() {
        System.out.println("\n--- GESTIÓN DE RESERVAS DE EQUIPOS ---");
        System.out.println("1. Crear");
        System.out.println("2. Listar");
        System.out.println("3. Buscar por ID");
        System.out.println("4. Actualizar estado");
        System.out.println("5. Eliminar");
        System.out.print("Opción: ");
        int opt = scanner.nextInt();
        scanner.nextLine();

        switch (opt) {
            case 1 -> {
                ReservaEquipo re = new ReservaEquipo();
                System.out.print("ID reserva (ej: RE001): ");
                re.setIdReservaEquipo(scanner.nextLine());

                System.out.print("ID del usuario: ");
                String idUsuario = scanner.nextLine();
                usuarioRepo.findById(idUsuario).ifPresentOrElse(
                    re::setUsuario,
                    () -> System.out.println("⚠️ Usuario no encontrado.")
                );

                System.out.print("ID del equipo: ");
                String idEquipo = scanner.nextLine();
                equipoRepo.findById(idEquipo).ifPresentOrElse(
                    re::setEquipo,
                    () -> System.out.println("⚠️ Equipo no encontrado.")
                );

                System.out.print("Hora inicio (HH:MM): ");
                re.setHoraInicio(LocalTime.parse(scanner.nextLine()));
                System.out.print("Hora fin (HH:MM): ");
                re.setHoraFin(LocalTime.parse(scanner.nextLine()));
                System.out.print("Lugar de entrega: ");
                re.setLugarEntrega(scanner.nextLine());
                System.out.print("Propósito (Clase/Proyecto/Evento/Otro): ");
                re.setProposito(scanner.nextLine());
                System.out.print("Días hasta entrega esperada: ");
                int dias = scanner.nextInt();
                scanner.nextLine();
                re.setFechaEntregaEsperada(LocalDate.now().plusDays(dias));

                resEquipoRepo.save(re);
                System.out.println("✅ Reserva de equipo guardada: " + re.getIdReservaEquipo());
            }
            case 2 -> {
                System.out.println("\n--- Lista de Reservas de Equipos ---");
                resEquipoRepo.findAll().forEach(re ->
                    System.out.println("ID: " + re.getIdReservaEquipo()
                        + " | Usuario: " + re.getUsuario().getNomUsuario()
                        + " | Equipo: " + re.getEquipo().getNomEquipo()
                        + " | " + re.getHoraInicio() + " - " + re.getHoraFin()
                        + " | Estado: " + re.getEstadoReserva())
                );
            }
            case 3 -> {
                System.out.print("ID a buscar: ");
                String id = scanner.nextLine();
                resEquipoRepo.findById(id).ifPresentOrElse(
                    re -> System.out.println("Encontrado → Usuario: "
                        + re.getUsuario().getNomUsuario()
                        + " | Equipo: " + re.getEquipo().getNomEquipo()
                        + " | Lugar: " + re.getLugarEntrega()),
                    () -> System.out.println("Reserva no encontrada.")
                );
            }
            case 4 -> {
                System.out.print("ID a actualizar: ");
                String id = scanner.nextLine();
                resEquipoRepo.findById(id).ifPresentOrElse(re -> {
                    System.out.print("Nuevo estado (Activa/Devuelto/Vencido/Cancelada): ");
                    re.setEstadoReserva(scanner.nextLine());
                    resEquipoRepo.update(re);
                    System.out.println("✅ Reserva actualizada.");
                }, () -> System.out.println("Reserva no encontrada."));
            }
            case 5 -> {
                System.out.print("ID a eliminar: ");
                String id = scanner.nextLine();
                resEquipoRepo.findById(id).ifPresentOrElse(re -> {
                    resEquipoRepo.delete(re);
                    System.out.println("✅ Reserva eliminada.");
                }, () -> System.out.println("Reserva no encontrada."));
            }
        }
    }

    // ══════════════════════════════════════════
    // DEVOLUCIONES
    // ══════════════════════════════════════════
    private static void menuDevoluciones() {
        System.out.println("\n--- GESTIÓN DE DEVOLUCIONES ---");
        System.out.println("1. Registrar devolución");
        System.out.println("2. Listar");
        System.out.println("3. Buscar por ID");
        System.out.print("Opción: ");
        int opt = scanner.nextInt();
        scanner.nextLine();

        switch (opt) {
            case 1 -> {
                Devolucion dev = new Devolucion();
                System.out.print("ID devolución (ej: DEV001): ");
                dev.setIdDevolucion(scanner.nextLine());

                System.out.print("ID del usuario: ");
                usuarioRepo.findById(scanner.nextLine()).ifPresent(dev::setUsuario);

                System.out.print("Tipo de activo (Libro/Equipo): ");
                String tipo = scanner.nextLine();
                dev.setTipoActivo(tipo);

                if (tipo.equals("Libro")) {
                    System.out.print("ID de la reserva de libro: ");
                    resLibroRepo.findById(scanner.nextLine()).ifPresent(dev::setReservaLibro);
                } else {
                    System.out.print("ID de la reserva de equipo: ");
                    resEquipoRepo.findById(scanner.nextLine()).ifPresent(dev::setReservaEquipo);
                }

                System.out.print("Nombre del activo devuelto: ");
                dev.setNomActivo(scanner.nextLine());
                System.out.print("Estado del activo (Perfecto/Con Daño Menor/Con Daño Mayor): ");
                dev.setEstadoActivoDevuelto(scanner.nextLine());
                System.out.print("Observaciones (o Enter para omitir): ");
                String obs = scanner.nextLine();
                if (!obs.isEmpty()) dev.setObservaciones(obs);

                devolucionRepo.save(dev);
                System.out.println("✅ Devolución registrada: " + dev.getIdDevolucion());
            }
            case 2 -> {
                System.out.println("\n--- Lista de Devoluciones ---");
                devolucionRepo.findAll().forEach(dev ->
                    System.out.println("ID: " + dev.getIdDevolucion()
                        + " | " + dev.getNomActivo()
                        + " | Tipo: " + dev.getTipoActivo()
                        + " | Estado: " + dev.getEstadoActivoDevuelto()
                        + " | Fecha: " + dev.getFechaDevolucion())
                );
            }
            case 3 -> {
                System.out.print("ID a buscar: ");
                String id = scanner.nextLine();
                devolucionRepo.findById(id).ifPresentOrElse(
                    dev -> System.out.println("Encontrado → " + dev.getNomActivo()
                        + " | Estado: " + dev.getEstadoActivoDevuelto()
                        + " | Usuario: " + dev.getUsuario().getNomUsuario()),
                    () -> System.out.println("Devolución no encontrada.")
                );
            }
        }
    }

    // ══════════════════════════════════════════
    // TICKETS SOPORTE
    // ══════════════════════════════════════════
    private static void menuTickets() {
        System.out.println("\n--- GESTIÓN DE TICKETS DE SOPORTE ---");
        System.out.println("1. Crear");
        System.out.println("2. Listar");
        System.out.println("3. Buscar por ID");
        System.out.println("4. Actualizar estado");
        System.out.println("5. Eliminar");
        System.out.print("Opción: ");
        int opt = scanner.nextInt();
        scanner.nextLine();

        switch (opt) {
            case 1 -> {
                TicketSoporte tk = new TicketSoporte();
                System.out.print("ID ticket (ej: TK001): ");
                tk.setIdTicket(scanner.nextLine());

                System.out.print("ID del usuario: ");
                usuarioRepo.findById(scanner.nextLine()).ifPresent(tk::setUsuario);

                System.out.print("Categoría (Reservas/Equipos/Cuenta/Sugerencia/Otro): ");
                tk.setCategoria(scanner.nextLine());
                System.out.print("Descripción del problema: ");
                tk.setDescripcionTicket(scanner.nextLine());
                System.out.print("Prioridad (Baja/Media/Alta): ");
                tk.setPrioridad(scanner.nextLine());

                ticketRepo.save(tk);
                System.out.println("✅ Ticket creado: " + tk.getIdTicket());
            }
            case 2 -> {
                System.out.println("\n--- Lista de Tickets ---");
                ticketRepo.findAll().forEach(tk ->
                    System.out.println("ID: " + tk.getIdTicket()
                        + " | Usuario: " + tk.getUsuario().getNomUsuario()
                        + " | Categoría: " + tk.getCategoria()
                        + " | Prioridad: " + tk.getPrioridad()
                        + " | Estado: " + tk.getEstadoTicket())
                );
            }
            case 3 -> {
                System.out.print("ID a buscar: ");
                String id = scanner.nextLine();
                ticketRepo.findById(id).ifPresentOrElse(
                    tk -> System.out.println("Encontrado → " + tk.getDescripcionTicket()
                        + " | Estado: " + tk.getEstadoTicket()
                        + " | Prioridad: " + tk.getPrioridad()),
                    () -> System.out.println("Ticket no encontrado.")
                );
            }
            case 4 -> {
                System.out.print("ID a actualizar: ");
                String id = scanner.nextLine();
                ticketRepo.findById(id).ifPresentOrElse(tk -> {
                    System.out.print("Nuevo estado (Abierto/En Proceso/Resuelto/Cerrado): ");
                    tk.setEstadoTicket(scanner.nextLine());
                    System.out.print("¿Marcar fecha de resolución hoy? (s/n): ");
                    if (scanner.nextLine().equalsIgnoreCase("s"))
                        tk.setFechaResolucion(LocalDate.now());
                    ticketRepo.update(tk);
                    System.out.println("✅ Ticket actualizado.");
                }, () -> System.out.println("Ticket no encontrado."));
            }
            case 5 -> {
                System.out.print("ID a eliminar: ");
                String id = scanner.nextLine();
                ticketRepo.findById(id).ifPresentOrElse(tk -> {
                    ticketRepo.delete(tk);
                    System.out.println("✅ Ticket eliminado.");
                }, () -> System.out.println("Ticket no encontrado."));
            }
        }
    }

    // ══════════════════════════════════════════
    // EXPORTAR PDF INVENTARIO
    // ══════════════════════════════════════════
    private static void generarPDFInventario() {
        String nombreArchivo = "inventario_nexou_"
                + LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) + ".pdf";

        try {
            Document doc = new Document(PageSize.A4);
            PdfWriter.getInstance(doc, new FileOutputStream(nombreArchivo));
            doc.open();

            // ── Fuentes ──
            Font fuenteTitulo  = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20);
            Font fuenteSeccion = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 13);
            Font fuenteNormal  = FontFactory.getFont(FontFactory.HELVETICA, 9);
            Font fuenteBlanca  = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10,
                                    Font.BOLD, java.awt.Color.WHITE);
            Font fuenteSubtitle = FontFactory.getFont(FontFactory.HELVETICA, 11);

            // ── Colores ──
            java.awt.Color azulHeader = new java.awt.Color(41, 128, 185);
            java.awt.Color filaPar    = new java.awt.Color(235, 245, 255);
            java.awt.Color filaImpar  = java.awt.Color.WHITE;

            // ── Título principal ──
            Paragraph titulo = new Paragraph("Inventario General - NEXOU", fuenteTitulo);
            titulo.setAlignment(Element.ALIGN_CENTER);
            doc.add(titulo);

            Paragraph subtitulo = new Paragraph(
                "Fecha de generación: " + LocalDate.now()
                    .format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                fuenteSubtitle
            );
            subtitulo.setAlignment(Element.ALIGN_CENTER);
            subtitulo.setSpacingAfter(16f);
            doc.add(subtitulo);

            // ════════════════════════════════════════
            // SECCIÓN LIBROS
            // ════════════════════════════════════════
            Paragraph secLibros = new Paragraph("Libros", fuenteSeccion);
            secLibros.setSpacingBefore(8f);
            secLibros.setSpacingAfter(6f);
            doc.add(secLibros);

            PdfPTable tablaLibros = new PdfPTable(6);
            tablaLibros.setWidthPercentage(100);
            tablaLibros.setWidths(new float[]{10f, 28f, 20f, 14f, 14f, 14f});

            // Encabezados libros
            for (String col : new String[]{"ID", "Nombre", "Autor", "Editorial", "Categoría", "Disponibles"}) {
                PdfPCell celda = new PdfPCell(new Phrase(col, fuenteBlanca));
                celda.setBackgroundColor(azulHeader);
                celda.setPadding(6);
                celda.setHorizontalAlignment(Element.ALIGN_CENTER);
                tablaLibros.addCell(celda);
            }

            // Filas libros
            var libros = libroRepo.findAll();
            for (int i = 0; i < libros.size(); i++) {
                Libro l = libros.get(i);
                java.awt.Color colorFila = (i % 2 == 0) ? filaPar : filaImpar;
                String[] valores = {
                    l.getIdLibro(),
                    l.getNomLibro(),
                    l.getAutor(),
                    l.getEditorial(),
                    l.getCategoria(),
                    String.valueOf(l.getCantidadDisponible())
                };
                for (String val : valores) {
                    PdfPCell c = new PdfPCell(new Phrase(val != null ? val : "-", fuenteNormal));
                    c.setBackgroundColor(colorFila);
                    c.setPadding(5);
                    tablaLibros.addCell(c);
                }
            }

            if (libros.isEmpty()) {
                PdfPCell vacio = new PdfPCell(new Phrase("No hay libros registrados.", fuenteNormal));
                vacio.setColspan(6);
                vacio.setPadding(6);
                vacio.setHorizontalAlignment(Element.ALIGN_CENTER);
                tablaLibros.addCell(vacio);
            }

            doc.add(tablaLibros);

            // ════════════════════════════════════════
            // SECCIÓN EQUIPOS
            // ════════════════════════════════════════
            Paragraph secEquipos = new Paragraph("Equipos Tecnológicos", fuenteSeccion);
            secEquipos.setSpacingBefore(16f);
            secEquipos.setSpacingAfter(6f);
            doc.add(secEquipos);

            PdfPTable tablaEquipos = new PdfPTable(6);
            tablaEquipos.setWidthPercentage(100);
            tablaEquipos.setWidths(new float[]{10f, 22f, 14f, 14f, 20f, 20f});

            // Encabezados equipos
            for (String col : new String[]{"ID", "Nombre", "Marca", "Tipo", "Estado", "Disponibles"}) {
                PdfPCell celda = new PdfPCell(new Phrase(col, fuenteBlanca));
                celda.setBackgroundColor(azulHeader);
                celda.setPadding(6);
                celda.setHorizontalAlignment(Element.ALIGN_CENTER);
                tablaEquipos.addCell(celda);
            }

            // Filas equipos
            var equipos = equipoRepo.findAll();
            for (int i = 0; i < equipos.size(); i++) {
                EquipoTecnologico eq = equipos.get(i);
                java.awt.Color colorFila = (i % 2 == 0) ? filaPar : filaImpar;
                String[] valores = {
                    eq.getIdEquipo(),
                    eq.getNomEquipo(),
                    eq.getMarca(),
                    eq.getTipoEquipo(),
                    eq.getEstadoEquipo(),
                    String.valueOf(eq.getCantidadDisponible())
                };
                for (String val : valores) {
                    PdfPCell c = new PdfPCell(new Phrase(val != null ? val : "-", fuenteNormal));
                    c.setBackgroundColor(colorFila);
                    c.setPadding(5);
                    tablaEquipos.addCell(c);
                }
            }

            if (equipos.isEmpty()) {
                PdfPCell vacio = new PdfPCell(new Phrase("No hay equipos registrados.", fuenteNormal));
                vacio.setColspan(6);
                vacio.setPadding(6);
                vacio.setHorizontalAlignment(Element.ALIGN_CENTER);
                tablaEquipos.addCell(vacio);
            }

            doc.add(tablaEquipos);

            // ── Pie de página manual ──
            Paragraph pie = new Paragraph(
                "\nGenerado automáticamente por el sistema NEXOU.",
                FontFactory.getFont(FontFactory.HELVETICA_OBLIQUE, 8, java.awt.Color.GRAY)
            );
            pie.setAlignment(Element.ALIGN_RIGHT);
            pie.setSpacingBefore(12f);
            doc.add(pie);

            doc.close();
            System.out.println("✅ PDF generado exitosamente: " + nombreArchivo);

        } catch (Exception e) {
            System.out.println("❌ Error al generar PDF: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
