package data;

import model.ColaboradorExterno;
import model.GuiaTuristico;
import model.Registrable;
import model.Vehiculo;
import java.util.ArrayList;

public class GestorEntidades {
    private ArrayList<Registrable> entidades;

    public GestorEntidades() {
        entidades = new ArrayList<>();
    }

    public void agregarEntidad(Registrable entidad) {
        entidades.add(entidad);
    }

    public String mostrarEntidades() {

        if (entidades.isEmpty()) {
            return "No existen entidades registradas.";
        }

        StringBuilder datos = new StringBuilder();

        for (Registrable r : entidades) {

            datos.append(r.mostrarResumen());

            if (r instanceof GuiaTuristico) {
                datos.append("\nTipo detectado: Guía Turístico");
            } else if (r instanceof Vehiculo) {
                datos.append("\nTipo detectado: Vehículo");
            } else if (r instanceof ColaboradorExterno) {
                datos.append("\nTipo detectado: Colaborador Externo");
            }

            datos.append("\n-------------------------\n");
        }

        return datos.toString();
    }
}
