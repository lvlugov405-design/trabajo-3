import java.util.Scanner;

public class FactoresPrimos{
	public static void main(String[] args){

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Ingrese el numero: ");
		int a = sc.nextInt();

		int numero = a;            
		int divisor = 2;

		System.out.println("Los factores primos de: "+a+" son: ");
		

		while(numero > 1){
			if(numero % divisor ==0){
				System.out.print(divisor + " ");
				numero = numero / divisor;
			}else{
				divisor++;
			}
		}			
	}
}