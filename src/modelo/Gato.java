package modelo;

public class Gato extends Paciente {
    public Gato(int numeroFicha, String nombre, int edad, double peso,
                String nombreDueno, String telefono) {
        super(numeroFicha, nombre, edad, peso, nombreDueno, telefono);
    }

    @Override
    public String getEspecie() {
        return "Gato";
    }

    @Override
    public double calcularValorConsulta() {
        return 20.0;
    }
}
