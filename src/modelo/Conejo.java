package modelo;

public class Conejo extends Paciente {
    public Conejo(int numeroFicha, String nombre, int edad, double peso,
                  String nombreDueno, String telefono) {
        super(numeroFicha, nombre, edad, peso, nombreDueno, telefono);
    }

    @Override
    public String getEspecie() {
        return "Conejo";
    }

    @Override
    public double calcularValorConsulta() {
        return 18.0;
    }
}
