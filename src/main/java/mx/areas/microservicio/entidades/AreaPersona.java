package mx.areas.microservicio.entidades;

public class AreaPersona {
	private String nomCorto;
	private String nombre;
	private int numPersona;
	private int idArea;
	
	public AreaPersona(String nomCorto, String nombre, int numPersona, int idArea) {
		super();
		this.nomCorto = nomCorto;
		this.nombre = nombre;
		this.numPersona = numPersona;
		this.idArea = idArea;
	}

	public AreaPersona() {
		super();
	}

	public String getNomCorto() {
		return nomCorto;
	}

	public void setNomCorto(String nomCorto) {
		this.nomCorto = nomCorto;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getNumPersona() {
		return numPersona;
	}

	public void setNumPersona(int numPersona) {
		this.numPersona = numPersona;
	}

	public int getIdArea() {
		return idArea;
	}

	public void setIdArea(int idArea) {
		this.idArea = idArea;
	}

	@Override
	public String toString() {
		return "AreaPersona [nomCorto=" + nomCorto + ", nombre=" + nombre + ", numPersona=" + numPersona
				+ ", idArea=" + idArea + "]";
	}

}
