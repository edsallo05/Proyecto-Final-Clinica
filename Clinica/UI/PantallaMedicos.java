package UI;

import Controladora.MedicoControladora;
import DAO.CitaDAO;
import DAO.MedicoDAO;
import DAO.PacienteDAO;
import ED.LinkedList;
import Entidad.Medico;
import Entidad.Paciente;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import java.awt.*;

public class PantallaMedicos extends JFrame {

    private JTable tablaMedicos;
    private DefaultTableModel modeloTabla;
    private MedicoControladora controladora = new MedicoControladora();

    public PantallaMedicos() {
        setTitle("Gestión de Médicos");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        inicializarComponentes();
        cargarMedicos();
    }

    private void inicializarComponentes() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // TÍTULO
        JLabel lblTitulo = new JLabel("Médicos", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        panelPrincipal.add(lblTitulo, BorderLayout.NORTH);

        // TABLA
        modeloTabla = new DefaultTableModel(
                new Object[]{"ID","Nombre", "Especialidad"},
                0
        );

        tablaMedicos = new JTable(modeloTabla);
        TableColumn colId = tablaMedicos.getColumnModel().getColumn(0);
        colId.setMinWidth(0);
        colId.setMaxWidth(0);
        colId.setPreferredWidth(0);
        JScrollPane scroll = new JScrollPane(tablaMedicos);
        panelPrincipal.add(scroll, BorderLayout.CENTER);

        // BOTONES
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));

        JButton btnAgregar = new JButton("Agregar");
        JButton btnEditar = new JButton("Editar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnCerrar = new JButton("Cerrar");

        panelBotones.add(btnAgregar);
        panelBotones.add(btnEditar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnCerrar);

        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        add(panelPrincipal);

        // ACCIONES
        btnAgregar.addActionListener(e -> agregarMedico());
        btnEditar.addActionListener(e -> editarMedico());
        btnEliminar.addActionListener(e -> eliminarMedico());
        btnCerrar.addActionListener(e -> dispose());
    }

    // =========================
    // ACCIONES CRUD (INTERFAZ)
    // =========================

    private void agregarMedico() {
        JTextField txtNombre = new JTextField();
        JTextField txtEspecialidad = new JTextField();

        Object[] formulario = {
                "Nombre:", txtNombre,
                "Especialidad:", txtEspecialidad
        };

        int opcion = JOptionPane.showConfirmDialog(
                this,
                formulario,
                "Nuevo Médico",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (opcion == JOptionPane.OK_OPTION) {

            int estado = controladora.addMedico(txtNombre.getText(),txtEspecialidad.getText());

            if(estado == 1){
                JOptionPane.showMessageDialog(this,"Nombre invalido","Error",JOptionPane.ERROR_MESSAGE);
                return;
            }

            if(estado == 2){
                JOptionPane.showMessageDialog(this,"especialidad invalida","Error",JOptionPane.ERROR_MESSAGE);
                return;
            }

            if(estado == 0){
                cargarMedicos();
                JOptionPane.showMessageDialog(this,"Medico guardado correctamente");
            }else {
                JOptionPane.showMessageDialog(this,"Error al guardar el medico vuelva a intentarlo","Error",JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void editarMedico() {
        int filaSeleccionada = tablaMedicos.getSelectedRow();



        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione un médico para editar",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) tablaMedicos.getValueAt(filaSeleccionada,0);

        if (controladora.check_cita(id)) {
            JOptionPane.showMessageDialog(this, "No puedes cambiar un medico con citas pendientes", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        JTextField txtNombre = new JTextField(
                modeloTabla.getValueAt(filaSeleccionada, 1).toString()
        );
        JTextField txtEspecialidad = new JTextField(
                modeloTabla.getValueAt(filaSeleccionada, 2).toString()
        );

        Object[] formulario = {
                "Nombre:", txtNombre,
                "Especialidad:", txtEspecialidad
        };

        int opcion = JOptionPane.showConfirmDialog(
                this,
                formulario,
                "Editar Médico",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (opcion == JOptionPane.OK_OPTION) {
            int estado = controladora.updateMedico(id,txtNombre.getText(),txtEspecialidad.getText());

            if(estado == 1){
                JOptionPane.showMessageDialog(this,"Nombre invalido","Error",JOptionPane.ERROR_MESSAGE);
                return;
            }

            if(estado == 2){
                JOptionPane.showMessageDialog(this,"especialidad invalida","Error",JOptionPane.ERROR_MESSAGE);
                return;
            }

            if(estado == 0){
                cargarMedicos();
                JOptionPane.showMessageDialog(this,"Medico guardado correctamente");
            }else {
                JOptionPane.showMessageDialog(this,"Error al guardar el medico vuelva a intentarlo","Error",JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void eliminarMedico() {
        int filaSeleccionada = tablaMedicos.getSelectedRow();



        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione un médico para eliminar",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) tablaMedicos.getValueAt(filaSeleccionada,0);

        if (controladora.check_cita(id)) {
            JOptionPane.showMessageDialog(this, "No puedes eliminar un medico con citas pendientes", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(
                this,
                "¿Está seguro de eliminar el médico?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmacion == JOptionPane.YES_OPTION) {
            boolean estado = controladora.deleteMedico(id);

            if(estado){
                cargarMedicos();
                JOptionPane.showMessageDialog(this,"Medico eliminado correctamente");
            }else {
                JOptionPane.showMessageDialog(this,"Error al eliminar el medico vuelva a intentarlo","Error",JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public void cargarMedicos(){

        LinkedList<Medico> medicos = controladora.listarMedicos();

        DefaultTableModel modelo = (DefaultTableModel) tablaMedicos.getModel();

        modelo.setRowCount(0);

        for(int i = 0; i < medicos.size(); i++){
            Object[] fila = {
                    medicos.get(i).getId(),
                    medicos.get(i).getNombre(),
                    medicos.get(i).getEspecialidad()
            };
            modelo.addRow(fila);
        }
    }
}
