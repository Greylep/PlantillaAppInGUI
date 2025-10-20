package org.example.view;

import org.example.context.AppContext;
import org.example.model.CatalogItem;
import org.example.context.ContextService;
import org.example.service.PersistenceService; // [!] Necesitamos este para GUARDAR

import javax.swing.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * PLANTILLA - Ventana Principal de la Aplicación (Vista).
 */
public class MainForm extends JFrame {

    // --- Componentes ---
    private JPanel mainPanel;
    private JLabel welcomeLabel;
    private JList<String> catalogList; // [!] Una lista para mostrar el catálogo
    private JButton purchaseButton;

    // --- Servicios y Contexto ---
    private final ContextService contextService;
    private final AppContext context; // Referencia directa para LEER datos

    /**
     * Constructor
     * @param contextService El servicio de lógica
     */
    public MainForm(ContextService contextService) { // --- INICIO DEL CONSTRUCTOR ---
        this.contextService = contextService;
        this.context = contextService.getContext(); // ¡Pedimos el contexto al servicio!

        // --- Configuración de la Ventana ---
        setTitle("Pantalla Principal");
        setContentPane(mainPanel);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE); // ¡No cerramos aún!
        pack();
        setLocationRelativeTo(null);
        setVisible(true);

        // --- Cargar datos iniciales en la vista ---
        actualizarVista();

        // --- OYENTES DE EVENTOS ---

        // Oyente para el botón de comprar
        purchaseButton.addActionListener(e -> {
            // [!] EDITA ESTO
            // Lógica para obtener el item seleccionado de la lista
            String selectedItemId = "c001"; // Simulación
            contextService.purchaseItem(selectedItemId);

            // Actualiza la vista si es necesario
            actualizarVista();
        });

        // ¡OYENTE CLAVE! ¿Qué pasa cuando el usuario cierra la ventana?
        // Queremos GUARDAR antes de salir.
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                // [!] Aquí llamamos al PersistenceService
                System.out.println("Cerrando y guardando estado...");

                // [!] EDITA ESTO: Pasa el nombre del archivo de guardado
                // (Idealmente, el PersistenceService debería ser inyectado
                // o ser estático, pero por simplicidad lo creamos aquí)
                PersistenceService pService = new PersistenceService();
                pService.saveState(context, "app_state.dat"); // [!] EDITA EL PATH

                // Ahora sí, cerramos
                dispose();
                System.exit(0);
            }
        });
    } // --- FIN DEL CONSTRUCTOR ---

    /**
     * Método privado para refrescar los datos de la GUI.
     * Lee del 'context' y actualiza los 'JLabel', 'JList', etc.
     */
    private void actualizarVista() {
        // [!] EDITA ESTO: Actualiza tu GUI

        // Actualiza el saludo
        welcomeLabel.setText("Bienvenido, " + context.getCurrentUser().getUsername());

        // Actualiza la lista del catálogo
        DefaultListModel<String> listModel = new DefaultListModel<>();
        for (CatalogItem item : context.getCatalog()) {
            listModel.addElement(item.getName() + " - $" + item.getPrice());
        }
        catalogList.setModel(listModel);
    }
}