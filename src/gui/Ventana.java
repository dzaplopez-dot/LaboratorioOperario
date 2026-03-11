package gui;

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

import clases.ModeloDatos;
import clases.Procesos;
import entidades.Operario;

public class Ventana extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;

	private JTextField txtNombre;
	private JTextField txtDocumento;
	private JTextField txtSueldo;
	private JTextField txtAntiguedad;

	private JButton btnRegistrar;
	private JButton btnCalcular;
	private JButton btnConsultar;
	private JButton btnEliminar;
	private JButton btnLimpiar;
	private JButton btnLista;

	private JLabel lblResultado;

	private JScrollPane scrollPane;
	private JTextArea textArea;

	private Procesos misProcesos;
	private ModeloDatos miModelo;

	public Ventana() {
		misProcesos = new Procesos();
		miModelo = new ModeloDatos();

		setTitle("Gestión de Operarios");
		setSize(659, 572);
		setLayout(null);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(EXIT_ON_CLOSE);

		iniciarComponentes();
	}

	private void iniciarComponentes() {

		JLabel lblTitulo = new JLabel("SISTEMA GESTIÓN DE OPERARIOS");
		lblTitulo.setFont(new Font("Verdana", Font.BOLD, 22));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setBounds(10, 26, 620, 50);

		JLabel lblNombre = new JLabel("Nombre:");
		lblNombre.setBounds(24, 90, 80, 22);

		txtNombre = new JTextField();
		txtNombre.setBounds(110, 90, 200, 22);

		JLabel lblDocumento = new JLabel("Documento:");
		lblDocumento.setBounds(24, 120, 80, 22);

		txtDocumento = new JTextField();
		txtDocumento.setBounds(110, 120, 200, 22);

		JLabel lblSueldo = new JLabel("Sueldo:");
		lblSueldo.setBounds(350, 90, 80, 22);

		txtSueldo = new JTextField();
		txtSueldo.setBounds(430, 90, 180, 22);

		JLabel lblAntiguedad = new JLabel("Antigüedad:");
		lblAntiguedad.setBounds(350, 120, 80, 22);

		txtAntiguedad = new JTextField();
		txtAntiguedad.setBounds(430, 120, 180, 22);

		lblResultado = new JLabel("Resultado:");
		lblResultado.setBounds(24, 170, 600, 22);

		btnRegistrar = new JButton("Registrar");
		btnRegistrar.setBounds(24, 210, 130, 25);
		btnRegistrar.addActionListener(this);

		btnCalcular = new JButton("Calcular Sueldo");
		btnCalcular.setBounds(164, 210, 130, 25);
		btnCalcular.addActionListener(this);

		btnConsultar = new JButton("Consultar");
		btnConsultar.setBounds(304, 210, 130, 25);
		btnConsultar.addActionListener(this);

		btnEliminar = new JButton("Eliminar");
		btnEliminar.setBounds(444, 210, 130, 25);
		btnEliminar.addActionListener(this);

		btnLimpiar = new JButton("Limpiar");
		btnLimpiar.setBounds(24, 245, 130, 25);
		btnLimpiar.addActionListener(this);

		btnLista = new JButton("Lista");
		btnLista.setBounds(164, 245, 130, 25);
		btnLista.addActionListener(this);

		scrollPane = new JScrollPane();
		scrollPane.setBounds(24, 285, 600, 220);

		textArea = new JTextArea();
		scrollPane.setViewportView(textArea);

		add(lblTitulo);
		add(lblNombre);
		add(txtNombre);
		add(lblDocumento);
		add(txtDocumento);
		add(lblSueldo);
		add(txtSueldo);
		add(lblAntiguedad);
		add(txtAntiguedad);
		add(lblResultado);
		add(btnRegistrar);
		add(btnCalcular);
		add(btnConsultar);
		add(btnEliminar);
		add(btnLimpiar);
		add(btnLista);
		add(scrollPane);
	}

	@Override
	public void actionPerformed(ActionEvent e) {

		if (e.getSource() == btnRegistrar) {
			registrar();
		} else if (e.getSource() == btnCalcular) {
			calcular();
		} else if (e.getSource() == btnConsultar) {
			consultar();
		} else if (e.getSource() == btnEliminar) {
			eliminar();
		} else if (e.getSource() == btnLimpiar) {
			limpiar();
		} else if (e.getSource() == btnLista) {
		    String msj = "DATOS OPERARIOS\n";
		    for (Operario op : miModelo.getOperariosMap().values()) {
		        double sueldoFinal = misProcesos.calcularSueldoFinal(op);
		        msj += "Nombre: " + op.getNombre() + ", Documento: " + op.getDocumento() + "\n";
		        msj += "Sueldo base: " + op.getSueldo() + ", Antigüedad: " + op.getAntiguedadAnios() + " años\n";
		        msj += "Sueldo con aumento: $" + sueldoFinal + "\n";
		    }
		    textArea.setText(msj);
		}
	}

	private void registrar() {
		String nombre = txtNombre.getText();
		String documento = txtDocumento.getText();
		double sueldo = Double.parseDouble(txtSueldo.getText());
		int antiguedad = Integer.parseInt(txtAntiguedad.getText());

		Operario op = new Operario(nombre, documento, sueldo, antiguedad);
		String resultado = miModelo.registrarOperario(op);
		lblResultado.setText("Resultado: " + resultado);
	}

	private void calcular() {
		String documento = txtDocumento.getText();
		Operario op = miModelo.consultaOperario(documento);

		if (op != null) {
			double resultado = misProcesos.calcularSueldoFinal(op);
			lblResultado.setText("Sueldo a pagar: $" + resultado);
		} else {
			lblResultado.setText("Operario no encontrado");
		}
	}

	private void consultar() {
		String documento = txtDocumento.getText();
		Operario op = miModelo.consultaOperario(documento);

		if (op != null) {
			lblResultado.setText("Nombre: " + op.getNombre() + " | Sueldo: " + op.getSueldo() + " | Antigüedad: "
					+ op.getAntiguedadAnios());
		} else {
			lblResultado.setText("Operario no encontrado");
		}
	}

	private void eliminar() {
		String doc = JOptionPane.showInputDialog("Documento del operario:");
		if (miModelo.eliminarOperario(doc)) {
			JOptionPane.showMessageDialog(null, "Operario eliminado");
		} else {
			JOptionPane.showMessageDialog(null, "No existe el operario");
		}
	}

	private void limpiar() {
		txtNombre.setText("");
		txtDocumento.setText("");
		txtSueldo.setText("");
		txtAntiguedad.setText("");
		lblResultado.setText("Resultado:");
		textArea.setText("");
	}
}