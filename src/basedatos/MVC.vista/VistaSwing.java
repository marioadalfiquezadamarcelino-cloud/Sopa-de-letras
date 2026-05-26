package mvc.vista;

//import mvc.controlador.AlumnoControlador;
import javax.swing.*;

public class VistaSwing extends JFrame {
    public JTextField campoNombre = new JTextField(15);
    public JTextField campoEmail = new JTextField(15);
    public JButton botonGuardar = new JButton("Guardar");
    public JButton botonListar = new JButton("Listar alumnos");
    public JTextArea areaTexto = new JTextArea(10, 30);

    public VistaSwing() {
        super("Gestión de Alumnos - MVC");

        JPanel panel = new JPanel();
        panel.add(new JLabel("Nombre:"));
        panel.add(campoNombre);
        panel.add(new JLabel("Email:"));
        panel.add(campoEmail);
        panel.add(botonGuardar);
        panel.add(botonListar);
        panel.add(new JScrollPane(areaTexto));

        this.setContentPane(panel);
        this.pack();
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setVisible(true);
    }

    public void mostrarLista(String texto) {
        areaTexto.setText(texto);
    }
}