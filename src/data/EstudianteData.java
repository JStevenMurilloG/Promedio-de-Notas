package data;

import java.util.HashMap;

import entidades.Estudiante;

public class EstudianteData {
	
	private HashMap<String, Estudiante> estudiantes;
	
	public EstudianteData() {
		// TODO Auto-generated constructor stub
		estudiantes = new HashMap<String, Estudiante>();
	}

	public HashMap<String, Estudiante> getEstudiantes() {
		return estudiantes;
	}

	public void setEstudiantes(HashMap<String, Estudiante> estudiantes) {
		this.estudiantes = estudiantes;
	}
	
	public void guardarEstudiante(Estudiante estudiante) {
		estudiantes.put(estudiante.getNombre(), estudiante);
	}
	
	public Estudiante consultarEstudiante (String nombre) {
		  if(estudiantes.containsKey(nombre)){
			  System.out.println("ENTRA");
			 return estudiantes.get(nombre);
			
		  }else {
			  return null;
		  }
	  }
	  
	  public String imprimirListaEstudiantes() {
		  String msj="DATOS ESTUDIANTES\n";
		  for (Estudiante estudiante : estudiantes.values()) {
		  msj+="Nombre: "+estudiante.getNombre()+", Materia: "+estudiante.getMateria()

		  +"\n";

		  msj+="Nota1: "+estudiante.getNota1()+", Nota2: "+estudiante.getNota2()+", ";
		  msj+="Nota3: "+estudiante.getNota3()+", Promedio:"+ estudiante.getDefinitiva()+"\\n";
		  }
		  return msj;
	  }

}
