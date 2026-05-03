package abb;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class VentanaPrincipal extends JFrame {

    // ── Modelo ────────────────────────────────────────────────
    private final ArbolBinarioBusqueda arbol = new ArbolBinarioBusqueda();

    // ── Colores ───────────────────────────────────────────────
    private static final Color C_FONDO       = new Color(18, 10, 30);
    private static final Color C_PANEL       = new Color(35, 20, 60);
    private static final Color C_PANEL2      = new Color(45, 25, 75);
    private static final Color C_VERDE       = new Color(180, 120, 255);
    private static final Color C_VERDE_OSCURO= new Color(90, 50, 150);
    private static final Color C_ACENTO      = new Color(220, 160, 255);
    private static final Color C_TEXTO       = new Color(225, 210, 245);
    private static final Color C_TEXTO_DIM   = new Color(150, 120, 180);
    private static final Color C_BTN_HOVER   = new Color(110, 60, 190);

    // ── Componentes ───────────────────────────────────────────
    private PanelArbol panelArbol;
    private JTextField campoDato;
    private JTextArea  areaResultado;
    private JLabel     lblEstado;

    public VentanaPrincipal() {
        super("Árbol Binario de Búsqueda — Visualizador");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1200, 750);
        setMinimumSize(new Dimension(900, 600));
        setLocationRelativeTo(null);
        getContentPane().setBackground(C_FONDO);
        setLayout(new BorderLayout(0, 0));

        construirUI();
        setVisible(true);
    }

    // ══════════════════════════════════════════════════════════
    //  UI
    // ══════════════════════════════════════════════════════════
    private void construirUI() {
        // ── Cabecera ──────────────────────────────────────────
        JPanel cabecera = new JPanel(new BorderLayout());
        cabecera.setBackground(new Color(12, 6, 22));
        cabecera.setBorder(BorderFactory.createEmptyBorder(14, 24, 14, 24));

        JLabel titulo = new JLabel("Árbol Binario de Búsqueda");
        titulo.setFont(new Font("Georgia", Font.BOLD, 22));
        titulo.setForeground(C_VERDE);

        JLabel subtitulo = new JLabel("Visualizador interactivo de operaciones");
        subtitulo.setFont(new Font("Consolas", Font.PLAIN, 12));
        subtitulo.setForeground(C_TEXTO_DIM);

        JPanel titulosPanel = new JPanel();
        titulosPanel.setLayout(new BoxLayout(titulosPanel, BoxLayout.Y_AXIS));
        titulosPanel.setOpaque(false);
        titulosPanel.add(titulo);
        titulosPanel.add(subtitulo);
        cabecera.add(titulosPanel, BorderLayout.WEST);

        lblEstado = new JLabel("Árbol vacío");
        lblEstado.setFont(new Font("Consolas", Font.ITALIC, 12));
        lblEstado.setForeground(C_ACENTO);
        cabecera.add(lblEstado, BorderLayout.EAST);

        add(cabecera, BorderLayout.NORTH);

        // ── Centro: árbol ─────────────────────────────────────
        panelArbol = new PanelArbol(arbol);
        JScrollPane scrollArbol = new JScrollPane(panelArbol);
        scrollArbol.setBorder(BorderFactory.createLineBorder(C_VERDE_OSCURO, 1));
        scrollArbol.getViewport().setBackground(new Color(18, 10, 30));
        scrollArbol.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollArbol.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        add(scrollArbol, BorderLayout.CENTER);

        // ── Panel derecho ─────────────────────────────────────
        JPanel panelDerecho = new JPanel(new BorderLayout(0, 8));
        panelDerecho.setBackground(C_FONDO);
        panelDerecho.setBorder(BorderFactory.createEmptyBorder(8, 6, 8, 8));
        panelDerecho.setPreferredSize(new Dimension(270, 0));

        // Entrada
        JPanel panelEntrada = crearPanelEntrada();
        panelDerecho.add(panelEntrada, BorderLayout.NORTH);

        // Botones de operaciones
        JPanel panelOps = crearPanelOperaciones();
        JScrollPane scrollOps = new JScrollPane(panelOps);
        scrollOps.setBorder(null);
        scrollOps.setOpaque(false);
        scrollOps.getViewport().setOpaque(false);
        panelDerecho.add(scrollOps, BorderLayout.CENTER);

        // Área de resultados
        JPanel panelRes = crearPanelResultados();
        panelDerecho.add(panelRes, BorderLayout.SOUTH);

        add(panelDerecho, BorderLayout.EAST);
    }

    private JPanel crearPanelEntrada() {
        JPanel p = new JPanel(new BorderLayout(4, 4));
        p.setBackground(C_PANEL);
        p.setBorder(new CompoundBorder(
                BorderFactory.createLineBorder(C_VERDE_OSCURO),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)));

        JLabel lbl = new JLabel("Valor:");
        lbl.setForeground(C_TEXTO);
        lbl.setFont(new Font("Consolas", Font.BOLD, 13));

        campoDato = new JTextField();
        campoDato.setBackground(new Color(12, 6, 22));
        campoDato.setForeground(C_VERDE);
        campoDato.setCaretColor(C_VERDE);
        campoDato.setFont(new Font("Consolas", Font.BOLD, 15));
        campoDato.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(C_VERDE_OSCURO),
                BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        campoDato.addActionListener(e -> ejecutarAgregar());

        p.add(lbl, BorderLayout.WEST);
        p.add(campoDato, BorderLayout.CENTER);
        return p;
    }

    private JPanel crearPanelOperaciones() {
        JPanel p = new JPanel();
        p.setBackground(C_PANEL2);
        p.setLayout(new GridLayout(0, 1, 4, 4));
        p.setBorder(BorderFactory.createEmptyBorder(6, 0, 6, 0));

        // Definición: [etiqueta, descripción, acción]
        Object[][] ops = {
            {"estaVacio()",        "Verifica si el árbol está vacío",      (Runnable) this::ejecutarEstaVacio},
            {"agregar(dato)",      "Inserta un dato en el árbol",          (Runnable) this::ejecutarAgregar},
            {"existeDato(dato)",   "Busca si existe un valor",             (Runnable) this::ejecutarExisteDato},
            {"── RECORRIDOS ──",  null, null},
            {"inorden()",          "Izq → Raíz → Der",                     (Runnable) this::ejecutarInorden},
            {"preorden()",         "Raíz → Izq → Der",                     (Runnable) this::ejecutarPreorden},
            {"postorden()",        "Izq → Der → Raíz",                     (Runnable) this::ejecutarPostorden},
            {"imprimirAmplitud()", "Nivel por nivel (BFS)",                (Runnable) this::ejecutarAmplitud},
            {"── MÉTRICAS ──",   null, null},
            {"obtenerPeso()",      "Número total de nodos",                (Runnable) this::ejecutarPeso},
            {"obtenerAltura()",    "Altura del árbol",                     (Runnable) this::ejecutarAltura},
            {"obtenerNivel(dato)", "Nivel de un nodo específico",          (Runnable) this::ejecutarNivel},
            {"contarHojas()",      "Cantidad de hojas",                    (Runnable) this::ejecutarHojas},
            {"obtenerMenor()",     "El valor mínimo del árbol",            (Runnable) this::ejecutarMenor},
            {"obtenerNodoMayor()", "El valor máximo del árbol",            (Runnable) this::ejecutarMayor},
            {"── MODIFICAR ──",  null, null},
            {"eliminar(dato)",     "Elimina un nodo",                      (Runnable) this::ejecutarEliminar},
            {"borrarArbol()",      "Destruye todo el árbol",               (Runnable) this::ejecutarBorrar},
        };

        for (Object[] op : ops) {
            String etiqueta = (String) op[0];
            Runnable accion = (Runnable) op[2];

            if (accion == null) {
                // Separador de sección
                JLabel sep = new JLabel(etiqueta, SwingConstants.CENTER);
                sep.setForeground(C_ACENTO);
                sep.setFont(new Font("Consolas", Font.BOLD, 11));
                sep.setOpaque(true);
                sep.setBackground(new Color(55, 30, 90));
                sep.setBorder(BorderFactory.createEmptyBorder(3, 0, 3, 0));
                p.add(sep);
            } else {
                JButton btn = crearBoton(etiqueta, accion);
                p.add(btn);
            }
        }

        return p;
    }

    private JButton crearBoton(String texto, Runnable accion) {
        JButton btn = new JButton(texto) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color bg = getModel().isPressed()  ? C_VERDE_OSCURO
                         : getModel().isRollover() ? C_BTN_HOVER
                         : C_PANEL;
                g2.setColor(bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.setColor(C_VERDE_OSCURO);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 8, 8);
                super.paintComponent(g);
                g2.dispose();
            }
        };
        btn.setFont(new Font("Consolas", Font.BOLD, 12));
        btn.setForeground(C_TEXTO);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));
        btn.addActionListener(e -> accion.run());
        return btn;
    }

    private JPanel crearPanelResultados() {
        JPanel p = new JPanel(new BorderLayout(4, 4));
        p.setBackground(C_PANEL);
        p.setBorder(new CompoundBorder(
                BorderFactory.createLineBorder(C_VERDE_OSCURO),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)));
        p.setPreferredSize(new Dimension(0, 180));

        JLabel lbl = new JLabel("Resultado");
        lbl.setFont(new Font("Consolas", Font.BOLD, 12));
        lbl.setForeground(C_ACENTO);

        areaResultado = new JTextArea();
        areaResultado.setFont(new Font("Consolas", Font.PLAIN, 12));
        areaResultado.setBackground(new Color(12, 6, 22));
        areaResultado.setForeground(C_VERDE);
        areaResultado.setLineWrap(true);
        areaResultado.setWrapStyleWord(true);
        areaResultado.setEditable(false);
        areaResultado.setBorder(BorderFactory.createEmptyBorder(4, 6, 4, 6));

        JScrollPane scroll = new JScrollPane(areaResultado);
        scroll.setBorder(BorderFactory.createLineBorder(C_VERDE_OSCURO));

        p.add(lbl, BorderLayout.NORTH);
        p.add(scroll, BorderLayout.CENTER);
        return p;
    }

    // ══════════════════════════════════════════════════════════
    //  HELPERS
    // ══════════════════════════════════════════════════════════
    private void mostrarResultado(String msg) {
        areaResultado.setText(msg);
    }

    private void actualizarEstado() {
        if (arbol.estaVacio()) {
            lblEstado.setText("Árbol vacío");
        } else {
            lblEstado.setText("Nodos: " + arbol.obtenerPeso() + "  Altura: " + arbol.obtenerAltura());
        }
        panelArbol.limpiarResaltado();
        panelArbol.repaint();
    }

    private int leerDato() {
        String txt = campoDato.getText().trim();
        if (txt.isEmpty()) throw new IllegalArgumentException("El campo de valor está vacío.");
        return Integer.parseInt(txt);
    }

    private void ejecutarConDato(java.util.function.IntConsumer accion) {
        try {
            int v = leerDato();
            accion.accept(v);
        } catch (NumberFormatException ex) {
            mostrarResultado("⚠ Ingresa un número entero válido.");
        } catch (Exception ex) {
            mostrarResultado("⚠ " + ex.getMessage());
        }
    }

    // ══════════════════════════════════════════════════════════
    //  ACCIONES
    // ══════════════════════════════════════════════════════════
    private void ejecutarEstaVacio() {
        mostrarResultado("estaVacio() → " + arbol.estaVacio());
    }

    private void ejecutarAgregar() {
        ejecutarConDato(v -> {
            arbol.agregar(v);
            actualizarEstado();
            mostrarResultado("agregar(" + v + ") → Nodo insertado correctamente.");
        });
    }

    private void ejecutarExisteDato() {
        ejecutarConDato(v -> {
            boolean existe = arbol.existeDato(v);
            panelArbol.setNodoResaltado(existe ? v : Integer.MIN_VALUE);
            panelArbol.repaint();
            mostrarResultado("existeDato(" + v + ") → " + existe
                    + (existe ? "\n✔ El valor " + v + " se encuentra en el árbol." : "\n✘ No encontrado."));
        });
    }

    private void ejecutarInorden() {
        List<Integer> lista = arbol.inorden();
        mostrarResultado("inorden() → Izq → Raíz → Der\n" + lista);
    }

    private void ejecutarPreorden() {
        List<Integer> lista = arbol.preorden();
        mostrarResultado("preorden() → Raíz → Izq → Der\n" + lista);
    }

    private void ejecutarPostorden() {
        List<Integer> lista = arbol.postorden();
        mostrarResultado("postorden() → Izq → Der → Raíz\n" + lista);
    }

    private void ejecutarAmplitud() {
        List<Integer> lista = arbol.imprimirAmplitud();
        mostrarResultado("imprimirAmplitud() → BFS nivel a nivel\n" + lista);
    }

    private void ejecutarPeso() {
        mostrarResultado("obtenerPeso() → " + arbol.obtenerPeso() + " nodos en total.");
    }

    private void ejecutarAltura() {
        mostrarResultado("obtenerAltura() → " + arbol.obtenerAltura() + " niveles de profundidad.");
    }

    private void ejecutarNivel() {
        ejecutarConDato(v -> {
            int nivel = arbol.obtenerNivel(v);
            panelArbol.setNodoResaltado(nivel != -1 ? v : Integer.MIN_VALUE);
            panelArbol.repaint();
            if (nivel == -1) mostrarResultado("obtenerNivel(" + v + ") → Nodo no encontrado.");
            else             mostrarResultado("obtenerNivel(" + v + ") → Nivel " + nivel);
        });
    }

    private void ejecutarHojas() {
        mostrarResultado("contarHojas() → " + arbol.contarHojas() + " hoja(s) en el árbol.");
    }

    private void ejecutarMenor() {
        try {
            int m = arbol.obtenerNodoMenor();
            panelArbol.setNodoResaltado(m);
            panelArbol.repaint();
            mostrarResultado("obtenerNodoMenor() → " + m);
        } catch (Exception e) { mostrarResultado("⚠ " + e.getMessage()); }
    }

    private void ejecutarMayor() {
        try {
            int m = arbol.obtenerNodoMayor();
            panelArbol.setNodoResaltado(m);
            panelArbol.repaint();
            mostrarResultado("obtenerNodoMayor() → " + m);
        } catch (Exception e) { mostrarResultado("⚠ " + e.getMessage()); }
    }

    private void ejecutarEliminar() {
        ejecutarConDato(v -> {
            if (!arbol.existeDato(v)) {
                mostrarResultado("⚠ El valor " + v + " no existe en el árbol.");
                return;
            }
            arbol.eliminar(v);
            actualizarEstado();
            mostrarResultado("eliminar(" + v + ") → Nodo eliminado correctamente.");
        });
    }

    private void ejecutarBorrar() {
        int resp = JOptionPane.showConfirmDialog(this,
                "¿Borrar el árbol completo?", "Confirmar",
                JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (resp == JOptionPane.YES_OPTION) {
            arbol.borrarArbol();
            actualizarEstado();
            mostrarResultado("borrarArbol() → Árbol eliminado.");
        }
    }

    // ══════════════════════════════════════════════════════════
    //  MAIN
    // ══════════════════════════════════════════════════════════
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventana = new VentanaPrincipal();
            // Insertar valores de demostración
            for (int v : new int[]{55, 29, 65, 22, 41, 62, 80, 10, 25}) {
                ventana.arbol.agregar(v);
            }
            ventana.actualizarEstado();
            ventana.mostrarResultado("¡Bienvenido!\nSe cargaron 9 nodos de ejemplo.\nEscribe un número y usa los botones →");
        });
    }
}
