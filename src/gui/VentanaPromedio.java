package gui;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import clases.Procesos;
import data.EstudianteData;
import entidades.Estudiante;

public class VentanaPromedio extends JFrame implements ActionListener {
	
	JLabel lblTitulo;
	JLabel lblNombre;
	JLabel lblMateria;
	JLabel lblNota1;
	JLabel lblNota2;
	JLabel lblNota3;
	JLabel lblResultado;
	
	JTextField txtNombre;
	JTextField txtMateria;
	JTextField txtNota1;
	JTextField txtNota2;
	JTextField txtNota3;
	
	JTextArea textArea;
	
	JButton btnCalcular;
	JButton btnLimpiar;
	JButton btnConsultar;
	JButton btnLista;
	
	JScrollPane scrollPane;
	
	Procesos procesos;
	EstudianteData eD;
	
	public VentanaPromedio() {
		
		procesos = new Procesos();
		eD = procesos.getEstudianteData();
		setTitle("Calcular Promedio");
		setSize(659, 572);
		setLayout(null);
		setLocationRelativeTo(null);
		
		iniciarComponentes();
		
	}
	
	public void iniciarComponentes() {
		
		lblTitulo = new JLabel("CALCULAR PROMEDIO DE ESTUDIANTE");
		lblTitulo.setFont(new Font("Verdana", Font.BOLD, 25));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setBounds(10, 26, 606, 59);
		
		lblNombre = new JLabel("Nombre");
		lblNombre.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblNombre.setBounds(24, 117, 72, 22);
		
		lblMateria = new JLabel("Materia");
		lblMateria.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblMateria.setBounds(348, 117, 72, 22);
		
		lblNota1 = new JLabel("Nota 1");
		lblNota1.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblNota1.setBounds(24, 159, 72, 22);
		
		lblNota2 = new JLabel("Nota 2");
		lblNota2.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblNota2.setBounds(227, 162, 72, 22);
		
		lblNota3 = new JLabel("Nota 3");
		lblNota3.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblNota3.setBounds(431, 162, 72, 22);
		
		lblResultado = new JLabel("Resultado: ");
		lblResultado.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblResultado.setBounds(24, 215, 586, 22);
		
		txtNombre = new JTextField(10);
		txtNombre.setColumns(10);
		txtNombre.setBounds(106, 120, 201, 19);
		
		txtMateria = new JTextField(10);
		txtMateria.setBounds(430, 120, 180, 19);
		
		txtNota1 = new JTextField(10);
		txtNota1.setColumns(10);
		txtNota1.setBounds(106, 162, 96, 19);
		
		txtNota2 = new JTextField(10);
		txtNota2.setColumns(10);
		txtNota2.setBounds(309, 165, 96, 19);
		
		txtNota3 = new JTextField(10);
		txtNota3.setColumns(10);
		txtNota3.setBounds(513, 165, 96, 19);
		
		btnCalcular = new JButton("Calcular");
		btnCalcular.setBounds(252, 275, 112, 21);
		btnCalcular.addActionListener(this);
		
		btnLimpiar = new JButton("Limpiar");
		btnLimpiar.setBounds(498, 275, 112, 21);
		btnLimpiar.addActionListener(this);
		
		btnConsultar = new JButton("Consultar");
		btnConsultar.addActionListener(this);
		btnConsultar.setBounds(375, 275, 112, 21);
		
		btnLista = new JButton("Lista");
		btnLista.addActionListener(this);
		btnLista.setBounds(129, 275, 112, 21);
		
		scrollPane = new JScrollPane ();
		scrollPane.setBounds(30,319,586,206);
		
		textArea = new JTextArea();
		
		add(btnConsultar);
		add(btnLista);
		add(scrollPane);
		
		add(lblTitulo);
		add(lblNombre);
		add(txtNombre);
		
		add(lblMateria);
		add(txtMateria);
		
		add(lblNota1);
		add(txtNota1);
		
		add(lblNota2);
		add(txtNota2);
		
		add(lblNota3);
		add(txtNota3);
		
		add(btnCalcular);
		add(btnLimpiar);
		
		add(lblResultado);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource()==btnCalcular) {
			System.out.println("Calcular");
			calcular();
			}else if(e.getSource()==btnLimpiar) {
			System.out.println("Limpiar");
			limpiar();
			}else if (e.getSource()==btnConsultar) {
				System.out.println("Consultar");
				consultaIndividual();
			}else if (e.getSource()==btnLista) {
				System.out.println("Lista");
				consultarLista();
			}
	 }
	
	private void consultarLista() {
		String listaConsultada = eD.imprimirListaEstudiantes();
		textArea.setText(listaConsultada);
	}

	private void consultaIndividual() {
		String nombre = JOptionPane.showInputDialog("Ingrese el nombre del estudiante a consultar");
		Estudiante estudianteEncontrado = eD.consultarEstudiante(nombre);
		
		if (estudianteEncontrado !=null) {
			txtNombre.setText(estudianteEncontrado.getNombre());
			txtMateria.setText(estudianteEncontrado.getMateria());
			txtNota1.setText(estudianteEncontrado.getNota1() + "");
			txtNota2.setText(estudianteEncontrado.getNota2() + "");
			txtNota3.setText(estudianteEncontrado.getNota3() + "");
			lblResultado.setText("El promedio es: " + estudianteEncontrado.getDefinitiva());
		} else {
			JOptionPane.showConfirmDialog(null, "Estudiante no encontrado", "ADVERTENCIA", JOptionPane.WARNING_MESSAGE);
		}
	}

	public void calcular() {
		String nombre = txtNombre.getText();
		String materia = txtMateria.getText();
		String nota1 = txtNota1.getText();
		String nota2 = txtNota2.getText();
		String nota3 = txtNota3.getText();
		
		
		double nota = procesos.calcular(nombre, materia, Double.parseDouble(nota1), Double.parseDouble(nota2), Double.parseDouble(nota3));

		if(nota > 3){
			lblResultado.setForeground(Color.green);
			lblResultado.setText("El estudiante " + nombre + "Aprobó la materia con una nota de: " + nota );
		}else if(nota > 0 && nota <3) {
			lblResultado.setForeground(Color.red);
			lblResultado.setText("El estudiante: " + nombre + "no aprobó la materia");
		}else if(nota == -1) {
			lblResultado.setForeground(Color.orange);
			lblResultado.setText("Datos inválidos, revise por favor");
		}	}
	
	
	
	public void limpiar () {
		txtNombre.setText("");
		txtMateria.setText("");
		txtNota1.setText("");
		txtNota2.setText("");
		txtNota3.setText("");
		lblResultado.setText("");
		lblResultado.setForeground(Color.black);
	}
	

}
