package clases;

import data.EstudianteData;
import entidades.Estudiante;

public class Procesos {
	
	EstudianteData estudianteData;
	Estudiante estudiante;


	public Procesos() {
		estudianteData = new EstudianteData();
	}
	

	public EstudianteData getEstudianteData() {
		return estudianteData;
	}


	public void setEstudianteData(EstudianteData estudianteData) {
		this.estudianteData = estudianteData;
	}


	public Estudiante getEstudiante() {
		return estudiante;
	}


	public void setEstudiante(Estudiante estudiante) {
		this.estudiante = estudiante;
	}





	public double calcular(String nombre, String materia, double nota1, double nota2, double nota3) {
		
			
			
			estudiante = new Estudiante();
			estudiante.setNombre(nombre);
			estudiante.setMateria(materia);
			estudiante.setNota1(nota1);
			estudiante.setNota2(nota2);
			estudiante.setNota3(nota3);
			
			if(calcularDefinitiva(estudiante)!=-1) {
				estudiante.setDefinitiva(calcularDefinitiva(estudiante));
				estudianteData.guardarEstudiante(estudiante);
				return estudiante.getDefinitiva();
			}else {
				return -1;
		
			}
	}	
	
	public boolean validarNotas(double nota1, double nota2, double nota3) {
		if(!(nota1 >= 0 && nota1 <=5 && nota2 >= 0 && nota2 <=5 && nota3 >= 0 && nota3 <=5)) {
			return false;
		}
		return true;
	}
	
	public double calcularDefinitiva(Estudiante estudiante) {
		if(validarNotas(estudiante.getNota1(), estudiante.getNota2(), estudiante.getNota3())) {
				return (estudiante.getNota1() + estudiante.getNota2() + estudiante.getNota3())/3;
		}else {
			return -1;
		}
	}
	
}
