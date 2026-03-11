import java.util.*;

class ArbolBinario {

    NodoBinario raiz;

    public ArbolBinario(String valorRaiz) {
        raiz = new NodoBinario(valorRaiz);
    }

    public List<String> preOrden() {
        List<String> resultado = new ArrayList<>();
        preOrdenRec(raiz, resultado);
        return resultado;
    }

    private void preOrdenRec(NodoBinario nodo, List<String> resultado) {
        if (nodo != null) {
            resultado.add(nodo.valor);
            preOrdenRec(nodo.izquierdo, resultado);
            preOrdenRec(nodo.derecho, resultado);
        }
    }

    public List<String> inOrden() {
        List<String> resultado = new ArrayList<>();
        inOrdenRec(raiz, resultado);
        return resultado;
    }

    private void inOrdenRec(NodoBinario nodo, List<String> resultado) {
        if (nodo != null) {
            inOrdenRec(nodo.izquierdo, resultado);
            resultado.add(nodo.valor);
            inOrdenRec(nodo.derecho, resultado);
        }
    }

    public List<String> postOrden() {
        List<String> resultado = new ArrayList<>();
        postOrdenRec(raiz, resultado);
        return resultado;
    }

    private void postOrdenRec(NodoBinario nodo, List<String> resultado) {
        if (nodo != null) {
            postOrdenRec(nodo.izquierdo, resultado);
            postOrdenRec(nodo.derecho, resultado);
            resultado.add(nodo.valor);
        }
    }
}