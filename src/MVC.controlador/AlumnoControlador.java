
//package mvc.controlador;


package mvc.controlador;

import mvc.modelo.*;
import mvc.vista.*;

public class AlumnoControlador {
    private final AlumnoDAO dao = new AlumnoDAO();
    private final VistaSwing vista = new VistaSwing();

    public AlumnoControlador() {
        vista.botonGuardar.addActionListener(e -> {
            String nombre = vista.campoNombre.getText();
            String email = vista.campoEmail.getText();
            dao.insertar(new Alumno(nombre, email));
            vista.campoNombre.setText("");
            vista.campoEmail.setText("");
        });

        vista.botonListar.addActionListener(e -> {
            StringBuilder sb = new StringBuilder();
            for (Alumno a : dao.listar()) {
                sb.append(String.format("%d - %s - %s\n", a.getId(), a.getNombre(), a.getEmail()));
            }
            vista.mostrarLista(sb.toString());
        });
    }
}
