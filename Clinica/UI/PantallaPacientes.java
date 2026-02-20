package UI;

import Controladora.PacienteControladora;
import DAO.CitaDAO;
import DAO.PacienteDAO;
import ED.LinkedList;
import Entidad.Paciente;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import java.awt.*;

public class PantallaPacientes extends JFrame {

    private JTable tablaPacientes;
    private DefaultTableModel modeloTabla;
    private PacienteControladora controladora = new PacienteControladora();

    public PantallaPacientes() {
        setTitle("Gestión de Pacientes");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        inicializarComponentes();
        cargarPacientes();
    }

    private void inicializarComponentes() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // TÍTULO
        JLabel lblTitulo = new JLabel("Pacientes", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        panelPrincipal.add(lblTitulo, BorderLayout.NORTH);

        // TABLA
        modeloTabla = new DefaultTableModel(
                new Object[]{"ID","Nombre", "Teléfono", "Email"},
                0
        );

        tablaPacientes = new JTable(modeloTabla);
        TableColumn colId = tablaPacientes.getColumnModel().getColumn(0);
        colId.setMinWidth(0);
        colId.setMaxWidth(0);
        colId.setPreferredWidth(0);
        JScrollPane scroll = new JScrollPane(tablaPacientes);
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
        btnAgregar.addActionListener(e -> agregarPaciente());
        btnEditar.addActionListener(e -> editarPaciente());
        btnEliminar.addActionListener(e -> eliminarPaciente());
        btnCerrar.addActionListener(e -> dispose());
    }

    private void agregarPaciente() {
        JTextField txtNombre = new JTextField();
        JTextField txtTelefono = new JTextField();
        JTextField txtEmail = new JTextField();

        Object[] formulario = {
                "Nombre:", txtNombre,
                "Teléfono:", txtTelefono,
                "Email:", txtEmail
        };

        int opcion = JOptionPane.showConfirmDialog(
                this,
                formulario,
                "Nuevo Paciente",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (opcion == JOptionPane.OK_OPTION) {
            int estado = controladora.addPaciente(txtNombre.getText(),txtTelefono.getText(),txtEmail.getText());

            if(estado == 1){
                JOptionPane.showMessageDialog(this,"Nombre invalido","Error",JOptionPane.ERROR_MESSAGE);
                return;
            }

            if(estado == 2){
                JOptionPane.showMessageDialog(this,"Telefono invalido","Error",JOptionPane.ERROR_MESSAGE);
                return;
            }

            if(estado == 3){
                JOptionPane.showMessageDialog(this,"Email invalido","Error",JOptionPane.ERROR_MESSAGE);
                return;
            }

            if(estado == 0){
                cargarPacientes();
                JOptionPane.showMessageDialog(this,"Paciente guardado correctamente");
            }else {
                JOptionPane.showMessageDialog(this,"Error al guardar el paciente vuelva a intentarlo","Error",JOptionPane.ERROR_MESSAGE);
            }
        }



    }

    private void editarPaciente() {
        int filaSeleccionada = tablaPacientes.getSelectedRow();


        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione un paciente para editar",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) tablaPacientes.getValueAt(filaSeleccionada,0);


        if (controladora.check_cita(id)) {
            JOptionPane.showMessageDialog(this, "No puedes cambiar un paciente con citas pendientes", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        JTextField txtNombre = new JTextField(
                modeloTabla.getValueAt(filaSeleccionada, 1).toString()
        );
        JTextField txtTelefono = new JTextField(
                modeloTabla.getValueAt(filaSeleccionada, 2).toString()
        );
        JTextField txtEmail = new JTextField(
                modeloTabla.getValueAt(filaSeleccionada, 3).toString()
        );

        Object[] formulario = {
                "Nombre:", txtNombre,
                "Teléfono:", txtTelefono,
                "Email:", txtEmail
        };

        int opcion = JOptionPane.showConfirmDialog(
                this,
                formulario,
                "Editar Paciente",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (opcion == JOptionPane.OK_OPTION) {

            int estado = controladora.updatePaciente(id,txtNombre.getText(),txtTelefono.getText(),txtEmail.getText());

            if(estado == 1){
                JOptionPane.showMessageDialog(this,"Nombre invalido","Error",JOptionPane.ERROR_MESSAGE);
                return;
            }

            if(estado == 2){
                JOptionPane.showMessageDialog(this,"Telefono invalido","Error",JOptionPane.ERROR_MESSAGE);
                return;
            }

            if(estado == 3){
                JOptionPane.showMessageDialog(this,"Email invalido","Error",JOptionPane.ERROR_MESSAGE);
                return;
            }

            if(estado == 0){
                cargarPacientes();
                JOptionPane.showMessageDialog(this,"Paciente actualizado correctamente");
            }else {
                JOptionPane.showMessageDialog(this,"Error al actualizar el paciente vuelva a intentarlo","Error",JOptionPane.ERROR_MESSAGE);
            }
        }


    }

    private void eliminarPaciente() {
        int filaSeleccionada = tablaPacientes.getSelectedRow();


        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione un paciente para eliminar",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) modeloTabla.getValueAt(filaSeleccionada,0);

        boolean existe = controladora.check_cita(id);

        if (existe) {
            JOptionPane.showMessageDialog(this, "No puedes eliminar un paciente con citas pendientes", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(
                this,
                "¿Está seguro de eliminar el paciente?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION
        );



        if (confirmacion == JOptionPane.YES_OPTION) {

            boolean estado = controladora.deletePaciente(id);

            if(estado){
                cargarPacientes();
                JOptionPane.showMessageDialog(this,"Paciente eliminado correctamente");
            }else {
                JOptionPane.showMessageDialog(this,"Error al eliminar el paciente vuelva a intentarlo","Error",JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public void cargarPacientes(){
        LinkedList<Paciente> pacientes = controladora.listarPacientes();

        DefaultTableModel modelo = (DefaultTableModel) tablaPacientes.getModel();

        modelo.setRowCount(0);

        for(int i = 0; i < pacientes.size(); i++){
            Object[] fila = {
                    pacientes.get(i).getId(),
                    pacientes.get(i).getNombre(),
                    pacientes.get(i).getTelefono(),
                    pacientes.get(i).getEmail()
            };
            modelo.addRow(fila);
        }
    }
}
