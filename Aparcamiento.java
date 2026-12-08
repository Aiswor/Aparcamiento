import java.util.Scanner;

public class Aparcamiento {

    static final int PLANTAS = 3;
    static final int PLAZAS = 5;
    static final int LIBRE = 0;
    static final int OCUPADA = 1;

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        int[][] parking = new int[PLANTAS][PLAZAS];
        leerEstado(parking, s);
        mostrarPlantas(parking);
        mostrarTotales(parking);

        s.close();
    }

    // Pide el estado de todas las plazas
    static void leerEstado(int[][] parking, Scanner s) {
        for (int planta = 0; planta < PLANTAS; planta++) {
            for (int plaza = 0; plaza < PLAZAS; plaza++) {
                parking[planta][plaza] = leerPlaza(s, planta, plaza);
            }
        }
    }

    // Pide una plaza y repite hasta que sea 0 o 1
    static int leerPlaza(Scanner s, int planta, int plaza) {
        while (true) {
            System.out.print("Planta " + (planta + 1) + ", plaza " + (plaza + 1) + " (0 = libre, 1 = ocupada): ");
            if (s.hasNextInt()) {
                int valor = s.nextInt();
                if (valor == LIBRE || valor == OCUPADA) {
                    return valor;
                }
            } else {
                s.next(); // descarta lo que no es un número
            }
            System.out.println("  Valor no válido. Introduce 0 o 1.");
        }
    }

    // Cuenta las plazas libres de una planta
    static int contarLibres(int[] planta) {
        int libres = 0;
        for (int plaza : planta) {
            if (plaza == LIBRE) {
                libres++;
            }
        }
        return libres;
    }

    // Muestra cada planta con sus plazas y cuántas libres tiene
    static void mostrarPlantas(int[][] parking) {
        System.out.println("\n=== Estado del aparcamiento ===");
        for (int planta = 0; planta < PLANTAS; planta++) {
            System.out.print("Planta " + (planta + 1) + ": ");
            for (int plaza = 0; plaza < PLAZAS; plaza++) {
                System.out.print(parking[planta][plaza] == LIBRE ? "[ ]" : "[X]");
            }
            System.out.println("  -> " + contarLibres(parking[planta]) + " plazas libres");
        }
    }

    // Muestra el total de plazas libres y ocupadas de todo el aparcamiento
    static void mostrarTotales(int[][] parking) {
        int libres = 0;
        for (int[] planta : parking) {
            libres += contarLibres(planta);
        }
        int ocupadas = PLANTAS * PLAZAS - libres;
        System.out.println("\nTotal libres: " + libres);
        System.out.println("Total ocupadas: " + ocupadas);
    }
}
