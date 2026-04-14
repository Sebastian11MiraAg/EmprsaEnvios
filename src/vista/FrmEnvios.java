package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import modelo.*;
import logica.*;

public class FrmEnvios extends JFrame {

    private GestionEnvios empresa = new EmpresaEnvios();

    private JTextField txtCliente, txtCodigo, txtPeso, txtDistancia;
    private JTable tabla;
    private DefaultTableModel modeloTabla;

    public FrmEnvios() {

        setTitle("Empresa de Envios");
        setSize(700, 500); // 
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // 🔹 CAMPOS
        JLabel lbl1 = new JLabel("Cliente:");
        lbl1.setBounds(10, 10, 100, 20);
        add(lbl1);

        txtCliente = new JTextField();
        txtCliente.setBounds(100, 10, 150, 20);
        add(txtCliente);

        JLabel lbl2 = new JLabel("Codigo:");
        lbl2.setBounds(10, 40, 100, 20);
        add(lbl2);

        txtCodigo = new JTextField();
        txtCodigo.setBounds(100, 40, 150, 20);
        add(txtCodigo);

        JLabel lbl3 = new JLabel("Peso:");
        lbl3.setBounds(10, 70, 100, 20);
        add(lbl3);

        txtPeso = new JTextField();
        txtPeso.setBounds(100, 70, 150, 20);
        add(txtPeso);

        JLabel lbl4 = new JLabel("Distancia:");
        lbl4.setBounds(10, 100, 100, 20);
        add(lbl4);

        txtDistancia = new JTextField();
        txtDistancia.setBounds(100, 100, 150, 20);
        add(txtDistancia);

        // 🔹 BOTONES TIPO ENVÍO
        JButton btnTerrestre = new JButton("Terrestre");
        btnTerrestre.setBounds(300, 10, 120, 25);
        add(btnTerrestre);

        JButton btnAereo = new JButton("Aereo");
        btnAereo.setBounds(430, 10, 120, 25);
        add(btnAereo);

        JButton btnMaritimo = new JButton("Maritimo");
        btnMaritimo.setBounds(560, 10, 120, 25);
        add(btnMaritimo);

        
        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(300, 60, 120, 30);
        add(btnGuardar);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(430, 60, 120, 30);
        add(btnCancelar);

        
        modeloTabla = new DefaultTableModel();
        modeloTabla.addColumn("Cliente");
        modeloTabla.addColumn("Codigo");
        modeloTabla.addColumn("Peso");
        modeloTabla.addColumn("Distancia");
        modeloTabla.addColumn("Tipo");
        modeloTabla.addColumn("Tarifa");

        tabla = new JTable(modeloTabla);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(10, 150, 660, 300); 
        add(scroll);

        

        btnGuardar.addActionListener(e -> guardar());
        btnCancelar.addActionListener(e -> limpiar());

        btnTerrestre.addActionListener(e -> agregar("T"));
        btnAereo.addActionListener(e -> agregar("A"));
        btnMaritimo.addActionListener(e -> agregar("M"));
    }

    
    private void guardar() {

        String cliente = txtCliente.getText();
        String codigo = txtCodigo.getText();
        String peso = txtPeso.getText();
        String distancia = txtDistancia.getText();

        if (cliente.equals("") || codigo.equals("")) {
            JOptionPane.showMessageDialog(null, "Campos vacíos");
            return;
        }

        // solo mostrar en tabla (ya fue agregado antes)
        modeloTabla.addRow(new Object[]{
            cliente, codigo, peso, distancia, "Guardado", "-"
        });

        limpiar();
    }

    
    private void limpiar() {
        txtCliente.setText("");
        txtCodigo.setText("");
        txtPeso.setText("");
        txtDistancia.setText("");
    }

    
    private void agregar(String tipo) {

        String cliente = txtCliente.getText();
        String codigo = txtCodigo.getText();
        double peso = Double.parseDouble(txtPeso.getText());
        double distancia = Double.parseDouble(txtDistancia.getText());

        Envio envio;

        if (tipo.equals("T")) {
            envio = new EnvioTerrestre(cliente, codigo, peso, distancia);
        } else if (tipo.equals("A")) {
            envio = new EnvioAereo(cliente, codigo, peso, distancia);
        } else {
            envio = new EnvioMaritimo(cliente, codigo, peso, distancia);
        }

        empresa.agregarEnvio(envio);

        modeloTabla.addRow(new Object[]{
            cliente,
            codigo,
            peso,
            distancia,
            tipo,
            envio.calcularTarifa()
        });
    }
}