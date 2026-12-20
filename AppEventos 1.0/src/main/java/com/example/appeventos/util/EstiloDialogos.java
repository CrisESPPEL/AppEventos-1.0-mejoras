package com.example.appeventos.util;

import javafx.scene.control.Alert;
import javafx.scene.control.DialogPane;

import java.net.URL;

/** Aplica a los diálogos la hoja de estilos visual de la aplicación. */
public final class EstiloDialogos {

    private static final String RUTA_ESTILOS = "/com/example/appeventos/css/estilos.css";

    private EstiloDialogos() {
    }

    /** Añade el CSS de AppEventos al panel de una alerta, sin alterar su contenido. */
    public static void aplicar(Alert alerta) {
        URL hojaEstilos = EstiloDialogos.class.getResource(RUTA_ESTILOS);
        if (hojaEstilos == null) {
            return;
        }

        DialogPane panel = alerta.getDialogPane();
        if (TemaVisual.textoGrande()) {
            panel.getStyleClass().add("font-large");
        }
        String uri = hojaEstilos.toExternalForm();
        if (!panel.getStylesheets().contains(uri)) {
            panel.getStylesheets().add(uri);
        }
        URL temaOscuro = EstiloDialogos.class.getResource("/com/example/appeventos/css/estilos-oscuro.css");
        if (TemaVisual.esOscuro() && temaOscuro != null
                && !panel.getStylesheets().contains(temaOscuro.toExternalForm())) {
            panel.getStylesheets().add(temaOscuro.toExternalForm());
        }
    }
}
