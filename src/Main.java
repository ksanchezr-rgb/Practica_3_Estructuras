import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        
        Scanner entrada = new Scanner(System.in);
        MinHeap monticulo = new MinHeap();
        int opcion;

        do {
            System.out.println("\n===== MENÚ MINHEAP =====");
            System.out.println("1. Insertar elemento");
            System.out.println("2. Eliminar mínimo");
            System.out.println("3. Consultar mínimo (peek)");
            System.out.println("4. Heapify (crear montículo desde arreglo)");
            System.out.println("5. Mostrar montículo");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = entrada.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Digite el número a insertar: ");
                    monticulo.insertar(entrada.nextInt());
                    System.out.println("Elemento insertado.");
                    break;

                case 2:
                    if (!monticulo.estaVacioPublico()) {
                        System.out.println("Mínimo eliminado: " + monticulo.eliminarMin());
                    } else {
                        System.out.println("El montículo está vacío.");
                    }
                    break;

                case 3:
                    if (!monticulo.estaVacioPublico()) {
                        System.out.println("El mínimo es: " + monticulo.peek());
                    } else {
                        System.out.println("El montículo está vacío.");
                    }
                    break;

                case 4:
                    System.out.print("¿Cuántos elementos tendrá el arreglo?: ");
                    int cantidad = entrada.nextInt();

                    if (cantidad < 0) {
                        System.out.println("La cantidad no puede ser negativa.");
                        break;
                    }

                    int[] arreglo = new int[cantidad];

                    for (int i = 0; i < cantidad; i++) {
                        System.out.print("Elemento " + (i + 1) + ": ");
                        arreglo[i] = entrada.nextInt();
                    }

                    monticulo.heapify(arreglo);
                    System.out.println("El arreglo se convirtió en un montículo mínimo.");
                    break;

                case 5:
                    System.out.print("Montículo actual: ");
                    monticulo.mostrarMonticulo();
                    break;

                case 6:
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }

        } while (opcion != 6);

        entrada.close();
    }
}
