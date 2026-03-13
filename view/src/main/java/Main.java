package vallegrande.edu.pe;

import vallegrande.edu.pe.controller.controller;
import vallegrande.edu.pe.view.view;

public class Main {

    public static void main(String[] args) {

        view vista = new view();

        new controller(vista);

        vista.setVisible(true);
    }
}