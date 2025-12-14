import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class FrmHoja extends JFrame {

    private JPanel panel1;
    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtCedula;
    private JTextField txtDireccion;
    private JTextField txtProfesion;
    private JTextArea txtExperiencia;
    private JButton guardarButton;

    public FrmHoja() {
        setTitle("Hoja de Vida");
        setContentPane(panel1);
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        guardarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                guardarArchivo();
            }
        });
    }

    private void guardarArchivo() {
        String nombre = txtNombre.getText();
        String apellido = txtApellido.getText();
        String cedula = txtCedula.getText();
        String direccion = txtDireccion.getText();
        String profesion = txtProfesion.getText();
        String experiencia = txtExperiencia.getText();

        if (nombre.isEmpty() || apellido.isEmpty() || cedula.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Por favor complete los campos obligatorios",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter("hoja_de_vida.txt", true))) {

            writer.write("===== HOJA DE VIDA =====");
            writer.newLine();
            writer.write("Nombre: " + nombre);
            writer.newLine();
            writer.write("Apellido: " + apellido);
            writer.newLine();
            writer.write("Cédula: " + cedula);
            writer.newLine();
            writer.write("Dirección: " + direccion);
            writer.newLine();
            writer.write("Profesión: " + profesion);
            writer.newLine();
            writer.write("Experiencia:");
            writer.newLine();
            writer.write(experiencia);
            writer.newLine();
            writer.write("------------------------------");
            writer.newLine();
            writer.newLine();

            JOptionPane.showMessageDialog(this,
                    "Datos guardados correctamente");

            limpiarCampos();

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                    "Error al guardar el archivo",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiarCampos() {
        txtNombre.setText("");
        txtApellido.setText("");
        txtCedula.setText("");
        txtDireccion.setText("");
        txtProfesion.setText("");
        txtExperiencia.setText("");
    }
}
