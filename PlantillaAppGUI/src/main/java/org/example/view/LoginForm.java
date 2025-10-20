package org.example.view;

import org.example.context.ContextService;
import javax.swing.*;

/**
 * PLANTILLA - Ventana de Login (Vista).
 * Extiende JFrame, lo que significa que ES una ventana.
 *
 * Esta clase NO tiene lógica de negocio. Solo:
 * 1. Recoge texto de los campos.
 * 2. Llama al ContextService para que haga el trabajo.
 * 3. Muestra el resultado (un error o la siguiente ventana).
 */
public class LoginForm extends JFrame {

    // --- Componentes de la GUI ---
    // [!] IntelliJ los conecta automáticamente al .form
    private JPanel mainPanel;
    private JTextField userField;
    private JPasswordField passField;
    private JButton loginButton;
    private JLabel errorLabel;

    // --- Servicios ---
    private final ContextService contextService;

    /**
     * Constructor de la ventana.
     * @param contextService Una referencia al servicio de lógica.
     */
    public LoginForm(ContextService contextService) { // --- INICIO DEL CONSTRUCTOR ---
        this.contextService = contextService;

        // --- Configuración de la Ventana (JFrame) ---
        setTitle("Login de Aplicación");
        setContentPane(mainPanel); // Conecta el .java con el .form
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Cierra la app al cerrar esta ventana
        pack(); // Ajusta el tamaño de la ventana a los componentes
        setLocationRelativeTo(null); // Centra la ventana
        setVisible(true); // ¡La hace visible!

        // --- Lógica de Eventos ---
        // Aquí es donde ocurre la magia de la GUI.
        // Creamos un "oyente" (ActionListener) para el botón de login
        // usando una expresión LAMBDA.
        loginButton.addActionListener(e -> {
            // Cuando se hace clic...
            handleLogin();
        });
    } // --- FIN DEL CONSTRUCTOR ---

    /**
     * Método privado que maneja el clic del botón.
     */
    private void handleLogin() {
        // 1. Recoger datos de la VISTA
        String username = userField.getText();
        String password = new String(passField.getPassword()); // JPasswordField devuelve char[]

        // 2. Llamar al SERVICIO (Controlador)
        // La VISTA no sabe CÓMO se hace el login, solo lo PIDE.
        boolean loginExitoso = contextService.login(username, password);

        // 3. Actualizar la VISTA basado en la respuesta
        if (loginExitoso) {
            // ¡Éxito! Cierra esta ventana...
            this.dispose();
            // ...y abre la ventana principal
            // Le pasamos los servicios que necesita
            new MainForm(contextService); // [!] Podrías necesitar pasar más servicios
        } else {
            // Fracaso: Muestra un error
            errorLabel.setText("Error: Usuario o contraseña incorrectos.");
        }
    }
}