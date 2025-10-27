package es.cesur.Supermercado;

	class Cajera implements Runnable{
		private final String nombre;
		private final Cliente[] clientes;
		
		Cajera(String nombre,Cliente[] clientes){
			this.nombre=nombre;
			this.clientes=clientes;
		}
		
		@Override
		public void run() {
			System.out.printf("La cajera %s esta en Caja con %d clientes.\n",this.nombre,this.clientes.length);
			float tiempoTotal=0;
			int productosTotal=0;
			
			for(int i=0;i<this.clientes.length;i++) {
				Cliente clienteActual = this.clientes[i];
				int numProductos = clienteActual.getProductos();
				float contador=0;
				productosTotal+=numProductos;
				
			try {
				
				for(int j=numProductos; j>0 ;j--) {
				System.out.printf("Al cliente %s le quedan %d productos.\n", clienteActual.getNombre(), j);
				int tiempo=(int) ((Math.random()*3000)+1000); // Para un rango entre 1 y 4 segundos cada producto
				Thread.sleep(tiempo);
				contador=(float)((contador + tiempo));
				System.out.println((contador/1000) + "segundos");
				
			 }
			}catch(InterruptedException e) {
			 }
			System.out.printf("El cliente %s ha pasado todos los productos y ha tardado %f segundos. \n",clienteActual.getNombre(),contador/1000);
			tiempoTotal+=contador;
	}		System.out.println(tiempoTotal);
			System.out.println(productosTotal);
			System.out.printf("El promedio de %s es de %f segundos por producto.\n",this.nombre,(tiempoTotal/1000)/productosTotal);

}
	}
	
	public class Supermercado{
			
		public static void main(String[]s) {
				Cliente c1= new Cliente("Alberto",3);
				Cliente c2= new Cliente("Gregorio",5);
				Cliente c3= new Cliente("Mario",9);
				Cliente c4= new Cliente("Moises",7);
				Cliente clientes[]= {c1,c2};
				Cliente clientes2[]= {c3,c4};
				Thread h1= new Thread(new Cajera("Paqui",clientes));
				Thread h2= new Thread(new Cajera("Loli",clientes2));
				//Thread h3= new Thread(new Cliente("Lidia", (int) (Math.random()*5)+1));
				h1.start();
				h2.start();
				//h3.start();
				try {
					h1.join();
					h2.join();
					//h3.join();
			}catch(InterruptedException e) {
				System.out.println("pppp");
			}
				System.out.println("El hilo ha terminado");
			}
		}
		
	
	
	
