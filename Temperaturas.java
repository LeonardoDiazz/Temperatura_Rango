import java.util.Scanner;

public class Temperaturas {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Cantidad de temperaturas: ");
        int n = sc.nextInt();

        double[] temps = new double[n];

        for (int i = 0; i < n; i++) {
            temps[i] = sc.nextDouble();
        }

        double[] original = new double[n];
        for (int i = 0; i < n; i++) {
            original[i] = temps[i];
        }

        OrdenadorTemperaturas.insertionSort(temps);

        double min = temps[0];
        double max = temps[n - 1];
        double rango = max - min;

        double[] topAltas = new double[Math.min(3, n)];
        double[] topBajas = new double[Math.min(3, n)];

        int idx = 0;
        for (int i = n - 1; i >= 0 && idx < topAltas.length; i--) {
            topAltas[idx++] = temps[i];
        }

        idx = 0;
        for (int i = 0; i < topBajas.length; i++) {
            topBajas[i] = temps[i];
        }

        System.out.println("Original:");
        Imprimir.mostrar(original);

        System.out.println("Ordenado:");
        Imprimir.mostrar(temps);

        System.out.println("Mínima: " + min);
        System.out.println("Máxima: " + max);
        System.out.println("Rango: " + rango);

        System.out.print("3 más altas: ");
        Imprimir.mostrar(topAltas);

        System.out.print("3 más bajas: ");
        Imprimir.mostrar(topBajas);

        sc.close();
    }
}
