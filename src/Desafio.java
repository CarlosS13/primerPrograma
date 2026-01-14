import java.util.Scanner;

public class Desafio {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        String nombreUsuario = "Tony Stark";
        String tipoCuenta = "Corriente";
        double saldo = 2999.99;
        int eleccionUsuario = 0;

        System.out.printf("""
                ****************************************** 
                
                Nombre del cliente: %s
                Tipo de cuenta: %s
                Saldo disponible: %.2f$      
                
                ******************************************
                """, nombreUsuario, tipoCuenta, saldo);

        while ( eleccionUsuario != 9 ) {
            System.out.println("""
                    *** Escriba el numero de la operacion deseada ***
                    1 - Consultar saldo
                    2 - Retirar
                    3 - Depositar 
                    9 - Salir
                    """);
            eleccionUsuario = teclado.nextInt();

            if ( eleccionUsuario == 1 ) {
                System.out.println("Tu saldo actualizado es: " + saldo + "$");
            } else if ( eleccionUsuario == 2 ) {
                System.out.println("Cual es el valor que deseas retirar?");
                double valorRetiro = teclado.nextDouble();
                if ( valorRetiro > saldo ) {
                    System.out.println("Saldo insuficiente");
                } else {
                    saldo -= valorRetiro;
                    System.out.println("Saldo restante: " + saldo + "$");
                }
            } else if ( eleccionUsuario == 3 ) {
                System.out.println("Cual es el valor que deseas depositar?");
                double valorDeposito = teclado.nextDouble();
                saldo += valorDeposito;
                System.out.println("Tu nuevo saldo es: " + saldo + "$");
            } else if ( eleccionUsuario == 9 ) {
                System.out.println("Retire la tarjeta, gracias por utilizar nuestros servicios");
                break;
            } else {
                System.out.println("Opcion invalida, intenta nuevamente");
            }

//            Primero resolvi el codigo sin ver las clases de explicacion de la forma que me salio on if y luego al ver el metodo switch, decidi guardarlo como comentario ya que no lo conocia.
//            switch ( eleccionUsuario ) {
//                case 1:
//                    System.out.println("Tu saldo actualizado es: " + saldo + "$");
//                    break;
//                case 2:
//                    System.out.println("Cual es el valor que deseas retirar?");
//                    double valorRetiro = teclado.nextDouble();
//                    if ( valorRetiro > saldo ) {
//                        System.out.println("Saldo insuficiente");
//                    } else {
//                        saldo -= valorRetiro;
//                        System.out.println("Saldo restante: " + saldo + "$");
//                    }
//                    break;
//                case 3:
//                    System.out.println("Cual es el valor que deseas depositar?");
//                    double valorDeposito = teclado.nextDouble();
//                    saldo += valorDeposito;
//                    System.out.println("Tu nuevo saldo es: " + saldo + "$");
//                    break;
//                case 9:
//                    System.out.println("Retire la tarjeta, gracias por utilizar nuestros servicios");
//                    break;
//                default:
//                    System.out.println("Opcion invalida, intenta nuevamente");
//            }
        }
    }
}

