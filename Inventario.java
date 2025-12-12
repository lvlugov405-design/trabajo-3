public class Inventario{
	int CantidadActual;
	int StockMinimo;
	String EstadoInventario;
	String Promocion;

	Inventario(int CantidadActual, int StockMinimo, String EstadoInventario, String Promocion){

	this.CantidadActual = CantidadActual;
	this.StockMinimo = StockMinimo;
	this.EstadoInventario = EstadoInventario;
	this. Promocion = Promocion;
	}

	public void agregar(int cantidad){
		CantidadActual = CantidadActual + cantidad;
		System.out.println("Se Agregó al inventario " + cantidad + " und. El total actual de und es de: " + CantidadActual);	
	}

	public void retirar(int cantidad){
		if (CantidadActual >= cantidad){
			CantidadActual = CantidadActual - cantidad;
			System.out.println("Se retiraron " + cantidad + " unid del inventario. El total actual de unidades es de: " + CantidadActual);
		}else{
			System.out.println("No hay suficientes unid en el inventario para retirar. ");
	
		}


	}

	public void ActualizarEstado(){
		if (CantidadActual <=0){
			EstadoInventario = "Producto Agotado";
			Promocion = "No hay promociones";

		}
		else if (CantidadActual <= StockMinimo){
			EstadoInventario = "Critico";
			Promocion = "Descuento del 20%";
		}else{
			EstadoInventario = "Con existencias";
			Promocion = "No hay promociones";
		
		}
		System.out.println("Estado del inventario actualizado: " + EstadoInventario + " Promoción: " + Promocion);
	}	

}