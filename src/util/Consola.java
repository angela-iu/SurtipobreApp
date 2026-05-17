package util;

import javax.swing.JTextArea;

public class Consola {

    private static JTextArea txtArea;

    public static void setTxtArea(
            JTextArea area
    ) {

        txtArea = area;
    }

    public static synchronized void escribir(
            String texto
    ) {

        if (txtArea != null) {

            txtArea.append(texto + "\n");
        }
    }
}