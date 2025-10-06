import java.util.Scanner;


public class Rabasa {
    public static void main(String[] args) {

        int altura = 0, resta;
        double peso, resta2, peso_min;
        final int ALTURA_MIN = 140, ALTUTA_MAX = 230, PESO_MAX = 120;
        boolean seg = true;

        Scanner teclado = new Scanner(System.in);

        System.out.println("BIENVENIDO AL RATÓN JUGUETÓN");

        System.out.println("Introduce tu altura en cm");
        altura = teclado.nextInt();

        if (altura > ALTUTA_MAX || altura <= 0) {
            System.out.println("ERROR DE LECTURA. BAJA DE LA BÁSCULA Y VUELVE A SUBIR…");
            seg = false;

        } else if (altura < ALTURA_MIN) {
            System.out.println("LO SIENTO, NO PUEDES MONTAR EN LA ATRACCIÓN");
            resta = ALTURA_MIN - altura;
            System.out.println("Te quedan " + resta + " cm para poder subir.");
            seg = false;
        }

        if (seg == true) {

        System.out.println("Introduce tu peso en XX,X");
        peso = teclado.nextDouble();

        peso_min = (altura * 2) / 8.0;

        if (peso > PESO_MAX) {

            resta2 = peso - PESO_MAX;

            System.out.println("Te sobran " + resta2 + " para subir");
            seg=false;
        } else if (peso_min > peso) {

            System.out.println("Te faltan " + peso_min + " para subir");
            seg=false;
        } else if (seg==true) {
            System.out.println("Pesas " + peso + " kg. Peso minimo calculado: " + peso_min + " kg.");
            System.out.println("¡¡SUBE A LA ATRACCIÓN!!");
        }

        }
    }

}
