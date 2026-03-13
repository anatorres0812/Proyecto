package vallegrande.edu.pe.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class view extends JFrame {

    public JTextField txtCodigoPrestamo = new JTextField(10);
    public JTextField txtNombreEstudiante = new JTextField(10);
    public JTextField txtCodigoEstudiante = new JTextField(10);
    public JTextField txtLibro = new JTextField(10);
    public JTextField txtFechaPrestamo = new JTextField(10);
    public JTextField txtFechaDevolucion = new JTextField(10);

    public JButton btnRegistrar = new JButton("Registrar");
    public JButton btnEliminar = new JButton("Eliminar");

    public JTable tabla;
    public DefaultTableModel modelo;

    public view(){

        setTitle("Sistema de Préstamos - Biblioteca");
        setSize(850,500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        // PANEL CAMPOS
        JPanel panelCampos = new JPanel(new GridLayout(3,4,10,10));
        panelCampos.setBorder(BorderFactory.createTitledBorder("Datos del préstamo"));

        panelCampos.add(new JLabel("Código Préstamo"));
        panelCampos.add(txtCodigoPrestamo);

        panelCampos.add(new JLabel("Nombre Estudiante"));
        panelCampos.add(txtNombreEstudiante);

        panelCampos.add(new JLabel("Código Estudiante"));
        panelCampos.add(txtCodigoEstudiante);

        panelCampos.add(new JLabel("Libro"));
        panelCampos.add(txtLibro);

        panelCampos.add(new JLabel("Fecha Préstamo"));
        panelCampos.add(txtFechaPrestamo);

        panelCampos.add(new JLabel("Fecha Devolución"));
        panelCampos.add(txtFechaDevolucion);

        add(panelCampos, BorderLayout.NORTH);

        // PANEL CENTRAL (BOTONES + TABLA)
        JPanel panelCentro = new JPanel(new BorderLayout());

        // BOTONES
        JPanel panelBotones = new JPanel();

        panelBotones.add(btnRegistrar);
        panelBotones.add(btnEliminar);

        panelCentro.add(panelBotones, BorderLayout.NORTH);

        // TABLA
        String columnas[] = {
                "Código",
                "Estudiante",
                "Cod Estudiante",
                "Libro",
                "Fecha Préstamo",
                "Fecha Devolución"
        };

        modelo = new DefaultTableModel(null,columnas);
        tabla = new JTable(modelo);

        JScrollPane scroll = new JScrollPane(tabla);

        panelCentro.add(scroll, BorderLayout.CENTER);

        add(panelCentro, BorderLayout.CENTER);
    }
}