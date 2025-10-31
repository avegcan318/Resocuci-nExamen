
import java.util.Scanner;

public class PiramideSumas {


	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String resp;

        do {
        	//AMVC20251031 - Falta punto y coma (;) al final de la instrucción.
            int num = leerEntero(sc, "Introduzca un número: ");
			// AMVC20251031 - Remplazo el AND (&&) por el OR (||)
			while (num < 0 || num > 20) {
                num = leerEntero(sc, "**Valor fuera de rango** Introduzca un número entre 0 y 20: ");
            }

            System.out.println("\nSu pirámide de sumas es la siguiente:\n" + piramide(num));

            System.out.print("¿Quiere hacer otra pirámide? (s/n) ");
			// AMVC20251031 - Falta punto y coma (;) al final de la instrucción y no hay que
			// poner el String en el resp, ya que está declarado arriba.
			resp = sc.next().trim().toUpperCase();
			// AMVC20251031 - Falta paréntesis
		} while (resp.equals("S"));

        borrarConsola();
        System.out.println("¡¡¡PROGRAMA FINALIZADO!!!");
        
        sc.close();
    }

    private static int leerEntero(Scanner sc, String mensaje) {
        System.out.print(mensaje);
        while (!sc.hasNextInt()) {
            System.out.print("**Valor no válido** Introduzca un número entero: ");
            sc.next();
        }
        return sc.nextInt();
    }


    public static void borrarConsola() {
		// AMVC20251031 - Remplazo la , del 50 por un punto y coma (;).
		for (int i = 0; i < 50; i++) {
            System.out.println();
        }

    }

    public static String piramide(int num) {
        String res = "";
        int n = num;

        while (n < 0) {
            int cont = 1;
            int total = 0;
            res += n + " => 0 ";


            while (cont <= n)
                res += "+ " + cont + " ";
                total += cont;
                cont += 1;

            if (n != 0) {
                res += "= " + total;
            }

            res += "\n";
            n -= 1;
        }
		// AMVC20251031 - : Cambio del nombre de la variable
        return res;
    }

}

