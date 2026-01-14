
public class Main {
    public static void main(String[] args) {
        System.out.println("Bienvenidos a mi sitio web de peliculas");
        System.out.println("Pelicula: Matrix");

        int fechaDeLanzamiento = 1999;
        boolean incluidoEnElPlan = true;
        double notaDeLaPelicula = 8.2;

        double media = (8.2 + 6.0 + 9.0) / 3;
        System.out.println(media);

        String sinopsis = """
                Matrix es una paradoja
                La mejor del fin del milenio
                Fue lanzada en:
                """ + fechaDeLanzamiento;
        System.out.println(sinopsis);

        int clasificacion = (int) (media / 2);
        System.out.println(clasificacion);


        int temperaturaCelcius = 33;
        double temperaturaFarenheit = ( temperaturaCelcius * 1.8 ) + 32;
        String mensaje = String.format("La temperatura de %d grados Celcius, es equivalente a %.2f grados Farenheit", temperaturaCelcius, temperaturaFarenheit);
        System.out.println(mensaje);

        int temperaturaCasting = (int) temperaturaFarenheit;
        System.out.println("Los grados Farenheit en numero entero es: " + temperaturaCasting);






        }
    }
