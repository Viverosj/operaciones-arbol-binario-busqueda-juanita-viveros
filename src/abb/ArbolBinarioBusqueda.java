package abb;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class ArbolBinarioBusqueda {

    private Nodo raiz;

    public ArbolBinarioBusqueda() {
        raiz = null;
    }

    // ── estaVacio ──────────────────────────────────────────────
    public boolean estaVacio() {
        return raiz == null;
    }

    // ── Agregar dato ───────────────────────────────────────────
    public void agregar(int dato) {
        raiz = agregarRec(raiz, dato);
    }

    private Nodo agregarRec(Nodo nodo, int dato) {
        if (nodo == null) return new Nodo(dato);
        if (dato < nodo.dato)       nodo.izquierdo = agregarRec(nodo.izquierdo, dato);
        else if (dato > nodo.dato)  nodo.derecho   = agregarRec(nodo.derecho,   dato);
        return nodo;
    }

    // ── existeDato ────────────────────────────────────────────
    public boolean existeDato(int dato) {
        return existeRec(raiz, dato);
    }

    private boolean existeRec(Nodo nodo, int dato) {
        if (nodo == null) return false;
        if (dato == nodo.dato) return true;
        return dato < nodo.dato ? existeRec(nodo.izquierdo, dato) : existeRec(nodo.derecho, dato);
    }

    // ── Recorridos ────────────────────────────────────────────
    public List<Integer> inorden() {
        List<Integer> lista = new ArrayList<>();
        inordenRec(raiz, lista);
        return lista;
    }
    private void inordenRec(Nodo n, List<Integer> lista) {
        if (n == null) return;
        inordenRec(n.izquierdo, lista);
        lista.add(n.dato);
        inordenRec(n.derecho, lista);
    }

    public List<Integer> preorden() {
        List<Integer> lista = new ArrayList<>();
        preordenRec(raiz, lista);
        return lista;
    }
    private void preordenRec(Nodo n, List<Integer> lista) {
        if (n == null) return;
        lista.add(n.dato);
        preordenRec(n.izquierdo, lista);
        preordenRec(n.derecho, lista);
    }

    public List<Integer> postorden() {
        List<Integer> lista = new ArrayList<>();
        postordenRec(raiz, lista);
        return lista;
    }
    private void postordenRec(Nodo n, List<Integer> lista) {
        if (n == null) return;
        postordenRec(n.izquierdo, lista);
        postordenRec(n.derecho, lista);
        lista.add(n.dato);
    }

    // ── obtenerPeso (número de nodos) ─────────────────────────
    public int obtenerPeso() {
        return pesoRec(raiz);
    }
    private int pesoRec(Nodo n) {
        if (n == null) return 0;
        return 1 + pesoRec(n.izquierdo) + pesoRec(n.derecho);
    }

    // ── obtenerAltura ─────────────────────────────────────────
    public int obtenerAltura() {
        return alturaRec(raiz);
    }
    private int alturaRec(Nodo n) {
        if (n == null) return 0;
        return 1 + Math.max(alturaRec(n.izquierdo), alturaRec(n.derecho));
    }

    // ── obtenerNivel de un dato ───────────────────────────────
    public int obtenerNivel(int dato) {
        return nivelRec(raiz, dato, 1);
    }
    private int nivelRec(Nodo n, int dato, int nivel) {
        if (n == null) return -1;
        if (n.dato == dato) return nivel;
        int iz = nivelRec(n.izquierdo, dato, nivel + 1);
        return iz != -1 ? iz : nivelRec(n.derecho, dato, nivel + 1);
    }

    // ── contarHojas ───────────────────────────────────────────
    public int contarHojas() {
        return hojasRec(raiz);
    }
    private int hojasRec(Nodo n) {
        if (n == null) return 0;
        if (n.izquierdo == null && n.derecho == null) return 1;
        return hojasRec(n.izquierdo) + hojasRec(n.derecho);
    }

    // ── obtenerMenor ──────────────────────────────────────────
    public int obtenerMenor() {
        if (estaVacio()) throw new RuntimeException("Árbol vacío");
        Nodo n = raiz;
        while (n.izquierdo != null) n = n.izquierdo;
        return n.dato;
    }

    // ── obtenerNodoMayor ──────────────────────────────────────
    public int obtenerNodoMayor() {
        if (estaVacio()) throw new RuntimeException("Árbol vacío");
        Nodo n = raiz;
        while (n.derecho != null) n = n.derecho;
        return n.dato;
    }

    // ── obtenerNodoMenor ──────────────────────────────────────
    public int obtenerNodoMenor() {
        return obtenerMenor();
    }

    // ── imprimirAmplitud (BFS) ────────────────────────────────
    public List<Integer> imprimirAmplitud() {
        List<Integer> lista = new ArrayList<>();
        if (raiz == null) return lista;
        Queue<Nodo> cola = new LinkedList<>();
        cola.add(raiz);
        while (!cola.isEmpty()) {
            Nodo n = cola.poll();
            lista.add(n.dato);
            if (n.izquierdo != null) cola.add(n.izquierdo);
            if (n.derecho   != null) cola.add(n.derecho);
        }
        return lista;
    }

    // ── Eliminar dato ─────────────────────────────────────────
    public void eliminar(int dato) {
        raiz = eliminarRec(raiz, dato);
    }
    private Nodo eliminarRec(Nodo n, int dato) {
        if (n == null) return null;
        if (dato < n.dato)      { n.izquierdo = eliminarRec(n.izquierdo, dato); }
        else if (dato > n.dato) { n.derecho   = eliminarRec(n.derecho,   dato); }
        else {
            if (n.izquierdo == null) return n.derecho;
            if (n.derecho   == null) return n.izquierdo;
            Nodo min = n.derecho;
            while (min.izquierdo != null) min = min.izquierdo;
            n.dato   = min.dato;
            n.derecho = eliminarRec(n.derecho, min.dato);
        }
        return n;
    }

    // ── borrarArbol ───────────────────────────────────────────
    public void borrarArbol() {
        raiz = null;
    }

    // ── getter raíz (para dibujar) ────────────────────────────
    public Nodo getRaiz() {
        return raiz;
    }
}
