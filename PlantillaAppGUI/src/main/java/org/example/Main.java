package org.example;

import org.example.context.AppContext;
import org.example.context.ContextService;
import org.example.service.CsvLoaderService;
import org.example.service.PersistenceService;
import org.example.view.LoginForm; // [!] Importamos nuestra VISTA
import javax.swing.SwingUtilities; // [!] Importante para GUI

/**
 * PLANTILLA - Clase principal que LANZA la aplicación interactiva.
 * 1. Carga el estado.
 * 2. Inicia la GUI (LoginForm) en el hilo correcto.
 */
public class Main {

    // --- 0. Configuración ---
    private static final String STATE_FILE = "app_state.dat";
    private static final String CATALOG_FILE = "catalog.csv";

    public static void main(String[] args) {

        // --- 1. Cargar Servicios y Estado ---
        PersistenceService persistenceService = new PersistenceService();
        CsvLoaderService csvLoaderService = new CsvLoaderService();

        System.out.println("Cargando estado de la aplicación...");
        AppContext context = persistenceService.loadState(STATE_FILE);

        // Carga el catálogo si es la primera vez
        if (context.getCatalog() == null || context.getCatalog().isEmpty()) {
            System.out.println("Cargando catálogo inicial desde " + CATALOG_FILE);
            context.setCatalog(csvLoaderService.loadCatalog(CATALOG_FILE));
        }

        // ¡Crea el servicio de LÓGICA (Controlador) e inyéctale el estado!
        ContextService contextService = new ContextService(context);

        // --- 2. Lanzar la GUI ---
        // SwingUtilities.invokeLater asegura que la GUI se cree
        // y se muestre en el "Hilo de Despacho de Eventos" (EDT).
        // Esta es la forma correcta y segura de iniciar una app Swing.
        SwingUtilities.invokeLater(() -> {
            // Pasa el servicio de lógica (Controlador) a la VISTA
            new LoginForm(contextService);
        });

        System.out.println("Aplicación GUI iniciada.");
        // El método main() termina, pero la aplicación SIGUE VIVA
        // gracias al hilo de la GUI.
    }
}