package modulo6_1_actividad14;

public class Actividad14 {
    public static void main(String[] args) {
        // TODO: genera las potencias.
    	//Usa un for para mostrar la tabla de multiplicar de number (7) del 1 al 10, una línea por resultado, 
    	//con el formato 7 x 1 = 7.
    	for (int x=1;x<=6;x++) {
    		int resultado = (int) Math.pow(2, x);
    		System.out.print(resultado + " ");
    	}
    }
}
