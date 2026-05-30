import java.util.Scanner;
public class Ahorcado {

    
    static String[] palabras = {
        "programacion", "computadora", "algoritmo", "variable",
        "teclado", "pantalla", "internet", "java", "compilador", "funcion"
    };

    
    static String[] dibujo = {
        
        "  +---+\n  |   |\n      |\n      |\n      |\n      |\n=========",
        
        "  +---+\n  |   |\n  O   |\n      |\n      |\n      |\n=========",
        
        "  +---+\n  |   |\n  O   |\n  |   |\n      |\n      |\n=========",

        "  +---+\n  |   |\n  O   |\n /|   |\n      |\n      |\n=========",
        
        "  +---+\n  |   |\n  O   |\n /|\\  |\n      |\n      |\n=========",
        
        "  +---+\n  |   |\n  O   |\n /|\\  |\n /    |\n      |\n=========",
        
        "  +---+\n  |   |\n  O   |\n /|\\  |\n / \\  |\n      |\n========="
    };

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean jugarDeNuevo = true;

        System.out.println("╔══════════════════════════╗");
        System.out.println("║   JUEGO DEL AHORCADO     ║");
        System.out.println("╚══════════════════════════╝");

        while (jugarDeNuevo) {
            jugar(scanner);

            System.out.print("\n¿Quieres jugar de nuevo? (s/n): ");
            String respuesta = scanner.next().toLowerCase();
            jugarDeNuevo = respuesta.equals("s");
        }

        System.out.println("\n¡Hasta luego! 👋");
        scanner.close();
    }

    static void jugar(Scanner scanner) {
        
        String palabra = palabras[(int)(Math.random() * palabras.length)];
        char[] letrasAdivinadas = new char[palabra.length()];
        for (int i = 0; i < letrasAdivinadas.length; i++) {
            letrasAdivinadas[i] = '_';
        }

        int intentosFallidos = 0;
        int maxIntentos = 6;
        String letrasUsadas = "";
        boolean gano = false;

    
        while (intentosFallidos < maxIntentos) {

            
            System.out.println("\n" + dibujo[intentosFallidos]);
            System.out.println("\nPalabra: " + mostrarPalabra(letrasAdivinadas));
            System.out.println("Intentos restantes: " + (maxIntentos - intentosFallidos));
            System.out.println("Letras usadas: " + letrasUsadas);

            
            if (estaCompleta(letrasAdivinadas)) {
                gano = true;
                break;
            }

    
            System.out.print("\nIngresa una letra: ");
            String entrada = scanner.next().toLowerCase();

            
            if (entrada.length() != 1 || !Character.isLetter(entrada.charAt(0))) {
                System.out.println("⚠ Por favor ingresa solo una letra.");
                continue;
            }

            char letra = entrada.charAt(0);

            
            if (letrasUsadas.contains(String.valueOf(letra))) {
                System.out.println("⚠ Ya usaste esa letra, intenta con otra.");
                continue;
            }

        
            letrasUsadas += letra + " ";

        
            boolean acierto = false;
            for (int i = 0; i < palabra.length(); i++) {
                if (palabra.charAt(i) == letra) {
                    letrasAdivinadas[i] = letra;
                    acierto = true;
                }
            }

            if (acierto) {
                System.out.println("✓ ¡Bien! La letra '" + letra + "' está en la palabra.");
            } else {
                intentosFallidos++;
                System.out.println("✗ La letra '" + letra + "' no está en la palabra.");
            }
        }


        System.out.println("\n" + dibujo[intentosFallidos]);
        if (gano) {
            System.out.println("\n🎉 ¡GANASTE! La palabra era: " + palabra.toUpperCase());
        } else {
            System.out.println("\n💀 ¡PERDISTE! La palabra era: " + palabra.toUpperCase());
        }
    }

    
    static String mostrarPalabra(char[] letras) {
        String resultado = "";
        for (char c : letras) {
            resultado += c + " ";
        }
        return resultado.trim();
    }

    
    static boolean estaCompleta(char[] letras) {
        for (char c : letras) {
            if (c == '_') return false;
        }
        return true;
    }
}
