package modelo;

public class Perro extends Paciente {
    public Perro(int numeroFicha, String nombre, int edad, double peso,
                 String nombreDueno, String telefono) {
        super(numeroFicha, nombre, edad, peso, nombreDueno, telefono);
    }

    @Override
    public String getEspecie() {
        return "Perro";
    }

    @Override
    public double calcularValorConsulta() {
        double valor = 25.0;
        if (getPeso() > 25.0) {
            valor += 5.0;
        }
        return valor;
    }
}
