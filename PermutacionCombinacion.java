import java.util.Scanner;

public class PermutacionCombinacion{
	public static void main(String[] args){
	
		Scanner sc = new Scanner (System.in);

		System.out.println("Ingrese el primer numero: ");
			int a = sc.nextInt();

		System.out.println("Ingrese el segundo numero: ");
			int b = sc.nextInt();

		int factoriala = 1;
		int factorialb = 1;
		int factorialab = 1;	
		
		if(a < b){
			int cambio = a;
			a = b;
			b = cambio;

		}

		int i = 1;
	
		while(i <= a){
			factoriala = factoriala * i;
			i++;
		}

		int j = 1;
	
		while(j <= b){
			factorialb = factorialb *j;
			j++;
		}
		
		int ab = a-b;
		int k = 1;
	
		while(k <= ab){
			factorialab = factorialab *k;
			k++;
		}
		
		int permutacion = factoriala / factorialab;
		int combinacion = factoriala / (factorialb * factorialab);

		System.out.println("La permutación de los dos números es: " + permutacion);
		System.out.println("La combinacion de los dos números es: " + combinacion);	

	}

}