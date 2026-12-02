package modelo;

public class Atencion {
    private static final double VALOR_VACUNA = 12.0;

    private Paciente paciente;
    private String turno;
    private int cantidadVacunas;
    private double valorConsultaAntesDescuento;
    private double descuento;
    private double valorConsulta;
    private double valorVacunas;
    private double total;

    public Atencion(Paciente paciente, String turno, int cantidadVacunas) {
        this.paciente = paciente;
        this.turno = turno;
        this.cantidadVacunas = cantidadVacunas;

        valorConsultaAntesDescuento = paciente.calcularValorConsulta();
        descuento = 0;
        if (paciente.getEdad() >= 10) {
            descuento = valorConsultaAntesDescuento * 0.15;
        }
        valorConsulta = valorConsultaAntesDescuento - descuento;
        valorVacunas = cantidadVacunas * VALOR_VACUNA;
        total = valorConsulta + valorVacunas;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public String getTurno() {
        return turno;
    }

    public int getCantidadVacunas() {
        return cantidadVacunas;
    }

    public double getValorConsultaAntesDescuento() {
        return valorConsultaAntesDescuento;
    }

    public double getDescuento() {
        return descuento;
    }

    public double getValorConsulta() {
        return valorConsulta;
    }

    public double getValorVacunas() {
        return valorVacunas;
    }

    public double getTotal() {
        return total;
    }
}
