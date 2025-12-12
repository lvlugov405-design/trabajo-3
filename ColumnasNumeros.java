public class ColumnasNumeros{
	public static void main(String[] args){
		
		int ascendente = 1;
		int descendente = 100;

		System.out.println("Columna 1  Columna 2");
		
		while(ascendente <=100){
			System.out.println("    " + ascendente + "          " + descendente);
			ascendente++;
			descendente--;
		}
	}
}