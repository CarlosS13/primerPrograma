public class Decisiones {
    public static void main(String[] args) {
        int fechaDeLanzamiento = 1999;
        boolean incluidoEnElPlan = true;
        double notaDeLaPelicula = 8.2;
        String tipoPlan = "standar";

        if ( fechaDeLanzamiento >= 2022 ) {
            System.out.println("Peliculas mas populares");
        } else {
            System.out.println("Pelicula retro que aun vale la pena ver");
        }


        if ( incluidoEnElPlan && tipoPlan.equals("plus") ) {
            System.out.println("Disfrute de su pelicula");
        } else {
            System.out.println("Tu plan no incluye esta pelicula");
        }


    }
}
