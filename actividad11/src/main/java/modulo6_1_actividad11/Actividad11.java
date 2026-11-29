package modulo6_1_actividad11;

import java.util.Scanner;

public class Actividad11 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
       int n = input.nextInt();

int suma = 0;

for (int i = 1; i <= n; i++) {
    int numero = input.nextInt();
    suma = suma + numero;
}

System.out.println("Suma: " + suma);

input.close();
    }
}
