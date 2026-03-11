public class MainArbolBinario {
    public static void main(String[] args) {

        ArbolBinario arbol = new ArbolBinario("100");

        arbol.raiz.izquierdo = new NodoBinario("80");
        arbol.raiz.derecho = new NodoBinario("45");

        arbol.raiz.izquierdo.izquierdo = new NodoBinario("68");
        arbol.raiz.izquierdo.derecho = new NodoBinario("78");

        arbol.raiz.derecho.derecho = new NodoBinario("105");

        System.out.println("Preorden: " + arbol.preOrden());
        System.out.println("Inorden: " + arbol.inOrden());
        System.out.println("Postorden: " + arbol.postOrden());
    }
}