package clases;

import entidades.Operario;

public class Procesos {

	public double calcularSueldoFinal(Operario op) { 
		double sueldo = op.getSueldo();
		int antiguedad = op.getAntiguedadAnios();

		double aumento = 0.0;
		double sueldoFinal = 0.0;

		if (sueldo < 500 && antiguedad >= 10) {
			aumento = sueldo * 0.20;
			sueldoFinal = sueldo + aumento;

		} else if (sueldo < 500 && antiguedad < 10) {
			aumento = sueldo * 0.05;
			sueldoFinal = sueldo + aumento;

		} else {
			sueldoFinal = sueldo;
		}

		return sueldoFinal;
	}
}                 


