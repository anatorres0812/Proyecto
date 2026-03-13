package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.model;
import vallegrande.edu.pe.view.view;

import javax.swing.*;

public class controller {

    private view vista;

    public controller(view vista){
        this.vista = vista;

        eventos();
    }

    private void eventos(){

        vista.btnRegistrar.addActionListener(e -> registrar());

        vista.btnEliminar.addActionListener(e -> eliminar());
    }

    private void registrar(){

        model p = new model(
                vista.txtCodigoPrestamo.getText(),
                vista.txtNombreEstudiante.getText(),
                vista.txtCodigoEstudiante.getText(),
                vista.txtLibro.getText(),
                vista.txtFechaPrestamo.getText(),
                vista.txtFechaDevolucion.getText()
        );

        String datos[] = {
                p.getCodigoPrestamo(),
                p.getNombreEstudiante(),
                p.getCodigoEstudiante(),
                p.getLibro(),
                p.getFechaPrestamo(),
                p.getFechaDevolucion()
        };

        vista.modelo.addRow(datos);

        JOptionPane.showMessageDialog(null,"Registro agregado");
    }

    private void eliminar(){

        int fila = vista.tabla.getSelectedRow();

        if(fila >= 0){

            vista.modelo.removeRow(fila);

            JOptionPane.showMessageDialog(null,"Registro eliminado");

        }else{

            JOptionPane.showMessageDialog(null,"Seleccione un registro");

        }
    }
}
