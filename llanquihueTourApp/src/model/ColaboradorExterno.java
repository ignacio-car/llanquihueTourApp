package model;

public class ColaboradorExterno extends Persona implements Registrable {

    private String empresa;

    public ColaboradorExterno(String nombre, int edad, String empresa) {
        super(nombre, edad);
        this.empresa = empresa;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    @Override
    public String mostrarResumen() {
        return "Colaborador Externo\n" +
                "Nombre: " + nombre +
                "\nEdad: " + edad +
                "\nEmpresa: " + empresa;
    }
}
