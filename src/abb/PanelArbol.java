package abb;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class PanelArbol extends JPanel {

    private ArbolBinarioBusqueda arbol;
    private int nodoResaltado = Integer.MIN_VALUE;
    private static final int RADIO = 22;
    private static final int GAP_Y = 70;

    // Colores del tema verde/bosque
    private static final Color COLOR_NODO       = new Color(75, 35, 140);
    private static final Color COLOR_RESALTADO  = new Color(220, 160, 255);
    private static final Color COLOR_HOJA       = new Color(110, 55, 190);
    private static final Color COLOR_TEXTO      = Color.WHITE;
    private static final Color COLOR_LINEA      = new Color(160, 100, 220);
    private static final Color COLOR_FONDO      = new Color(18, 10, 30);

    private final Map<Nodo, Point> posiciones = new HashMap<>();

    public PanelArbol(ArbolBinarioBusqueda arbol) {
        this.arbol = arbol;
        setBackground(COLOR_FONDO);
        setPreferredSize(new Dimension(900, 450));
    }

    public void setNodoResaltado(int valor) {
        this.nodoResaltado = valor;
    }

    public void limpiarResaltado() {
        this.nodoResaltado = Integer.MIN_VALUE;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        posiciones.clear();

        if (arbol.getRaiz() == null) {
            g2.setColor(new Color(160, 100, 220));
            g2.setFont(new Font("Consolas", Font.ITALIC, 16));
            g2.drawString("[ Árbol vacío ]", getWidth() / 2 - 60, getHeight() / 2);
            return;
        }

        calcularPosiciones(arbol.getRaiz(), getWidth() / 2, 50, getWidth() / 4);
        dibujarAristas(g2, arbol.getRaiz());
        dibujarNodos(g2, arbol.getRaiz());
    }

    private void calcularPosiciones(Nodo nodo, int x, int y, int offset) {
        if (nodo == null) return;
        posiciones.put(nodo, new Point(x, y));
        calcularPosiciones(nodo.izquierdo, x - offset, y + GAP_Y, Math.max(offset / 2, 25));
        calcularPosiciones(nodo.derecho,   x + offset, y + GAP_Y, Math.max(offset / 2, 25));
    }

    private void dibujarAristas(Graphics2D g2, Nodo nodo) {
        if (nodo == null) return;
        Point p = posiciones.get(nodo);
        if (nodo.izquierdo != null) {
            Point pi = posiciones.get(nodo.izquierdo);
            g2.setColor(COLOR_LINEA);
            g2.setStroke(new BasicStroke(2f));
            g2.drawLine(p.x, p.y, pi.x, pi.y);
            dibujarAristas(g2, nodo.izquierdo);
        }
        if (nodo.derecho != null) {
            Point pd = posiciones.get(nodo.derecho);
            g2.setColor(COLOR_LINEA);
            g2.setStroke(new BasicStroke(2f));
            g2.drawLine(p.x, p.y, pd.x, pd.y);
            dibujarAristas(g2, nodo.derecho);
        }
    }

    private void dibujarNodos(Graphics2D g2, Nodo nodo) {
        if (nodo == null) return;
        Point p = posiciones.get(nodo);
        boolean esHoja = nodo.izquierdo == null && nodo.derecho == null;
        boolean resaltado = nodo.dato == nodoResaltado;

        // Sombra
        g2.setColor(new Color(0, 0, 0, 80));
        g2.fillOval(p.x - RADIO + 3, p.y - RADIO + 3, RADIO * 2, RADIO * 2);

        // Círculo del nodo
        Color colorBase = resaltado ? COLOR_RESALTADO : (esHoja ? COLOR_HOJA : COLOR_NODO);
        g2.setColor(colorBase);
        g2.fillOval(p.x - RADIO, p.y - RADIO, RADIO * 2, RADIO * 2);

        // Borde
        g2.setColor(resaltado ? new Color(230, 190, 255) : new Color(160, 100, 220));
        g2.setStroke(new BasicStroke(2f));
        g2.drawOval(p.x - RADIO, p.y - RADIO, RADIO * 2, RADIO * 2);

        // Texto
        g2.setColor(COLOR_TEXTO);
        g2.setFont(new Font("Consolas", Font.BOLD, 13));
        FontMetrics fm = g2.getFontMetrics();
        String txt = String.valueOf(nodo.dato);
        g2.drawString(txt, p.x - fm.stringWidth(txt) / 2, p.y + fm.getAscent() / 2 - 1);

        dibujarNodos(g2, nodo.izquierdo);
        dibujarNodos(g2, nodo.derecho);
    }
}
