package UI;

import Controladora.CitaControladora;
import DAO.CitaDAO;
import DAO.MedicoDAO;
import DAO.PacienteDAO;
import ED.LinkedList;
import Entidad.Cita;
import Entidad.Medico;
import Entidad.Paciente;


import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;

public class FormularioCita extends JDialog {

    private JComboBox<Paciente> comboPacientes;
    private JComboBox<Medico> comboMedicos;
    private JTextField txtFecha;
    private JTextField txtHora;
    private JFrame parent;

    public FormularioCita(JFrame parent) {
        super(parent, "Nueva Cita", true);
        setSize(400, 300);
        setLocationRelativeTo(parent);
        this.parent = parent;

        inicializarComponentes();
        cargarCombos();
    }

    private void inicializarComponentes() {
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        comboPacientes = new JComboBox<>();

        comboMedicos = new JComboBox<>();

        txtFecha = new JTextField();
        txtHora = new JTextField();

        panel.add(new JLabel("Paciente:"));
        panel.add(comboPacientes);

        panel.add(new JLabel("Médico:"));
        panel.add(comboMedicos);

        panel.add(new JLabel("Fecha (YYYY-MM-DD):"));
        panel.add(txtFecha);

        panel.add(new JLabel("Hora (HH:MM) 24H:"));
        panel.add(txtHora);

        JButton btnGuardar = new JButton("Guardar");
        JButton btnCancelar = new JButton("Cancelar");

        panel.add(btnGuardar);
        panel.add(btnCancelar);

        add(panel);

        btnCancelar.addActionListener(e -> dispose());

        btnGuardar.addActionListener(e -> {
            crearPaciente();
        });
    }

    private void crearPaciente(){
        if(comboPacientes.getSelectedItem() == null || comboMedicos.getSelectedItem() == null){
            JOptionPane.showMessageDialog(this,"Debe seleccionar un paciente y un medico","Error",JOptionPane.WARNING_MESSAGE);
            return;
        }

        Paciente paciente = (Paciente) comboPacientes.getSelectedItem();
        Medico medico = (Medico) comboMedicos.getSelectedItem();

        LocalDate fecha;
        try {
            fecha = LocalDate.parse(txtFecha.getText());
        }catch (Exception a){
            JOptionPane.showMessageDialog(this,"Fecha invalida (formato yyyy-MM-dd)","Error",JOptionPane.ERROR_MESSAGE);
            return;
        }

        LocalTime hora;
        try {
            hora = LocalTime.parse(txtHora.getText());
        }catch (Exception a){
            JOptionPane.showMessageDialog(this,"Hora invalida (formato HH:mm)","Error",JOptionPane.ERROR_MESSAGE);
            return;
        }

        String estado = "Pendiente";

        CitaControladora controladora = new CitaControladora();
        int ok = controladora.addCita(paciente,medico,fecha,hora,estado);


        if (ok == 1){
            JOptionPane.showMessageDialog(this,
                    "No puede crear cita en una fecha pasada ",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (ok == 2){
            JOptionPane.showMessageDialog(this,
                    "No puede crear una cita en una hora pasada",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (ok == 3){
            JOptionPane.showMessageDialog(this,
                    "No puede crear una cita fuera del horario laboral (7:00-18:00)",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (ok == 4){
            JOptionPane.showMessageDialog(this,
                    "No puede crear dos citas con el mismo medico a la misma hora",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (ok == 5){
            JOptionPane.showMessageDialog(this,
                    "No puede crear dos citas con el mismo paciente a la misma hora",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }


        if(ok == 0){
            JOptionPane.showMessageDialog(this,
                    "Cita creada correctamente",
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE);

            if(parent instanceof PantallaPrincipal){
                ((PantallaPrincipal)parent).cargarCitas();
            }

            dispose();
        }else {
            JOptionPane.showMessageDialog(this,"Error al guardar la cita","Error",JOptionPane.ERROR_MESSAGE);
            return;
        }
    }

    private void cargarCombos(){
        DefaultComboBoxModel<Paciente> modelo_pacientes = (DefaultComboBoxModel<Paciente>) comboPacientes.getModel();
        DefaultComboBoxModel<Medico> modelo_medico = (DefaultComboBoxModel<Medico>) comboMedicos.getModel();

        modelo_pacientes.removeAllElements();
        modelo_medico.removeAllElements();

        PacienteDAO dao_paciente = new PacienteDAO();
        MedicoDAO dao_medico = new MedicoDAO();

        LinkedList<Paciente> pacientes = dao_paciente.obtenerPacientes();
        LinkedList<Medico> medicos = dao_medico.obtenerMedicos();

        for(int i = 0; i < pacientes.size(); i++){
            modelo_pacientes.addElement(pacientes.get(i));
        }

        for(int i = 0; i < medicos.size(); i++){
            modelo_medico.addElement(medicos.get(i));
        }
    }
}