package entidades;

public class Operario {
	
	private String nombre;
	private String documento;
	private double sueldo;
	private int antiguedadAnios;
	
	public Operario (String nombre, String documento, double sueldo, int antiguedadAnios) {
		this.nombre= nombre;
		this.documento= documento;
		this.sueldo = sueldo;
		this.antiguedadAnios = antiguedadAnios;
	}
	
	
	public Operario(double sueldo2, int antiguedadAnios2) {
	    this.sueldo = sueldo2;
	    this.antiguedadAnios = antiguedadAnios2;
	}


	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDocumento() {
		return documento;
	}

	public void setDocumento(String documento) {
		this.documento = documento;
	}

	public double getSueldo() {
		return sueldo;
	}

	public void setSueldo(double sueldo) {
		this.sueldo = sueldo;
	}

	public int getAntiguedadAnios() {
		return antiguedadAnios;
	}

	public void setAntiguedadAnios(int antiguedadAnios) {
		this.antiguedadAnios = antiguedadAnios;
	}
	

}

