import java.util.Stack;

public class CadenaPila {

    public void invertirCadena(Cadena c) {

        Stack<Character> pila = new Stack<>();

        String texto = c.getTexto();

        // Contar caracteres
        int cantidad = texto.length();

        // Meter caracteres a la pila
        for (int i = 0; i < texto.length(); i++) {
            pila.push(texto.charAt(i));
        }

        // Sacar e invertir
        StringBuilder invertida = new StringBuilder();

        while (!pila.isEmpty()) {
            invertida.append(pila.pop());
        }

        // Mostrar resultados
        System.out.println("Cadena original: " + texto);
        System.out.println("Cadena invertida: " + invertida);
        System.out.println("Cantidad de caracteres: " + cantidad);
    }
}
