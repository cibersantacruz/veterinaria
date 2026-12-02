package modelo;

public abstract class Paciente {
    private int numeroFicha;
    private String nombre;
    private int edad;
    private double peso;
    private String nombreDueno;
    private String telefono;

    public Paciente(int numeroFicha, String nombre, int edad, double peso,
                    String nombreDueno, String telefono) {
        this.numeroFicha = numeroFicha;
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
        this.nombreDueno = nombreDueno;
        this.telefono = telefono;
    }

    public abstract String getEspecie();

    public abstract double calcularValorConsulta();

    public int getNumeroFicha() {
        return numeroFicha;
    }

    public void setNumeroFicha(int numeroFicha) {
        this.numeroFicha = numeroFicha;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public double getPeso() {
        return peso;
    }

    public String getNombreDueno() {
        return nombreDueno;
    }

    public String getTelefono() {
        return telefono;
    }

    @Override
    public String toString() {
        return "Ficha " + numeroFicha + " - " + nombre + " (" + getEspecie() + ")";
    }
}
