package modulo6_1_actividad12;

import java.util.Scanner;

public class Actividad12 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
       int n = input.nextInt();

int suma = 0;

for (int i = 1; i <= n; i++) {
    int nota = input.nextInt();
    suma = suma + nota;
}

double media = (double) suma / n;

System.out.println("Media: " + media);

input.close();
    }
}
