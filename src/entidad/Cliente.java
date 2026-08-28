package entidad;

public class Cliente extends Persona{
	
	//atributos
	private String dni;
	
	//constructores
	public Cliente() {}
	

	public Cliente(String id, String nombre, String dni) {
		super(id, nombre);
		this.dni = dni;
	}

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

}
