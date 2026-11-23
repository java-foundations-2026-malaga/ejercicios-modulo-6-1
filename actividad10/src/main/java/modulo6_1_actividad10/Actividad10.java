package modulo6_1_actividad10;

public class Actividad10 {
    public static void main(String[] args) {
        // TODO: suma del 1 al 10.
    	//Usa un for y una variable acumuladora para sumar los números del 1 al 10 e imprime Suma: <suma>.
    	int resultado = 0;
        for (int y=1;y<=10;y++) {
    		resultado += y;
    	}
        System.out.print("Suma: " + resultado );
    }
}
