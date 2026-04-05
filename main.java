import java.util.Scanner;

public class main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese una cadena: ");
        String texto = sc.nextLine();

        // Crear objeto
        Cadena c = new Cadena(texto);

        // Llamar método
        CadenaPila cp = new CadenaPila();
        cp.invertirCadena(c);

        sc.close();
    }
}