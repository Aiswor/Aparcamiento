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

        s.close();
    }

    static void leerEstado(int[][] parking, Scanner s) {
        for (int planta = 0; planta < PLANTAS; planta++) {
            for (int plaza = 0; plaza < PLAZAS; plaza++) {
                parking[planta][plaza] = leerPlaza(s, planta, plaza);
            }
        }
    }
    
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
}