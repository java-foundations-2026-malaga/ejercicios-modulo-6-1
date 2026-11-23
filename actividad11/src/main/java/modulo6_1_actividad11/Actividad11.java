package modulo6_1_actividad11;

import java.util.Scanner;

public class Actividad11 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // TODO: lee N valores y calcula la suma.
        //Lee con Scanner un número entero N y después N números enteros; súmalos con un for y un acumulador e 
        //imprime Suma: <suma>. El test introduce 4 y después 3, 4, 5 y 6 (y prueba también con otros datos). 
        //Si muestras mensajes para pedir los datos, Suma: ... debe ser lo último que se imprima.
        int x = input.nextInt();
        int resultado = 0;
        for (int y=1;y<=x;y++) {
    		resultado += input.nextInt();
    	}
        System.out.print("Suma: " + resultado );
    }
}
