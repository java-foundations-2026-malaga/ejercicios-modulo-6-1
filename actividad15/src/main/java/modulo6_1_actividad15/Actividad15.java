package modulo6_1_actividad15;

import java.util.Scanner;

public class Actividad15 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
      int total = 0;

for (int i = 1; i <= 4; i++) {
    int numero = input.nextInt();
    total = total + numero;
}

System.out.println("Total: " + total);

input.close();
    }
}
