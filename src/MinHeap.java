import java.util.ArrayList;

public class MinHeap {

    private ArrayList<Integer> monticulo;

    public MinHeap() {
        monticulo = new ArrayList<>();
    }

    private boolean estaVacio() {
        return monticulo.isEmpty();
    }

    private int getIzq(int i) {
        return (2 * i) + 1;
    }

    private int getDer(int i) {
        return (2 * i) + 2;
    }

    private int getPadre(int i) {
        return (i - 1) / 2;
    }

    public void insertar(int nodo) {
        monticulo.add(nodo);
        upHeapify(monticulo.size() - 1);
    }

    private void upHeapify(int i) {
        if (i > 0) {
            int padre = getPadre(i);

            if (monticulo.get(i) < monticulo.get(padre)) {
                intercambiar(i, padre);
                upHeapify(padre);
            }
        }
    }

    public int eliminarMin() {
        if (estaVacio()) {
            System.out.println("El montículo está vacío.");
            return -1;
        }

        int minimo = monticulo.get(0);

        if (monticulo.size() == 1) {
            monticulo.remove(0);
        } else {
            monticulo.set(0, monticulo.remove(monticulo.size() - 1));
            downHeapify(0);
        }

        return minimo;
    }

    private void downHeapify(int i) {
        int izquierdo = getIzq(i);
        int derecho = getDer(i);
        int menor = i;

        if (izquierdo < monticulo.size()
                && monticulo.get(izquierdo) < monticulo.get(menor)) {
            menor = izquierdo;
        }

        if (derecho < monticulo.size()
                && monticulo.get(derecho) < monticulo.get(menor)) {
            menor = derecho;
        }

        if (menor != i) {
            intercambiar(i, menor);
            downHeapify(menor);
        }
    }

    public int peek() {
        if (estaVacio()) {
            System.out.println("El montículo está vacío.");
            return -1;
        }
        return monticulo.get(0);
    }

    public void heapify(int[] arreglo) {
        monticulo.clear();

        for (int valor : arreglo) {
            monticulo.add(valor);
        }

        for (int i = (monticulo.size() / 2) - 1; i >= 0; i--) {
            downHeapify(i);
        }
    }

    private void intercambiar(int i, int j) {
        int temporal = monticulo.get(i);
        monticulo.set(i, monticulo.get(j));
        monticulo.set(j, temporal);
    }

    public void mostrarMonticulo() {
        System.out.println(monticulo);
    }

    public boolean estaVacioPublico() {
        return estaVacio();
    }
}
