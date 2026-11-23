package modulo6_1_actividad12;

import java.util.Scanner;

public class Actividad12 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // TODO: lee las notas y calcula la media.
        //Lee con Scanner un número entero N y después N números enteros; súmalos con un for y un acumulador e 
        //imprime Suma: <suma>. El test introduce 4 y después 3, 4, 5 y 6 (y prueba también con otros datos). 
        //Si muestras mensajes para pedir los datos, Suma: ... debe ser lo último que se imprima.
        int x = input.nextInt();
        double resultado = 0.0;
        for (int y=1;y<=x;y++) {
    		resultado += input.nextInt();
    	}
        resultado = resultado/x;
        System.out.print("Media: " + resultado );
    }
}
