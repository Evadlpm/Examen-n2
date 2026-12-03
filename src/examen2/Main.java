/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examen2;

import javax.swing.JOptionPane;

/**
 *
 * @author mevad
 */

public class Main {

    public static void main(String[] args) {
        int pisos = 5;
        int hab = 5;
        // Fila 0 = Piso 1, fila 4 = Piso 5
        int[][] numero = new int[pisos][hab];

        String[][] estado = {
            {"Libre", "Libre", "Libre", "Libre", "Sucia"},
            {"Libre", "Libre", "Libre", "Libre", "Sucia"},
            {"Sucia", "Libre", "Libre", "Libre", "Sucia"},
            {"Ocupada", "Libre", "Libre", "Libre", "Sucia"},
            {"Libre", "Libre", "Libre", "Libre", "Sucia"}
        };

        String[][] tipo = {
            {"Simple", "Doble", "Simple", "Doble", "Simple"},
            {"Simple", "Doble", "Simple", "Doble", "Simple"},
            {"Doble", "Doble", "Simple", "Doble", "Simple"},
            {"Simple", "Doble", "Simple", "Doble", "Simple"},
            {"Simple", "Doble", "Simple", "Doble", "Simple"}
        };

        int[][] precio = {
            {30, 30, 30, 30, 40},
            {40, 40, 40, 40, 40},
            {50, 60, 40, 30, 40},
            {50, 60, 40, 40, 40},
            {50, 60, 40, 40, 40}
        };

        for (int i = 0; i < pisos; i++) {
            for (int j = 0; j < hab; j++) {
                numero[i][j] = (i + 1) * 100 + (j + 1);
            }
        }

        int op;
        do {
            op = Integer.parseInt(JOptionPane.showInputDialog(
                    "1. Ver habitaciones\n2. Reservar habitación\n0. Salir"));

            if (op == 1) {
            String tabla = "Hotel\n\n";
              for (int i = pisos - 1; i >= 0; i--) {
                  String l1 = "Piso " + (i + 1) + ":   ";
                  String l2 = "";
                  String l3 = "";
                  String l4 = "";
                   for (int j = 0; j < hab; j++) {
                        l1 = l1 + numero[i][j] + "\t";
                        l2 = l2 + estado[i][j] + "\t";
                        l3 = l3 + tipo[i][j] + "\t";
                        l4 = l4 + precio[i][j] + "$\t";
                    }
                    tabla = tabla + l1 + "\n        " + l2 + "\n        " + l3
                            + "\n        " + l4 + "\n\n";
                }
                JOptionPane.showMessageDialog(null, tabla);

            } else if (op == 2) {
           
                int num = Integer.parseInt(JOptionPane.showInputDialog("Número de habitación:"));
                boolean encontrada = false;
                for (int i = 0; i < pisos; i++) {
                    for (int j = 0; j < hab; j++) {
                        if (numero[i][j] == num) {
                            encontrada = true;
                            if (estado[i][j].equals("Libre")) {
                                estado[i][j] = "Ocupada";
                                JOptionPane.showMessageDialog(null, "Reserva realizada.");
                            } else {
                                JOptionPane.showMessageDialog(null, "No disponible: " + estado[i][j]);
                            }
                        }
                    }
                }
                if (!encontrada) {
                    JOptionPane.showMessageDialog(null, "La habitación no existe.");
                }
            }
        } while (op != 0);
    }
}
