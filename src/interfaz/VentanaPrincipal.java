package interfaz;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableModel;
import javax.swing.JFormattedTextField;
import modelo.Atencion;
import modelo.Conejo;
import modelo.Gato;
import modelo.Paciente;
import modelo.Perro;
import negocio.Clinica;

public class VentanaPrincipal extends JFrame {
    private static final Color FONDO = new Color(245, 247, 249);
    private static final Color VERDE = new Color(34, 112, 93);
    private static final Color TURNO_DISPONIBLE = new Color(198, 239, 206);
    private static final Color TURNO_OCUPADO = new Color(255, 199, 206);
    private static final Color VERDE_CLARO = new Color(229, 243, 238);
    private static final Color TEXTO = new Color(39, 52, 59);
    private static final Color GRIS = new Color(108, 121, 127);
    private static final Color BORDE = new Color(225, 231, 234);

    private Clinica clinica;
    private CardLayout cardLayout;
    private JPanel contenido;
    private JLabel tituloPagina;
    private JLabel pacientesResumen;
    private JLabel turnosResumen;
    private JLabel atencionesResumen;
    private JLabel recaudadoResumen;
    private JLabel resumenRecaudado;
    private JLabel resumenAtenciones;
    private JLabel resumenPerros;
    private JLabel resumenGatos;
    private JLabel resumenConejos;
    private JLabel resumenVacunas;
    private DefaultTableModel pacientesTableModel;
    private DefaultTableModel atencionesTableModel;
    private JTable pacientesTable;
    private JPanel turnosPanel;
    private JTextField buscarPacienteField;
    private JComboBox<Paciente> pacienteAtencionCombo;
    private JComboBox<String> turnoAtencionCombo;
    private JSpinner vacunasSpinner;

    public VentanaPrincipal() {
        clinica = new Clinica();
        cargarPacientesIniciales();
        configurarVentana();
        construirInterfaz();
        actualizarVistas();
    }

    private void configurarVentana() {
        setTitle("Clínica Veterinaria San Roque");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(980, 650));
        setSize(1180, 760);
        setLocationRelativeTo(null);
        getContentPane().setBackground(FONDO);
    }

    private void construirInterfaz() {
        setLayout(new BorderLayout());
        add(crearBarraLateral(), BorderLayout.WEST);

        JPanel zonaPrincipal = new JPanel(new BorderLayout());
        zonaPrincipal.setBackground(FONDO);
        zonaPrincipal.add(crearEncabezado(), BorderLayout.NORTH);

        cardLayout = new CardLayout();
        contenido = new JPanel(cardLayout);
        contenido.setBackground(FONDO);
        contenido.add(crearInicio(), "inicio");
        contenido.add(crearPanelPacientes(), "pacientes");
        contenido.add(crearPanelAgenda(), "agenda");
        contenido.add(crearPanelAtencion(), "atencion");
        contenido.add(crearPanelResumen(), "resumen");
        zonaPrincipal.add(contenido, BorderLayout.CENTER);

        add(zonaPrincipal, BorderLayout.CENTER);
    }

    private JPanel crearBarraLateral() {
        JPanel barra = new JPanel();
        barra.setBackground(new Color(29, 68, 61));
        barra.setPreferredSize(new Dimension(225, 0));
        barra.setBorder(BorderFactory.createEmptyBorder(24, 16, 20, 16));
        barra.setLayout(new BoxLayout(barra, BoxLayout.Y_AXIS));

        JLabel marca = new JLabel("SAN ROQUE");
        marca.setForeground(Color.WHITE);
        marca.setFont(new Font("SansSerif", Font.BOLD, 21));
        marca.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel subtitulo = new JLabel("CLÍNICA VETERINARIA");
        subtitulo.setForeground(new Color(195, 220, 211));
        subtitulo.setFont(new Font("SansSerif", Font.PLAIN, 10));
        subtitulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        barra.add(marca);
        barra.add(Box.createVerticalStrut(4));
        barra.add(subtitulo);
        barra.add(Box.createVerticalStrut(36));

        agregarBotonNavegacion(barra, "01   Inicio", "inicio");
        agregarBotonNavegacion(barra, "02   Pacientes", "pacientes");
        agregarBotonNavegacion(barra, "03   Agenda", "agenda");
        agregarBotonNavegacion(barra, "04   Atender y cobrar", "atencion");
        agregarBotonNavegacion(barra, "05   Resumen del día", "resumen");

        barra.add(Box.createVerticalGlue());
        JLabel pie = new JLabel("<html>Atención cercana,<br>cuidado responsable.</html>");
        pie.setForeground(new Color(195, 220, 211));
        pie.setFont(new Font("SansSerif", Font.PLAIN, 12));
        pie.setAlignmentX(Component.LEFT_ALIGNMENT);
        barra.add(pie);
        return barra;
    }

    private void agregarBotonNavegacion(JPanel barra, String texto, final String tarjeta) {
        JButton boton = new JButton(texto);
        boton.setHorizontalAlignment(SwingConstants.LEFT);
        boton.setForeground(Color.BLACK);
        boton.setBackground(new Color(245, 247, 249));
        boton.setFont(new Font("SansSerif", Font.BOLD, 14));
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 8));
        boton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
        boton.setAlignmentX(Component.LEFT_ALIGNMENT);
        boton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarSeccion(tarjeta);
            }
        });
        barra.add(boton);
        barra.add(Box.createVerticalStrut(5));
    }

    private JPanel crearEncabezado() {
        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setBackground(Color.WHITE);
        encabezado.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, BORDE),
                BorderFactory.createEmptyBorder(18, 30, 18, 30)));

        tituloPagina = new JLabel("Inicio");
        tituloPagina.setFont(new Font("SansSerif", Font.BOLD, 22));
        tituloPagina.setForeground(TEXTO);
        encabezado.add(tituloPagina, BorderLayout.WEST);

        JLabel estado = new JLabel("Sistema de atención diaria");
        estado.setFont(new Font("SansSerif", Font.PLAIN, 13));
        estado.setForeground(GRIS);
        encabezado.add(estado, BorderLayout.EAST);
        return encabezado;
    }

    private JPanel crearInicio() {
        JPanel panel = crearPagina();
        panel.add(crearTituloSeccion("Bienvenida", "Administra pacientes, turnos y cobros desde un solo lugar."),
                BorderLayout.NORTH);

        JPanel cuerpo = new JPanel();
        cuerpo.setOpaque(false);
        cuerpo.setLayout(new BoxLayout(cuerpo, BoxLayout.Y_AXIS));
        JPanel tarjetas = new JPanel(new GridLayout(1, 4, 14, 14));
        tarjetas.setOpaque(false);
        pacientesResumen = new JLabel("0");
        turnosResumen = new JLabel("0");
        atencionesResumen = new JLabel("0");
        recaudadoResumen = new JLabel("$0.00");
        tarjetas.add(crearTarjeta("Pacientes registrados", pacientesResumen));
        tarjetas.add(crearTarjeta("Turnos disponibles", turnosResumen));
        tarjetas.add(crearTarjeta("Atenciones de hoy", atencionesResumen));
        tarjetas.add(crearTarjeta("Recaudación del día", recaudadoResumen));
        cuerpo.add(tarjetas);

        cuerpo.add(Box.createVerticalStrut(24));
        cuerpo.add(crearTituloSeccion("Accesos rápidos", "Elige una opción para continuar."));
        JPanel accesos = new JPanel(new GridLayout(1, 3, 14, 14));
        accesos.setOpaque(false);
        accesos.add(crearAcceso("Registrar paciente", "Añade una mascota a la lista.", "pacientes"));
        accesos.add(crearAcceso("Revisar agenda", "Consulta los turnos libres y ocupados.", "agenda"));
        accesos.add(crearAcceso("Atender y cobrar", "Registra una atención del día.", "atencion"));
        cuerpo.add(Box.createVerticalStrut(14));
        cuerpo.add(accesos);
        cuerpo.add(Box.createVerticalGlue());
        panel.add(cuerpo, BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearTarjeta(String titulo, JLabel valor) {
        JPanel tarjeta = new JPanel();
        tarjeta.setBackground(Color.WHITE);
        tarjeta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDE),
                BorderFactory.createEmptyBorder(18, 18, 18, 18)));
        tarjeta.setLayout(new BoxLayout(tarjeta, BoxLayout.Y_AXIS));

        JLabel textoTitulo = new JLabel(titulo);
        textoTitulo.setForeground(GRIS);
        textoTitulo.setFont(new Font("SansSerif", Font.PLAIN, 12));
        valor.setForeground(VERDE);
        valor.setFont(new Font("SansSerif", Font.BOLD, 25));
        tarjeta.add(textoTitulo);
        tarjeta.add(Box.createVerticalStrut(10));
        tarjeta.add(valor);
        return tarjeta;
    }

    private JPanel crearAcceso(String titulo, String detalle, final String tarjeta) {
        JPanel acceso = new JPanel(new BorderLayout(0, 10));
        acceso.setBackground(Color.WHITE);
        acceso.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDE),
                BorderFactory.createEmptyBorder(18, 18, 18, 18)));

        JLabel nombre = new JLabel(titulo);
        nombre.setForeground(TEXTO);
        nombre.setFont(new Font("SansSerif", Font.BOLD, 15));
        JLabel descripcion = new JLabel("<html>" + detalle + "</html>");
        descripcion.setForeground(GRIS);
        descripcion.setFont(new Font("SansSerif", Font.PLAIN, 12));
        JButton abrir = crearBoton("Abrir");
        abrir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarSeccion(tarjeta);
            }
        });
        acceso.add(nombre, BorderLayout.NORTH);
        acceso.add(descripcion, BorderLayout.CENTER);
        acceso.add(abrir, BorderLayout.SOUTH);
        return acceso;
    }

    private JPanel crearPanelPacientes() {
        JPanel panel = crearPagina();
        panel.add(crearTituloSeccion("Pacientes", "Registra, consulta y busca mascotas por nombre de paciente o dueño."),
                BorderLayout.NORTH);

        JPanel herramientas = new JPanel(new BorderLayout(10, 0));
        herramientas.setOpaque(false);
        buscarPacienteField = new JTextField();
        buscarPacienteField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        buscarPacienteField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDE),
                BorderFactory.createEmptyBorder(9, 10, 9, 10)));
        buscarPacienteField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ejecutarBusquedaPacientes();
            }
        });
        herramientas.add(buscarPacienteField, BorderLayout.CENTER);
        JButton buscar = crearBotonSecundario("Buscar");
        buscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ejecutarBusquedaPacientes();
            }
        });
        herramientas.add(buscar, BorderLayout.EAST);
        JButton registrar = crearBoton("Registrar paciente");
        registrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarFormularioPaciente();
            }
        });
        JPanel filaHerramientas = new JPanel(new BorderLayout(12, 0));
        filaHerramientas.setOpaque(false);
        filaHerramientas.add(herramientas, BorderLayout.CENTER);
        filaHerramientas.add(registrar, BorderLayout.EAST);
        JPanel cuerpo = new JPanel(new BorderLayout(0, 14));
        cuerpo.setOpaque(false);
        cuerpo.add(filaHerramientas, BorderLayout.NORTH);

        pacientesTableModel = crearModeloTabla(new String[] {
                "Ficha", "Mascota", "Especie", "Edad", "Peso (kg)", "Dueño", "Teléfono"
        });
        pacientesTable = crearTabla(pacientesTableModel);
        cuerpo.add(crearPanelTabla(pacientesTable), BorderLayout.CENTER);
        panel.add(cuerpo, BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelAgenda() {
        JPanel panel = crearPagina();
        JPanel encabezado = new JPanel();
        encabezado.setOpaque(false);
        encabezado.setLayout(new BoxLayout(encabezado, BoxLayout.Y_AXIS));
        encabezado.add(crearTituloSeccion("Agenda de turnos", "Turnos de una hora, de 09:00 a 16:00. Cada turno admite un paciente."));
        JPanel referencia = new JPanel();
        referencia.setOpaque(false);
        referencia.setLayout(new BoxLayout(referencia, BoxLayout.X_AXIS));
        referencia.add(etiquetaEstado("  Disponible  ", VERDE_CLARO, VERDE));
        referencia.add(Box.createHorizontalStrut(8));
        referencia.add(etiquetaEstado("  Ocupado  ", new Color(250, 234, 232), new Color(165, 74, 65)));
        encabezado.add(Box.createVerticalStrut(12));
        encabezado.add(referencia);
        panel.add(encabezado, BorderLayout.NORTH);

        turnosPanel = new JPanel(new GridLayout(0, 2, 14, 14));
        turnosPanel.setOpaque(false);
        String[] turnos = clinica.getTurnos();
        for (int i = 0; i < turnos.length; i++) {
            final int numeroTurno = i;
            JButton botonTurno = new JButton();
            botonTurno.setHorizontalAlignment(SwingConstants.LEFT);
            botonTurno.setForeground(Color.BLACK);
            botonTurno.setOpaque(true);
            botonTurno.setContentAreaFilled(true);
            botonTurno.setFocusPainted(false);
            botonTurno.setPreferredSize(new Dimension(280, 86));
            botonTurno.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    Paciente paciente = clinica.getPacientePorTurno(numeroTurno);
                    if (paciente != null) {
                        JOptionPane.showMessageDialog(VentanaPrincipal.this,
                                "Turno ocupado por " + paciente.getNombre()
                                        + " (ficha " + paciente.getNumeroFicha() + ").",
                                "Detalle del turno", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        mostrarSeccion("atencion");
                        seleccionarTurno(numeroTurno);
                    }
                }
            });
            turnosPanel.add(botonTurno);
            configurarBotonTurno(botonTurno, numeroTurno);
        }
        panel.add(new JScrollPane(turnosPanel), BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelAtencion() {
        JPanel panel = crearPagina();
        panel.add(crearTituloSeccion("Atender y cobrar", "Selecciona un paciente, un turno libre y la cantidad de vacunas."),
                BorderLayout.NORTH);

        JPanel formulario = new JPanel();
        formulario.setBackground(Color.WHITE);
        formulario.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDE),
                BorderFactory.createEmptyBorder(24, 24, 24, 24)));
        formulario.setLayout(new BoxLayout(formulario, BoxLayout.Y_AXIS));
        pacienteAtencionCombo = new JComboBox<Paciente>();
        turnoAtencionCombo = new JComboBox<String>();
        vacunasSpinner = new JSpinner(new SpinnerNumberModel(0, 0, 3, 1));
        vacunasSpinner.setPreferredSize(new Dimension(450, 54));
        vacunasSpinner.setMaximumSize(new Dimension(450, 54));
        JFormattedTextField campoVacunas =
                ((JSpinner.DefaultEditor) vacunasSpinner.getEditor()).getTextField();
        campoVacunas.setFont(new Font("SansSerif", Font.BOLD, 20));
        campoVacunas.setHorizontalAlignment(JTextField.CENTER);
        campoVacunas.setBackground(Color.WHITE);

        formulario.add(crearCampoFormulario("Paciente", pacienteAtencionCombo));
        formulario.add(Box.createVerticalStrut(18));
        formulario.add(crearCampoFormulario("Turno disponible", turnoAtencionCombo));
        formulario.add(Box.createVerticalStrut(18));
        formulario.add(crearCampoFormulario("Cantidad de vacunas (0 a 3 · $12 cada una)", vacunasSpinner));
        formulario.add(Box.createVerticalStrut(26));

        JButton confirmar = crearBoton("Registrar atención y cobrar");
        confirmar.setAlignmentX(Component.LEFT_ALIGNMENT);
        confirmar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registrarAtencion();
            }
        });
        formulario.add(confirmar);

        JPanel contenedorFormulario = new JPanel(new BorderLayout());
        contenedorFormulario.setOpaque(false);
        contenedorFormulario.add(formulario, BorderLayout.NORTH);
        panel.add(contenedorFormulario, BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelResumen() {
        JPanel panel = crearPagina();
        panel.add(crearTituloSeccion("Resumen del día", "Consulta las atenciones y vacunas registradas durante esta sesión."),
                BorderLayout.NORTH);

        JPanel cuerpo = new JPanel(new BorderLayout(0, 16));
        cuerpo.setOpaque(false);
        JPanel indicadores = new JPanel(new GridLayout(2, 3, 12, 12));
        indicadores.setOpaque(false);
        resumenRecaudado = new JLabel("$0.00");
        resumenAtenciones = new JLabel("0");
        resumenPerros = new JLabel("0");
        resumenGatos = new JLabel("0");
        resumenConejos = new JLabel("0");
        resumenVacunas = new JLabel("0");
        indicadores.add(crearTarjeta("Total recaudado", resumenRecaudado));
        indicadores.add(crearTarjeta("Atenciones", resumenAtenciones));
        indicadores.add(crearTarjeta("Atenciones de perros", resumenPerros));
        indicadores.add(crearTarjeta("Atenciones de gatos", resumenGatos));
        indicadores.add(crearTarjeta("Atenciones de conejos", resumenConejos));
        indicadores.add(crearTarjeta("Vacunas aplicadas", resumenVacunas));
        cuerpo.add(indicadores, BorderLayout.NORTH);

        atencionesTableModel = crearModeloTabla(new String[] {
                "Turno", "Ficha", "Paciente", "Especie", "Consulta", "Vacunas", "Total"
        });
        JTable tabla = crearTabla(atencionesTableModel);
        cuerpo.add(crearPanelTabla(tabla), BorderLayout.CENTER);
        panel.add(cuerpo, BorderLayout.CENTER);

        JButton actualizar = crearBotonSecundario("Actualizar resumen");
        actualizar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                actualizarVistas();
            }
        });
        JPanel pie = new JPanel(new BorderLayout());
        pie.setOpaque(false);
        pie.add(actualizar, BorderLayout.EAST);
        panel.add(pie, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel crearPagina() {
        JPanel pagina = new JPanel();
        pagina.setBackground(FONDO);
        pagina.setBorder(BorderFactory.createEmptyBorder(24, 30, 24, 30));
        pagina.setLayout(new BorderLayout(0, 18));
        return pagina;
    }

    private JPanel crearTituloSeccion(String titulo, String descripcion) {
        JPanel bloque = new JPanel();
        bloque.setOpaque(false);
        bloque.setLayout(new BoxLayout(bloque, BoxLayout.Y_AXIS));
        JLabel encabezado = new JLabel(titulo);
        encabezado.setForeground(TEXTO);
        encabezado.setFont(new Font("SansSerif", Font.BOLD, 20));
        JLabel detalle = new JLabel(descripcion);
        detalle.setForeground(GRIS);
        detalle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        bloque.add(encabezado);
        bloque.add(Box.createVerticalStrut(5));
        bloque.add(detalle);
        return bloque;
    }

    private JPanel crearCampoFormulario(String etiqueta, Component campo) {
        JPanel bloque = new JPanel();
        bloque.setOpaque(false);
        bloque.setLayout(new BoxLayout(bloque, BoxLayout.Y_AXIS));
        JLabel label = new JLabel(etiqueta);
        label.setForeground(TEXTO);
        label.setFont(new Font("SansSerif", Font.BOLD, 13));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        campo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        campo.setPreferredSize(new Dimension(450, 40));
        bloque.add(label);
        bloque.add(Box.createVerticalStrut(7));
        bloque.add(campo);
        bloque.setAlignmentX(Component.LEFT_ALIGNMENT);
        return bloque;
    }

    private JLabel etiquetaEstado(String texto, Color fondo, Color colorTexto) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setOpaque(true);
        etiqueta.setBackground(fondo);
        etiqueta.setForeground(colorTexto);
        etiqueta.setFont(new Font("SansSerif", Font.BOLD, 12));
        etiqueta.setBorder(BorderFactory.createEmptyBorder(7, 9, 7, 9));
        return etiqueta;
    }

    private DefaultTableModel crearModeloTabla(String[] columnas) {
        return new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    private JTable crearTabla(DefaultTableModel modelo) {
        JTable tabla = new JTable(modelo);
        tabla.setRowHeight(34);
        tabla.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tabla.setForeground(TEXTO);
        tabla.setGridColor(BORDE);
        tabla.setShowVerticalLines(false);
        tabla.setSelectionBackground(VERDE_CLARO);
        tabla.setSelectionForeground(TEXTO);
        tabla.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        tabla.getTableHeader().setBackground(new Color(239, 243, 244));
        tabla.getTableHeader().setForeground(TEXTO);
        tabla.getTableHeader().setReorderingAllowed(false);
        return tabla;
    }

    private JPanel crearPanelTabla(JTable tabla) {
        JPanel tarjeta = new JPanel(new BorderLayout());
        tarjeta.setBackground(Color.WHITE);
        tarjeta.setBorder(BorderFactory.createLineBorder(BORDE));
        tarjeta.add(new JScrollPane(tabla), BorderLayout.CENTER);
        return tarjeta;
    }

    private JButton crearBoton(String texto) {
        JButton boton = new JButton(texto);
        boton.setForeground(Color.BLACK);
        boton.setBackground(VERDE);
        boton.setFont(new Font("SansSerif", Font.BOLD, 13));
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createEmptyBorder(11, 16, 11, 16));
        return boton;
    }

    private JButton crearBotonSecundario(String texto) {
        JButton boton = new JButton(texto);
        boton.setForeground(Color.BLACK);
        boton.setBackground(VERDE_CLARO);
        boton.setFont(new Font("SansSerif", Font.BOLD, 13));
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createEmptyBorder(10, 16, 10, 16));
        return boton;
    }

    private void mostrarSeccion(String tarjeta) {
        String titulo = "Inicio";
        if (tarjeta.equals("pacientes")) {
            titulo = "Pacientes";
            actualizarTablaPacientes(buscarPacienteField == null ? "" : buscarPacienteField.getText());
        } else if (tarjeta.equals("agenda")) {
            titulo = "Agenda de turnos";
            actualizarAgenda();
        } else if (tarjeta.equals("atencion")) {
            titulo = "Atender y cobrar";
            actualizarCombosAtencion();
        } else if (tarjeta.equals("resumen")) {
            titulo = "Resumen del día";
            actualizarTablaAtenciones();
        }
        tituloPagina.setText(titulo);
        actualizarTarjetas();
        cardLayout.show(contenido, tarjeta);
    }

    private void actualizarVistas() {
        actualizarTarjetas();
        if (pacientesTableModel != null) {
            actualizarTablaPacientes(buscarPacienteField.getText());
        }
        if (atencionesTableModel != null) {
            actualizarTablaAtenciones();
        }
        actualizarAgenda();
        actualizarCombosAtencion();
    }

    private void actualizarTarjetas() {
        if (pacientesResumen != null) {
            pacientesResumen.setText(String.valueOf(clinica.getPacientes().size()));
            turnosResumen.setText(String.valueOf(clinica.contarTurnosDisponibles()));
            atencionesResumen.setText(String.valueOf(clinica.getAtenciones().size()));
            recaudadoResumen.setText(String.format(Locale.US, "$%.2f", clinica.getTotalRecaudado()));
        }
        if (resumenRecaudado != null) {
            resumenRecaudado.setText(String.format(Locale.US, "$%.2f", clinica.getTotalRecaudado()));
            resumenAtenciones.setText(String.valueOf(clinica.getAtenciones().size()));
            resumenPerros.setText(String.valueOf(clinica.contarAtencionesPorEspecie("Perro")));
            resumenGatos.setText(String.valueOf(clinica.contarAtencionesPorEspecie("Gato")));
            resumenConejos.setText(String.valueOf(clinica.contarAtencionesPorEspecie("Conejo")));
            resumenVacunas.setText(String.valueOf(clinica.contarVacunasAplicadas()));
        }
    }

    private void actualizarTablaPacientes(String busqueda) {
        if (pacientesTableModel == null) {
            return;
        }
        pacientesTableModel.setRowCount(0);
        String consulta = busqueda.trim().toLowerCase();
        ArrayList<Paciente> pacientes = clinica.getPacientes();
        for (int i = 0; i < pacientes.size(); i++) {
            Paciente paciente = pacientes.get(i);
            String ficha = String.valueOf(paciente.getNumeroFicha());
            if (consulta.length() == 0
                    || paciente.getNombre().toLowerCase().contains(consulta)
                    || paciente.getNombreDueno().toLowerCase().contains(consulta)
                    || ficha.contains(consulta)) {
                pacientesTableModel.addRow(new Object[] {
                        ficha,
                        paciente.getNombre(),
                        paciente.getEspecie(),
                        paciente.getEdad() + " años",
                        String.format(Locale.US, "%.2f", paciente.getPeso()),
                        paciente.getNombreDueno(),
                        paciente.getTelefono().length() == 0 ? "No especificado" : paciente.getTelefono()
                });
            }
        }
    }

    private void ejecutarBusquedaPacientes() {
        String consulta = buscarPacienteField.getText().trim();
        actualizarTablaPacientes(consulta);
        if (consulta.length() > 0 && pacientesTableModel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this,
                    "No se encontraron pacientes con ese nombre o número de ficha.",
                    "Sin resultados", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void actualizarTablaAtenciones() {
        if (atencionesTableModel == null) {
            return;
        }
        atencionesTableModel.setRowCount(0);
        ArrayList<Atencion> atenciones = clinica.getAtenciones();
        for (int i = 0; i < atenciones.size(); i++) {
            Atencion atencion = atenciones.get(i);
            Paciente paciente = atencion.getPaciente();
            atencionesTableModel.addRow(new Object[] {
                    atencion.getTurno(),
                    paciente.getNumeroFicha(),
                    paciente.getNombre(),
                    paciente.getEspecie(),
                    String.format(Locale.US, "$%.2f", atencion.getValorConsulta()),
                    atencion.getCantidadVacunas(),
                    String.format(Locale.US, "$%.2f", atencion.getTotal())
            });
        }
    }

    private void actualizarAgenda() {
        if (turnosPanel == null) {
            return;
        }
        for (int i = 0; i < turnosPanel.getComponentCount(); i++) {
            configurarBotonTurno((JButton) turnosPanel.getComponent(i), i);
        }
    }

    private void configurarBotonTurno(JButton boton, int numeroTurno) {
        String turno = clinica.getTurnos()[numeroTurno];
        Paciente paciente = clinica.getPacientePorTurno(numeroTurno);
        boton.setForeground(Color.BLACK);
        boton.setOpaque(true);
        boton.setContentAreaFilled(true);
        if (paciente == null) {
            boton.setText("<html><b>" + turno + "</b><br><font color='#000000'>Disponible · Reservar atención</font></html>");
            boton.setBackground(TURNO_DISPONIBLE);
            boton.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(115, 190, 130), 2),
                    BorderFactory.createEmptyBorder(16, 18, 16, 18)));
        } else {
            boton.setText("<html><b>" + turno + "</b><br><font color='#000000'>Ocupado · "
                    + paciente.getNombre() + "</font></html>");
            boton.setBackground(TURNO_OCUPADO);
            boton.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(220, 115, 125), 2),
                    BorderFactory.createEmptyBorder(16, 18, 16, 18)));
        }
    }

    private void actualizarCombosAtencion() {
        if (pacienteAtencionCombo == null) {
            return;
        }
        Paciente seleccionado = (Paciente) pacienteAtencionCombo.getSelectedItem();
        pacienteAtencionCombo.removeAllItems();
        for (int i = 0; i < clinica.getPacientes().size(); i++) {
            pacienteAtencionCombo.addItem(clinica.getPacientes().get(i));
        }
        if (seleccionado != null) {
            for (int i = 0; i < pacienteAtencionCombo.getItemCount(); i++) {
                if (pacienteAtencionCombo.getItemAt(i).getNumeroFicha() == seleccionado.getNumeroFicha()) {
                    pacienteAtencionCombo.setSelectedIndex(i);
                    break;
                }
            }
        }

        String turnoSeleccionado = (String) turnoAtencionCombo.getSelectedItem();
        turnoAtencionCombo.removeAllItems();
        for (int i = 0; i < clinica.getTurnos().length; i++) {
            if (clinica.getPacientePorTurno(i) == null) {
                turnoAtencionCombo.addItem((i + 1) + " - " + clinica.getTurnos()[i]);
            }
        }
        if (turnoSeleccionado != null) {
            for (int i = 0; i < turnoAtencionCombo.getItemCount(); i++) {
                if (turnoAtencionCombo.getItemAt(i).equals(turnoSeleccionado)) {
                    turnoAtencionCombo.setSelectedIndex(i);
                    break;
                }
            }
        }
    }

    private void seleccionarTurno(int numeroTurno) {
        actualizarCombosAtencion();
        String opcion = (numeroTurno + 1) + " - " + clinica.getTurnos()[numeroTurno];
        turnoAtencionCombo.setSelectedItem(opcion);
    }

    private void mostrarFormularioPaciente() {
        JTextField nombre = new JTextField(18);
        JComboBox<String> especie = new JComboBox<String>(new String[] {"Perro", "Gato", "Conejo"});
        JTextField edad = new JTextField(18);
        JTextField peso = new JTextField(18);
        JTextField dueno = new JTextField(18);
        JTextField telefono = new JTextField(18);

        JPanel formulario = new JPanel(new GridLayout(0, 2, 10, 9));
        formulario.add(new JLabel("Nombre del animal:"));
        formulario.add(nombre);
        formulario.add(new JLabel("Especie:"));
        formulario.add(especie);
        formulario.add(new JLabel("Edad en años:"));
        formulario.add(edad);
        formulario.add(new JLabel("Peso en kilos:"));
        formulario.add(peso);
        formulario.add(new JLabel("Nombre del dueño:"));
        formulario.add(dueno);
        formulario.add(new JLabel("Teléfono:"));
        formulario.add(telefono);

        int resultado = JOptionPane.showConfirmDialog(this, formulario,
                "Registrar paciente", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (resultado != JOptionPane.OK_OPTION) {
            return;
        }

        try {
            String nombreAnimal = nombre.getText().trim();
            String nombreDueno = dueno.getText().trim();
            String numeroTelefono = telefono.getText().trim();
            int edadAnimal = Integer.parseInt(edad.getText().trim());
            double pesoAnimal = Double.parseDouble(peso.getText().trim().replace(',', '.'));

            if (nombreAnimal.length() == 0 || nombreDueno.length() == 0 || numeroTelefono.length() == 0) {
                mostrarError("Completa el nombre del animal, del dueño y el teléfono.");
                return;
            }
            if (edadAnimal < 0) {
                mostrarError("La edad no puede ser negativa.");
                return;
            }
            if (pesoAnimal <= 0 || Double.isNaN(pesoAnimal) || Double.isInfinite(pesoAnimal)) {
                mostrarError("El peso debe ser un número mayor que cero.");
                return;
            }

            Paciente paciente;
            String especieElegida = (String) especie.getSelectedItem();
            if (especieElegida.equals("Perro")) {
                paciente = new Perro(0, nombreAnimal, edadAnimal, pesoAnimal, nombreDueno, numeroTelefono);
            } else if (especieElegida.equals("Gato")) {
                paciente = new Gato(0, nombreAnimal, edadAnimal, pesoAnimal, nombreDueno, numeroTelefono);
            } else {
                paciente = new Conejo(0, nombreAnimal, edadAnimal, pesoAnimal, nombreDueno, numeroTelefono);
            }
            clinica.registrarPaciente(paciente);
            actualizarVistas();
            JOptionPane.showMessageDialog(this,
                    "Se registró a " + paciente.getNombre() + " (" + paciente.getEspecie()
                            + ") con la ficha " + paciente.getNumeroFicha() + ".",
                    "Paciente registrado", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException e) {
            mostrarError("La edad debe ser un entero y el peso debe ser un número válido.");
        }
    }

    private void registrarAtencion() {
        Paciente paciente = (Paciente) pacienteAtencionCombo.getSelectedItem();
        String turnoElegido = (String) turnoAtencionCombo.getSelectedItem();
        if (paciente == null) {
            mostrarError("Registra o selecciona un paciente antes de continuar.");
            return;
        }
        if (turnoElegido == null) {
            mostrarError("No quedan turnos disponibles.");
            return;
        }

        int numeroTurno = Integer.parseInt(turnoElegido.substring(0, turnoElegido.indexOf(" - "))) - 1;
        int vacunas = ((Integer) vacunasSpinner.getValue()).intValue();
        Atencion atencion = clinica.atenderPaciente(numeroTurno, paciente, vacunas);
        if (atencion == null) {
            mostrarError("Ese turno ya no está disponible. Actualiza la agenda y elige otro.");
            actualizarVistas();
            return;
        }

        actualizarVistas();
        String detalle = "Atención registrada para " + paciente.getNombre()
                + " a las " + atencion.getTurno() + ".\n\n"
                + String.format(Locale.US, "Consulta antes del descuento: $%.2f%n", atencion.getValorConsultaAntesDescuento())
                + String.format(Locale.US, "Descuento en consulta: -$%.2f%n", atencion.getDescuento())
                + String.format(Locale.US, "Consulta a cobrar: $%.2f%n", atencion.getValorConsulta())
                + String.format(Locale.US, "Vacunas (%d): $%.2f%n", vacunas, atencion.getValorVacunas())
                + String.format(Locale.US, "TOTAL: $%.2f", atencion.getTotal());
        JOptionPane.showMessageDialog(this, detalle, "Detalle del cobro", JOptionPane.INFORMATION_MESSAGE);
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Revisa los datos", JOptionPane.WARNING_MESSAGE);
    }

    private void cargarPacientesIniciales() {
        clinica.registrarPaciente(new Perro(1, "Firulais", 12, 30.0, "Andrés Mora", "0991234567"));
        clinica.registrarPaciente(new Gato(2, "Misha", 3, 4.5, "Carla Vega", "0987654321"));
        clinica.registrarPaciente(new Conejo(3, "Tambor", 2, 1.8, "Carla Vega", ""));
        clinica.registrarPaciente(new Perro(4, "Rocky", 4, 12.0, "Pedro Ruiz", "0975551234"));
    }
}
