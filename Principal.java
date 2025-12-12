public class Principal{
	public static void main(String args[]){
	System.out.println("\n************************************ INVENTARIO ***************************************************\n");
	
	System.out.println();
	
	Inventario Azucar = new Inventario(50, 10, "Con existencias" , "No hay promociones");
	Inventario Arroz = new Inventario(32, 5, "Crítico" , "10% de descuento");
	Inventario Cafe = new Inventario(0, 3, "Agotado" , "No aplica");

	System.out.println();

	System.out.println("\n**************************ESTADO INICIAL IVENTARIO ***********************************************\n");
	
	System.out.println();
	
	System.out.println("AZUCAR");
	Azucar.ActualizarEstado();
	System.out.println("ARROZ");
	Arroz.ActualizarEstado();
	System.out.println("CAFE");
	Cafe.ActualizarEstado();

	System.out.println();

	// VERIFICANDO SI AZUCAR ESTA POR DEBAJO DEL STOCK MINIMO CON IF

	System.out.println("------------------------------VERIFICACION DE STOCK DE AZUCAR -------------------------");

	System.out.println();
	
	if(Azucar.CantidadActual <= Azucar.StockMinimo){
		System.out.println("Azucar esta en nivel Crítico");

	}else{
		System.out.println("Azucar tiene suficiente Inventario");

	}

	System.out.println();

	//VENTAS SUCESIVAS DE ARROZ 3 VECES 15 UNIDADES A LA VEZ
System.out.println("-----------------------------------VENTAS SUCESIVAS DE ARROZ -----------------------------------");

	System.out.println();

	for (int i = 1; i <= 3; i++){
	Arroz.retirar(15); 
	}

	Arroz.ActualizarEstado();

	System.out.println();
	

	//AGREGAR CAFE AL INENTARIO CON WHILE
	System.out.println("----------------------------AGREGAR CAFE AL INVENTARIO --------------------------------");

	System.out.println();
	
	while (Cafe.CantidadActual < 5 ){
		Cafe.agregar(1);
	}

	Cafe.ActualizarEstado();

	System.out.println();

	System.out.println("\n**************************ESTADO FINAL IVENTARIO *************************************\n");
	Azucar.ActualizarEstado();
	Arroz.ActualizarEstado();
	Cafe.ActualizarEstado();
	
	}
}