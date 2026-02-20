package UI;

import Controladora.HistorialControladora;
import ED.Stack;
import Entidad.Cita;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PantallaHistorial extends JFrame {

    private JTable tablaHistorial;
    private DefaultTableModel modeloTabla;

    public PantallaHistorial() {
        setTitle("Historial de Citas");
        setSize(800, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);


        inicializarComponentes();
        agregarCitaAlHistorial();
    }

    private void inicializarComponentes() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel lblTitulo = new JLabel("Historial de Citas", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        panelPrincipal.add(lblTitulo, BorderLayout.NORTH);

        modeloTabla = new DefaultTableModel(
                new Object[]{"Fecha", "Hora", "Paciente", "Médico", "Especialidad", "Estado"},
                0
        );

        tablaHistorial = new JTable(modeloTabla);
        JScrollPane scroll = new JScrollPane(tablaHistorial);
        panelPrincipal.add(scroll, BorderLayout.CENTER);

        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.addActionListener(e -> dispose());

        JPanel panelInferior = new JPanel();
        panelInferior.add(btnCerrar);

        panelPrincipal.add(panelInferior, BorderLayout.SOUTH);

        add(panelPrincipal);
    }

    // Método para agregar citas al historial
    public void agregarCitaAlHistorial() {
        HistorialControladora controladora = new HistorialControladora();
        Stack<Cita> historial = controladora.listarHistorial();
        Stack<Cita> hitorial_aux = new Stack<>();
        DefaultTableModel modelo = (DefaultTableModel) tablaHistorial.getModel();

        while (!historial.isEmpty()){
            Cita cita = historial.pop();
            Object[] fila = {
                    cita.getFecha(),
                    cita.getHora(),
                    cita.getPaciente(),
                    cita.getMedico(),
                    cita.getMedico().getEspecialidad(),
                    cita.getEstado()
            };
            modelo.addRow(fila);
            hitorial_aux.push(cita);
        }

        while (!hitorial_aux.isEmpty()){
            historial.push(hitorial_aux.pop());
        }
    }
}