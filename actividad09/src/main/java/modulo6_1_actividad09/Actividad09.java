package modulo6_1_actividad09;

public class Actividad09 {
    public static void main(String[] args) {
        // TODO: calcula los cuadrados.
    	//Usa un for del 1 al 5 e imprime cada número y su cuadrado (calculado a partir del contador) 
    	//con el formato n -> cuadrado, uno por línea.
    	for (int i = 1; i <= 5; i++) {
    		int resultado = (int) Math.pow(i,2);
            System.out.println(i+"-> "+ resultado);
        }
    }
}
