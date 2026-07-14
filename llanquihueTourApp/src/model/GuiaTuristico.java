package model;

public class GuiaTuristico extends Persona implements Registrable {

    private String idioma;

    public GuiaTuristico(String nombre, int edad, String idioma) {
        super(nombre, edad);
        this.idioma = idioma;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    @Override
    public String mostrarResumen() {
        return "Guía Turístico\n" +
                "Nombre: " + nombre +
                "\nEdad: " + edad +
                "\nIdioma: " + idioma;

    }
}
