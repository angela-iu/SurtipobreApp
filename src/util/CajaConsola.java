package util;

import javax.swing.JTextArea;

public class CajaConsola {

    private JTextArea area;

    public CajaConsola(
            JTextArea area
    ) {

        this.area = area;
    }

    public synchronized void escribir(
            String texto
    ) {

        area.append(texto + "\n");
    }
}