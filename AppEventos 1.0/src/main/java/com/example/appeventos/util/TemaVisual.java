package com.example.appeventos.util;

import javafx.scene.Scene;

/** Gestiona la hoja de estilo activa de la interfaz. */
public final class TemaVisual {

    private static final String TEMA_CLARO = "/com/example/appeventos/css/estilos.css";
    private static final String TEMA_OSCURO = "/com/example/appeventos/css/estilos-oscuro.css";
    private static boolean oscuro;
    private static boolean textoGrande;

    private TemaVisual() {
    }

    public static void aplicar(Scene escena, boolean usarOscuro) {
        String claro = TemaVisual.class.getResource(TEMA_CLARO).toExternalForm();
        String dark = TemaVisual.class.getResource(TEMA_OSCURO).toExternalForm();
        escena.getStylesheets().removeAll(claro, dark);
        escena.getStylesheets().add(claro);
        oscuro = usarOscuro;
        if (oscuro) {
            escena.getStylesheets().add(dark);
        }
    }

    public static boolean alternar(Scene escena) {
        aplicar(escena, !oscuro);
        return oscuro;
    }

    public static boolean esOscuro() {
        return oscuro;
    }

    public static boolean alternarTexto(Scene escena) {
        textoGrande = !textoGrande;
        escena.getRoot().getStyleClass().remove("font-large");
        if (textoGrande) {
            escena.getRoot().getStyleClass().add("font-large");
        }
        return textoGrande;
    }

    public static boolean textoGrande() {
        return textoGrande;
    }
}
