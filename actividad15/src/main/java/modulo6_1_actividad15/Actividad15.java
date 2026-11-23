package modulo6_1_actividad15;

import java.util.Scanner;

public class Actividad15 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int suma = 0;
        //TODO: Sustituye las cuatro lecturas repetidas por un for que lea los 4 números con una única llamada 
        //a nextInt() dentro del bucle y los acumule. Imprime Total: <total>.
        for (int x = 0; x <4; x++) {
        	suma += input.nextInt();
        }
        System.out.println("Total: " + (suma));
        
        
    }
}
