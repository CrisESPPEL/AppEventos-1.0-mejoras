package com.example.appeventos.util;

import javafx.animation.FadeTransition;
import javafx.animation.ParallelTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.TranslateTransition;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.input.MouseEvent;
import javafx.util.Duration;

import java.util.Map;
import java.util.WeakHashMap;

/** Animaciones breves de presentación para controles y cambios de vista. */
public final class Microanimaciones {

    private static final Map<Node, ScaleTransition> ESCALADOS_ACTIVOS = new WeakHashMap<>();
    private static final Object HOVER_APLICADO = new Object();

    private Microanimaciones() {
    }

    /** Registra un efecto hover suave en los componentes visuales de una vista. */
    public static void aplicarHover(Node nodo) {
        if (nodo == null) {
            return;
        }

        double escala = escalaHover(nodo);
        if (escala > 1.0 && !nodo.getProperties().containsKey(HOVER_APLICADO)) {
            nodo.getProperties().put(HOVER_APLICADO, Boolean.TRUE);
            nodo.addEventHandler(MouseEvent.MOUSE_ENTERED, evento -> animarEscala(nodo, escala));
            nodo.addEventHandler(MouseEvent.MOUSE_EXITED, evento -> animarEscala(nodo, 1.0));
        }

        if (nodo instanceof Parent padre) {
            for (Node hijo : padre.getChildrenUnmodifiable()) {
                aplicarHover(hijo);
            }
        }
    }

    /** Presenta una vista nueva con un fundido y un desplazamiento corto. */
    public static void animarEntrada(Node nodo) {
        nodo.setOpacity(0);
        nodo.setTranslateY(7);

        FadeTransition fundido = new FadeTransition(Duration.millis(190), nodo);
        fundido.setFromValue(0);
        fundido.setToValue(1);

        TranslateTransition desplazamiento = new TranslateTransition(Duration.millis(190), nodo);
        desplazamiento.setFromY(7);
        desplazamiento.setToY(0);

        new ParallelTransition(fundido, desplazamiento).play();
    }

    private static double escalaHover(Node nodo) {
        if (tieneClase(nodo, "category-card")) {
            return 1.025;
        }
        if (tieneClase(nodo, "primary-button", "secondary-button", "menu-button", "modalidad-opcion", "accessibility-toggle")) {
            return 1.018;
        }
        if (tieneClase(nodo, "text-field", "combo-box", "date-picker", "spinner", "text-area")) {
            return 1.008;
        }
        return 1.0;
    }

    private static boolean tieneClase(Node nodo, String... clases) {
        for (String clase : clases) {
            if (nodo.getStyleClass().contains(clase)) {
                return true;
            }
        }
        return false;
    }

    private static void animarEscala(Node nodo, double escala) {
        ScaleTransition anterior = ESCALADOS_ACTIVOS.remove(nodo);
        if (anterior != null) {
            anterior.stop();
        }

        ScaleTransition transicion = new ScaleTransition(Duration.millis(125), nodo);
        transicion.setToX(escala);
        transicion.setToY(escala);
        transicion.setOnFinished(evento -> ESCALADOS_ACTIVOS.remove(nodo, transicion));
        ESCALADOS_ACTIVOS.put(nodo, transicion);
        transicion.play();
    }
}
