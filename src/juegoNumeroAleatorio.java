import java.util.Random;
import java.util.Scanner;

public class juegoNumeroAleatorio {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int numeroAleatorio = new Random().nextInt(100);
        int intentos = 1;

        while ( intentos <= 5 ) {
            System.out.println("Ingresa tu numero para adivinar");
            int numeroUsuario = teclado.nextInt();

            if ( numeroUsuario == numeroAleatorio){
                System.out.println("Acertaste el numero aleatorio en: " + intentos + " intentos");
                break;
            } else if ( numeroUsuario > numeroAleatorio ) {
                System.out.println("Fallaste, el numero aleatorio es menor");
                intentos++;
            } else {
                System.out.println("Fallaste, el numero aleatorio es mayor");
                intentos++;
            }

            if ( intentos == 6 ) {
                System.out.println("Lo siento, no conseguiste adivinarlo en el maximo de intentos");
            }
        }
    }
}
