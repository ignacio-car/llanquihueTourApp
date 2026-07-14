package ui;

import data.GestorEntidades;
import model.ColaboradorExterno;
import model.GuiaTuristico;
import model.Vehiculo;
import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {

        GestorEntidades gestor = new GestorEntidades();

        int opcion = 0;

        do {

            String menu = """
                LLANQUIHUE TOUR

                1. Agregar Guía Turístico
                2. Agregar Vehículo
                3. Agregar Colaborador
                4. Mostrar Entidades
                5. Salir
                """;

            String opcionTexto = JOptionPane.showInputDialog(menu);

            if (opcionTexto == null) {
                JOptionPane.showMessageDialog(null, "Cerrando programa...");
                System.exit(0);
            }

            try {
                opcion = Integer.parseInt(opcionTexto);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Debe ingresar un número.");
                continue;
            }

            switch (opcion) {

                case 1:

                    String nombreGuia = pedirTexto("Nombre del guía:", "Debe ingresar un nombre válido.");

                    if (nombreGuia == null) {
                        JOptionPane.showMessageDialog(null, "Operación cancelada.");
                        break;
                    }

                    Integer edadGuia = pedirEdad();

                    if (edadGuia == null) {
                        JOptionPane.showMessageDialog(null, "Operación cancelada.");
                        break;
                    }

                    String idioma = pedirTexto("Idioma:", "Debe ingresar un idioma válido.");

                    if (idioma == null) {
                        JOptionPane.showMessageDialog(null, "Operación cancelada.");
                        break;
                    }

                    gestor.agregarEntidad(new GuiaTuristico(nombreGuia, edadGuia, idioma));

                    JOptionPane.showMessageDialog(null, "Guía registrado correctamente.");

                    break;

                case 2:

                    String patente = JOptionPane.showInputDialog("Patente:");

                    if (patente == null || patente.trim().isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Operación cancelada.");
                        break;
                    }

                    String modelo = JOptionPane.showInputDialog("Modelo:");

                    if (modelo == null || modelo.trim().isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Operación cancelada.");
                        break;
                    }

                    gestor.agregarEntidad(new Vehiculo(patente, modelo));

                    JOptionPane.showMessageDialog(null, "Vehículo registrado correctamente.");

                    break;

                case 3:

                    String nombreColaborador = pedirTexto("Nombre del colaborador:", "Debe ingresar un nombre válido.");

                    if (nombreColaborador == null) {
                        JOptionPane.showMessageDialog(null, "Operación cancelada.");
                        break;
                    }

                    Integer edadColaborador = pedirEdad();

                    if (edadColaborador == null) {
                        JOptionPane.showMessageDialog(null, "Operación cancelada.");
                        break;
                    }

                    String empresa = pedirTexto("Empresa:", "Debe ingresar una empresa válida.");

                    if (empresa == null) {
                        JOptionPane.showMessageDialog(null, "Operación cancelada.");
                        break;
                    }

                    gestor.agregarEntidad(new ColaboradorExterno(nombreColaborador, edadColaborador, empresa));

                    JOptionPane.showMessageDialog(null, "Colaborador registrado correctamente.");

                    break;

                case 4:

                    JOptionPane.showMessageDialog(null, gestor.mostrarEntidades());

                    break;

                case 5:

                    JOptionPane.showMessageDialog(null, "Cerrando programa...");

                    break;

                default:

                    JOptionPane.showMessageDialog(null, "Opción inválida.");

            }

        } while (opcion != 5);

    }


    private static String pedirTexto(String mensaje, String mensajeError) {
        while (true) {
            String texto = JOptionPane.showInputDialog(mensaje);

            if (texto == null) {
                return null;
            }

            if (texto.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, mensajeError);
            } else {
                return texto;
            }
        }
    }


    private static Integer pedirEdad() {
        while (true) {
            String edadTexto = JOptionPane.showInputDialog("Edad:");

            if (edadTexto == null) {
                return null; // el usuario canceló
            }

            try {
                int edad = Integer.parseInt(edadTexto);

                if (edad < 18 || edad > 100) {
                    JOptionPane.showMessageDialog(null, "La edad debe estar entre 18 y 100 años.");
                } else {
                    return edad;
                }

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Debe ingresar una edad válida.");
            }
        }
    }
}