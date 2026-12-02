package negocio;

import java.util.ArrayList;
import modelo.Atencion;
import modelo.Paciente;

public class Clinica {
    private ArrayList<Paciente> pacientes;
    private ArrayList<Atencion> atenciones;
    private String[] turnos;
    private Paciente[] pacientesPorTurno;
    private int siguienteNumeroFicha;

    public Clinica() {
        pacientes = new ArrayList<Paciente>();
        atenciones = new ArrayList<Atencion>();
        turnos = new String[] {
                "09:00", "10:00", "11:00", "12:00",
                "13:00", "14:00", "15:00", "16:00"
        };
        pacientesPorTurno = new Paciente[turnos.length];
        siguienteNumeroFicha = 1;
    }

    public void registrarPaciente(Paciente paciente) {
        if (paciente.getNumeroFicha() == 0) {
            paciente.setNumeroFicha(siguienteNumeroFicha);
        }
        pacientes.add(paciente);
        if (paciente.getNumeroFicha() >= siguienteNumeroFicha) {
            siguienteNumeroFicha = paciente.getNumeroFicha() + 1;
        }
    }

    public ArrayList<Paciente> getPacientes() {
        return pacientes;
    }

    public ArrayList<Atencion> getAtenciones() {
        return atenciones;
    }

    public String[] getTurnos() {
        return turnos;
    }

    public Paciente getPacientePorTurno(int numeroTurno) {
        if (numeroTurno < 0 || numeroTurno >= pacientesPorTurno.length) {
            return null;
        }
        return pacientesPorTurno[numeroTurno];
    }

    public int contarTurnosDisponibles() {
        int disponibles = 0;
        for (int i = 0; i < pacientesPorTurno.length; i++) {
            if (pacientesPorTurno[i] == null) {
                disponibles++;
            }
        }
        return disponibles;
    }

    public Paciente buscarPaciente(int numeroFicha) {
        for (int i = 0; i < pacientes.size(); i++) {
            if (pacientes.get(i).getNumeroFicha() == numeroFicha) {
                return pacientes.get(i);
            }
        }
        return null;
    }

    public ArrayList<Paciente> buscarPaciente(String nombreDueno) {
        ArrayList<Paciente> encontrados = new ArrayList<Paciente>();
        for (int i = 0; i < pacientes.size(); i++) {
            Paciente paciente = pacientes.get(i);
            if (paciente.getNombreDueno().equalsIgnoreCase(nombreDueno.trim())) {
                encontrados.add(paciente);
            }
        }
        return encontrados;
    }

    public Atencion atenderPaciente(int numeroTurno, Paciente paciente, int cantidadVacunas) {
        if (paciente == null || numeroTurno < 0 || numeroTurno >= turnos.length
                || pacientesPorTurno[numeroTurno] != null
                || cantidadVacunas < 0 || cantidadVacunas > 3) {
            return null;
        }

        Atencion atencion = new Atencion(paciente, turnos[numeroTurno], cantidadVacunas);
        pacientesPorTurno[numeroTurno] = paciente;
        atenciones.add(atencion);
        return atencion;
    }

    public double getTotalRecaudado() {
        double total = 0;
        for (int i = 0; i < atenciones.size(); i++) {
            total += atenciones.get(i).getTotal();
        }
        return total;
    }

    public int contarAtencionesPorEspecie(String especie) {
        int cantidad = 0;
        for (int i = 0; i < atenciones.size(); i++) {
            if (atenciones.get(i).getPaciente().getEspecie().equals(especie)) {
                cantidad++;
            }
        }
        return cantidad;
    }

    public int contarVacunasAplicadas() {
        int cantidad = 0;
        for (int i = 0; i < atenciones.size(); i++) {
            cantidad += atenciones.get(i).getCantidadVacunas();
        }
        return cantidad;
    }
}
