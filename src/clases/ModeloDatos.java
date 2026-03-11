package clases;

import java.util.HashMap;
import entidades.Operario;


public class ModeloDatos {

	HashMap<String, Operario> operariosMap;

	public ModeloDatos() {
		operariosMap = new HashMap<String, Operario>();
	}


	public String registrarOperario(Operario op) {
		if (!operariosMap.containsKey(op.getDocumento())) {
		    operariosMap.put(op.getDocumento(), op);
			return "ok";
		} else {
			return "Operario existente";
		}
	}

	public Operario consultaOperario(String documento) {
	    return operariosMap.get(documento);
	}

	public String imprimirListaOperarios() {
		String msj = "DATOS OPERARIOS\n";
		
		for (Operario operario : operariosMap.values()) {
			msj += "Nombre: " + operario.getNombre() + ", Documento: " + operario.getDocumento()
					+ "\n";

			msj += "Sueldo: " + operario.getSueldo() + ", Antiguedad: " + operario.getAntiguedadAnios() 
			+ "\n";
		}
		System.out.println(msj);
		return msj;
	}

	public boolean eliminarOperario(String documento) {
	    if (operariosMap.containsKey(documento)) {
	        operariosMap.remove(documento);
	        return true;
	    }
	    return false;
	}

	public boolean actualizarOperario(Operario op) {
	    if (operariosMap.containsKey(op.getDocumento())) {
	        operariosMap.put(op.getDocumento(), op);
	        return true;
	    }
	    return false;
	}
	
	public HashMap<String, Operario> getOperariosMap() {
	    return operariosMap;
	}

}