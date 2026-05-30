import java.util.Scanner;

public class ejercicio_promedio {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int cont = 0;
        double suma = 0;

        while (cont < 5) { 
                System.out.println("ingrese un numero positivo ");
                int numero = scanner.nextInt();

                if (numero > 0 ) {
                    suma = suma + numero;
                    cont ++;
                }else {
                    System.out.println("el numero debe ser positivo");
                    continue;
                }
            }
            System.out.println("El promedio es: " + (suma / cont));
    }

}
