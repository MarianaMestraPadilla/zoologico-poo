package co.edu.udec.poo.mariana.mestra.ui;


import co.edu.udec.poo.mariana.mestra.domain.model.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MenuZoologico {
    private final Scanner scanner;
    private final List<Zona> zonas;
    private final List<Habitat> habitats;
    private final List<Especie> especies;
    private final List<Itinerario> itinerarios;
    private final List<Guia> guias;
    private final List<AsignacionGuia> asignacionesGuia;
    private final List<Cuidador> cuidadores;
    private final List<AsignacionCuidador> asignacionesCuidador;
    private final List<HistorialMedico> historialesMedicos;
    private final List<ProgramacionExamen> programacionesExamen;
    private final List<ExamenMedico> examenesMedicos;

    public MenuZoologico() {
        this.scanner = new Scanner(System.in);
        this.zonas = new ArrayList<>();
        this.habitats = new ArrayList<>();
        this.especies = new ArrayList<>();
        this.itinerarios = new ArrayList<>();
        this.guias = new ArrayList<>();
        this.asignacionesGuia = new ArrayList<>();
        this.cuidadores = new ArrayList<>();
        this.asignacionesCuidador = new ArrayList<>();
        this.historialesMedicos = new ArrayList<>();
        this.programacionesExamen = new ArrayList<>();
        this.examenesMedicos = new ArrayList<>();
        cargarDatosEjemplo();
    }

    private void cargarDatosEjemplo() {
        Zona zonaSabana = new Zona("Z-01", "Sabana Africana", 15000.0);
        Zona zonaSelva = new Zona("Z-02", "Selva Tropical", 9800.0);
        zonas.add(zonaSabana);
        zonas.add(zonaSelva);

        Habitat sabanaSeca = new Habitat("H-01", "Sabana abierta", "Tropical seco",
                "Pastizales y acacias", "Africa", 12000.0);
        Habitat bosqueHumedo = new Habitat("H-02", "Bosque humedo", "Ecuatorial",
                "Arboles altos y helechos", "America del Sur", 8500.0);
        habitats.add(sabanaSeca);
        habitats.add(bosqueHumedo);

        Especie leon = new Especie("E-01", "Leon africano", "Panthera leo",
                "Felino social de gran porte", 6, zonaSabana);
        leon.agregarHabitat(sabanaSeca);
        especies.add(leon);

        HistorialMedico historialLeon = new HistorialMedico("HM-01", leon,
                LocalDate.of(2025, 1, 15), "Ninguna", "Infecciones parasitarias");
        historialesMedicos.add(historialLeon);

        ChequeoFisico chequeoLeon = new ChequeoFisico("EX-01", LocalDate.of(2025, 6, 10),
                "Estado general estable", "Desparasitacion preventiva", historialLeon,
                "Pelaje sano", "Sin masas palpables", "Ritmo cardiaco normal", "FC 68 bpm, Temp 38.3 C");
        examenesMedicos.add(chequeoLeon);

        ProgramacionExamen progLeon = new ProgramacionExamen("PR-01",
                LocalDateTime.of(2026, 12, 15, 9, 30), "Semestral",
                "Veterinario principal y equipo de contencion", leon, chequeoLeon);
        programacionesExamen.add(progLeon);

        Itinerario rutaNorte = new Itinerario("IT-01", "RUT-N01", 2.5, 3.2, 25, 8);
        rutaNorte.agregarZona(zonaSabana);
        itinerarios.add(rutaNorte);

        Guia guiaCarlos = new Guia("G-01", "Carlos Mendoza", "Centro, Cartagena",
                "3001112233", LocalDate.of(2023, 3, 1));
        guias.add(guiaCarlos);

        AsignacionGuia asigGuia = new AsignacionGuia("AG-01", guiaCarlos, rutaNorte,
                LocalTime.of(8, 0), LocalTime.of(10, 30));
        asignacionesGuia.add(asigGuia);

        Cuidador cuidadorAna = new Cuidador("C-01", "Ana Torres", "Manga, Cartagena",
                "3004445566", LocalDate.of(2022, 7, 12));
        cuidadores.add(cuidadorAna);

        AsignacionCuidador asigCuidador = new AsignacionCuidador("AC-01", cuidadorAna, leon,
                LocalDate.of(2022, 8, 1));
        asignacionesCuidador.add(asigCuidador);
    }

    public void iniciar() {
        int opcion;
        do {
            mostrarMenuPrincipal();
            opcion = leerEntero("Seleccione una opcion: ");
            switch (opcion) {
                case 1 -> registrarZona();
                case 2 -> listarZonas();
                case 3 -> registrarEspecie();
                case 4 -> listarEspecies();
                case 5 -> registrarExamenMedico();
                case 6 -> listarExamenesMedicos();
                case 7 -> listarItinerariosYGuias();
                case 8 -> listarCuidadoresYProgramaciones();
                case 0 -> System.out.println("Saliendo del sistema del zoologico...");
                default -> System.out.println("Opcion no valida. Intente nuevamente.");
            }
        } while (opcion != 0);
    }

    private void mostrarMenuPrincipal() {
        System.out.println("\n=== SISTEMA DE GESTION DEL ZOOLOGICO ===");
        System.out.println("1. Registrar zona");
        System.out.println("2. Listar zonas");
        System.out.println("3. Registrar especie");
        System.out.println("4. Listar especies");
        System.out.println("5. Registrar examen medico (polimorfismo)");
        System.out.println("6. Listar examenes medicos");
        System.out.println("7. Listar itinerarios y asignaciones de guias");
        System.out.println("8. Listar cuidadores y programaciones de examenes");
        System.out.println("0. Salir");
    }

    private void registrarZona() {
        System.out.print("ID de la zona: ");
        String id = scanner.nextLine().trim();
        System.out.print("Nombre de la zona: ");
        String nombre = scanner.nextLine().trim();
        double extension = leerDouble("Extension en m2: ");

        Zona zona = new Zona(id, nombre, extension);
        zonas.add(zona);
        System.out.println("Zona registrada correctamente.");
    }

    private void listarZonas() {
        System.out.println("\n--- Zonas registradas ---");
        if (zonas.isEmpty()) {
            System.out.println("No hay zonas registradas.");
            return;
        }
        for (Zona z : zonas) {
            System.out.println(z);
        }
    }

    private void registrarEspecie() {
        if (zonas.isEmpty()) {
            System.out.println("Primero debe existir al menos una zona registrada.");
            return;
        }
        System.out.print("ID de la especie: ");
        String id = scanner.nextLine().trim();
        System.out.print("Nombre en espanol: ");
        String nombreEs = scanner.nextLine().trim();
        System.out.print("Nombre cientifico: ");
        String nombreCi = scanner.nextLine().trim();
        System.out.print("Descripcion general: ");
        String desc = scanner.nextLine().trim();
        int cantidad = leerEntero("Cantidad de individuos: ");

        listarZonas();
        System.out.print("Ingrese el ID de la zona a asignar (o deje vacio): ");
        String idZona = scanner.nextLine().trim();
        Zona zonaSeleccionada = buscarZonaPorId(idZona);

        Especie especie = new Especie(id, nombreEs, nombreCi, desc, cantidad, zonaSeleccionada);
        especies.add(especie);

        HistorialMedico historial = new HistorialMedico("HM-" + id, especie,
                LocalDate.now(), "Sin registros previos", "Por evaluar");
        historialesMedicos.add(historial);

        System.out.println("Especie registrada con su historial medico.");
    }

    private void listarEspecies() {
        System.out.println("\n--- Especies registradas ---");
        if (especies.isEmpty()) {
            System.out.println("No hay especies registradas.");
            return;
        }
        for (Especie e : especies) {
            System.out.println(e);
        }
    }

    private void registrarExamenMedico() {
        if (historialesMedicos.isEmpty()) {
            System.out.println("No hay historiales medicos disponibles.");
            return;
        }
        System.out.println("\nTipo de examen:");
        System.out.println("1. Chequeo fisico");
        System.out.println("2. Analisis de muestra");
        System.out.println("3. Evaluacion dental");
        System.out.println("4. Examen especializado");
        int tipo = leerEntero("Elija el tipo: ");

        System.out.print("ID del examen: ");
        String id = scanner.nextLine().trim();
        System.out.print("Resultados: ");
        String resultados = scanner.nextLine().trim();
        System.out.print("Tratamiento administrado: ");
        String tratamiento = scanner.nextLine().trim();

        HistorialMedico historialBase = historialesMedicos.get(0);
        ExamenMedico examen;

        switch (tipo) {
            case 1 -> examen = new ChequeoFisico(id, LocalDate.now(), resultados, tratamiento,
                    historialBase, "Inspeccion general", "Palpacion normal",
                    "Auscultacion normal", "Signos estables");
            case 2 -> examen = new AnalisisMuestra(id, LocalDate.now(), resultados, tratamiento,
                    historialBase, "Sangre", "Valores dentro del rango");
            case 3 -> examen = new EvaluacionDental(id, LocalDate.now(), resultados, tratamiento,
                    historialBase, "Encias sanas", "Sin fracturas");
            case 4 -> examen = new ExamenEspecializado(id, LocalDate.now(), resultados, tratamiento,
                    historialBase, "Ecografia", "Sin hallazgos adversos");
            default -> {
                System.out.println("Tipo invalido. Se registrara como chequeo fisico.");
                examen = new ChequeoFisico(id, LocalDate.now(), resultados, tratamiento,
                        historialBase, "Inspeccion general", "Palpacion normal",
                        "Auscultacion normal", "Signos estables");
            }
        }

        examenesMedicos.add(examen);
        System.out.println("Examen registrado: " + examen.getTipoExamen());
    }

    private void listarExamenesMedicos() {
        System.out.println("\n--- Examenes medicos registrados ---");
        if (examenesMedicos.isEmpty()) {
            System.out.println("No hay examenes medicos registrados.");
            return;
        }
        for (ExamenMedico ex : examenesMedicos) {
            System.out.println("[" + ex.getTipoExamen() + "] " + ex);
        }
    }

    private void listarItinerariosYGuias() {
        System.out.println("\n--- Itinerarios ---");
        for (Itinerario it : itinerarios) {
            System.out.println(it);
        }
        System.out.println("\n--- Asignaciones de guias ---");
        for (AsignacionGuia ag : asignacionesGuia) {
            System.out.println(ag);
        }
    }

    private void listarCuidadoresYProgramaciones() {
        System.out.println("\n--- Asignaciones de cuidadores ---");
        for (AsignacionCuidador ac : asignacionesCuidador) {
            System.out.println(ac);
        }
        System.out.println("\n--- Programacion de examenes ---");
        for (ProgramacionExamen pe : programacionesExamen) {
            System.out.println(pe);
        }
    }

    private Zona buscarZonaPorId(String id) {
        if (id == null || id.isEmpty()) {
            return null;
        }
        for (Zona z : zonas) {
            if (z.getId().equalsIgnoreCase(id)) {
                return z;
            }
        }
        return null;
    }

    private int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = scanner.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero entero valido.");
            }
        }
    }

    private double leerDouble(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = scanner.nextLine().trim();
            try {
                return Double.parseDouble(linea);
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero decimal valido.");
            }
        }
    }
}