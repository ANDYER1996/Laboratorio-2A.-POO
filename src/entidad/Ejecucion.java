package entidad;

public class Ejecucion {
	
	// Metodo donde inicia la ejecucion
	public static void main(String[] args) {
		
		//Vamos a crear 1 objeto Cliente
		Cliente objCliente1 = new Cliente("1", "Ana Rogelia", "7854215");
		Cliente objCliente2 = new Cliente("2", "Ana Rogelia", "7854215");
		Cliente objCliente3 = new Cliente("3", "Ana Rogelia", "7854215");
		
		Cliente objCliente4 = new  Cliente();
	    objCliente4.setId("4");
		objCliente4.setNombre("Elba Flores");
		objCliente4.setDni("78291552");
		
		//impriomir el objeto
		System.out.println("Cliente 1");
		System.out.println("ID: " + objCliente1.getId ());
		System.out.println("Nombre: " + objCliente1.getNombre ());
		System.out.println("DNI: " + objCliente1.getDni ());
		
		
		
		
	
			
		
	}

}
