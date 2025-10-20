package org.example.context;

import org.example.context.AppContext;
import org.example.model.CatalogItem;
import org.example.model.UserData;

public class ContextService {

    private final AppContext context;

    /**
     * Constructor. Requiere el AppContext.
     */
    public ContextService(AppContext context) {
        this.context = context;
    }

    // --- ¡¡MÉTODO AÑADIDO!! ---
    /**
     * Permite a las Vistas (GUI) obtener el contexto actual
     * para MOSTRAR datos (leer).
     * @return El objeto AppContext.
     */
    public AppContext getContext() {
        return this.context;
    }

    // --- MÉTODOS DE LÓGICA DE NEGOCIO ---

    /**
     * [!] EJEMPLO: Intenta loguear a un usuario.
     */
    public boolean login(String username, String password) {
        UserData user = context.getUsers().stream()
                .filter(u -> u.getUsername().equals(username) && u.getPassword().equals(password))
                .findFirst()
                .orElse(null);

        if (user != null) {
            context.setCurrentUser(user);
            return true;
        }
        return false;
    }

    /**
     * [!] EJEMPLO: Cierra la sesión del usuario actual.
     */
    public void logout() {
        context.setCurrentUser(null);
    }

    /**
     * [!] EJEMPLO: Lógica para "comprar" un item.
     */
    public boolean purchaseItem(String itemId) {
        UserData currentUser = context.getCurrentUser();
        if (currentUser == null) {
            System.err.println("Error: Nadie está logueado.");
            return false;
        }

        CatalogItem itemToBuy = context.getCatalog().stream()
                .filter(item -> item.getId().equals(itemId))
                .findFirst()
                .orElse(null);

        if (itemToBuy == null) {
            System.err.println("Error: El item no existe.");
            return false;
        }

        if (currentUser.getPurchasedItemIds().contains(itemId)) {
            System.err.println("Error: Ya posees este item.");
            return false;
        }

        currentUser.getPurchasedItemIds().add(itemId);
        System.out.println("¡" + itemToBuy.getName() + " comprado exitosamente!");
        return true;
    }
}