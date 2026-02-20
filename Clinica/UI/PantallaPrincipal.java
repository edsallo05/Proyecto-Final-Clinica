package UI;

import Controladora.CitaControladora;
import DAO.CitaDAO;
import DAO.PacienteDAO;
import ED.LinkedList;
import ED.Stack;
import Entidad.Cita;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import java.awt.*;

public class PantallaPrincipal extends JFrame {

    private JTable tablaCitas;
    private DefaultTableModel modeloTabla;
    private Stack<Cita> historial = new Stack<>();
    private CitaControladora controladora = new CitaControladora();

    public PantallaPrincipal() {
        setTitle("Sistema de Gestión de Citas Médicas");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        inicializarComponentes();
        cargarCitas();
    }

    private void inicializarComponentes() {
        // PANEL PRINCIPAL
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // TÍTULO
        JLabel lblTitulo = new JLabel("Citas Programadas", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        panelPrincipal.add(lblTitulo, BorderLayout.NORTH);

        // TABLA DE CITAS
        modeloTabla = new DefaultTableModel(
                new Object[]{"ID","Fecha", "Hora", "Paciente", "Médico", "Especialidad", "Estado"},
                0
        );

        tablaCitas = new JTable(modeloTabla);
        TableColumn colId = tablaCitas.getColumnModel().getColumn(0);
        colId.setMinWidth(0);
        colId.setMaxWidth(0);
        colId.setPreferredWidth(0);
        JScrollPane scrollTabla = new JScrollPane(tablaCitas);
        panelPrincipal.add(scrollTabla, BorderLayout.CENTER);

        // PANEL DE BOTONES
        JPanel panelBotones = new JPanel(new GridLayout(2, 4, 10, 10));

        JButton btnNuevaCita = new JButton("Nueva Cita");
        JButton btnMarcarAtendida = new JButton("Marcar Atendida");
        JButton btnCancelarCita = new JButton("Cancelar Cita");
        JButton btnVerHistorial = new JButton("Ver Historial");
        JButton btnMedicos = new JButton("Médicos");
        JButton btnPacientes = new JButton("Pacientes");
        JButton btnSalir = new JButton("Salir");
        JButton btnEliminarCita = new JButton("Eliminar Cita");

        panelBotones.add(btnNuevaCita);
        panelBotones.add(btnMarcarAtendida);
        panelBotones.add(btnCancelarCita);
        panelBotones.add(btnVerHistorial);
        panelBotones.add(btnMedicos);
        panelBotones.add(btnPacientes);
        panelBotones.add(btnEliminarCita); // espacio vacío
        panelBotones.add(btnSalir);

        btnPacientes.addActionListener(e -> {
            new PantallaPacientes().setVisible(true);
        });

        btnMedicos.addActionListener(e -> {
            new PantallaMedicos().setVisible(true);
        });

        btnVerHistorial.addActionListener(e -> {
            new PantallaHistorial().setVisible(true);
        });

        btnNuevaCita.addActionListener(e -> {
            new FormularioCita(this).setVisible(true);
        });

        btnEliminarCita.addActionListener(e -> {
            eliminarCita();
        });

        btnMarcarAtendida.addActionListener(e -> {
            marcarAtendida();
        });

        btnCancelarCita.addActionListener(e -> {
            cancelar();
        });

        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        add(panelPrincipal);

        // ACCIONES BÁSICAS
        btnSalir.addActionListener(e -> System.exit(0));
    }

    public void cargarCitas(){
        LinkedList<Cita> citas = controladora.listarCitas();

        DefaultTableModel modelo = (DefaultTableModel) tablaCitas.getModel();

        modelo.setRowCount(0);

        for(int i = 0; i < citas.size(); i++){
            Object[] fila = {
                    citas.get(i).getId(),
                    citas.get(i).getFecha(),
                    citas.get(i).getHora(),
                    citas.get(i).getPaciente().getNombre(),
                    citas.get(i).getMedico().getNombre(),
                    citas.get(i).getMedico().getEspecialidad(),
                    citas.get(i).getEstado()
            };
            modelo.addRow(fila);
        }
    }

    public void eliminarCita(){
        int filaSeleccionada = tablaCitas.getSelectedRow();

        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione una cita para eliminarla",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(
                this,
                "¿Está seguro de eliminar el paciente?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmacion == JOptionPane.YES_OPTION) {
            int id = (int) modeloTabla.getValueAt(filaSeleccionada,0);

            boolean estado = controladora.deleteCita(id);

            if(estado){
                cargarCitas();
                JOptionPane.showMessageDialog(this,"Cita eliminada correctamente");
            }else {
                JOptionPane.showMessageDialog(this,"Error al eliminar la cita vuelva a intentarlo","Error",JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public void marcarAtendida(){
        int filaSeleccionada = tablaCitas.getSelectedRow();

        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione una cita para marcarla como atendida",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(
                this,
                "¿Está seguro de que quieres marcar esta cita como atendida una vez hecho no la puedes desmarcar?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmacion == JOptionPane.YES_OPTION) {
            int id = (int) modeloTabla.getValueAt(filaSeleccionada,0);

            boolean estado = controladora.citaAtendida(id);

            if(estado){
                cargarCitas();
                JOptionPane.showMessageDialog(this,"Cita atendida correctamente");
            }else {
                JOptionPane.showMessageDialog(this,"Error vuelva a intentarlo","Error",JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public void cancelar(){
        int filaSeleccionada = tablaCitas.getSelectedRow();

        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione una cita para cancelarla como atendida",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(
                this,
                "¿Está seguro de que quieres cancelar esta cita?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmacion == JOptionPane.YES_OPTION) {
            int id = (int) modeloTabla.getValueAt(filaSeleccionada,0);

            boolean estado = controladora.cancelCita(id);

            if(estado){
                cargarCitas();
                JOptionPane.showMessageDialog(this,"Cita cancelada");
            }else {
                JOptionPane.showMessageDialog(this,"Error vuelva a intentarlo","Error",JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
