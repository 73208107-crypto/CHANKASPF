// AUTOR: Sistema Integrado de Boletaje - Despacho de Encomiendas
package ProyectoPlantilla;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.GregorianCalendar;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FormDespachoEncomiendas extends javax.swing.JFrame {

    Calendar calend = new GregorianCalendar();
    String DatoUsuario = FormIniciarSesion.NombUsuario;
    
    public FormDespachoEncomiendas() {
        initComponents();
        this.setLocationRelativeTo(null);
        this.setTitle("Despacho de Encomiendas - Sistema Integrado de Boletaje");
        
        // Configurar fecha actual bloqueada
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        txtFechaEmision.setText(sdf.format(calend.getTime()));
        txtFechaEmision.setEditable(false);
        
        // Mostrar usuario logueado
        txtUsuario.setText(DatoUsuario);
        txtUsuario.setEditable(false);
        
        // Cargar empresas en combo
        cmbEmpresa.removeAllItems();
        cmbEmpresa.addItem("SUE SAYWA S.A.C.");
        cmbEmpresa.addItem("TRANSPORTES ANDINOS S.A.C.");
        cmbEmpresa.addItem("EXPRESS SUR S.A.C.");
        cmbEmpresa.setSelectedIndex(0);
        
        // Cargar tipos de documento
        cmbDocumento.removeAllItems();
        cmbDocumento.addItem("03 Boleta Venta");
        cmbDocumento.addItem("01 Factura");
        cmbDocumento.addItem("07 Nota Crédito");
        cmbDocumento.setSelectedIndex(0);
        
        // Cargar destinos de bus
        cmbDestinoBus.removeAllItems();
        cmbDestinoBus.addItem("2 ABANCAY");
        cmbDestinoBus.addItem("LIMA");
        cmbDestinoBus.addItem("AREQUIPA");
        cmbDestinoBus.addItem("CUSCO");
        cmbDestinoBus.addItem("PUNO");
        cmbDestinoBus.addItem("TACNA");
        
        // Cargar destinos encomienda
        cmbDestinoEnco.removeAllItems();
        cmbDestinoEnco.addItem("AGENCIA PRINCIPAL");
        cmbDestinoEnco.addItem("AGENCIA NORTE");
        cmbDestinoEnco.addItem("AGENCIA SUR");
        cmbDestinoEnco.addItem("AGENCIA ESTE");
        
        // Cargar buses disponibles
        cmbBus.removeAllItems();
        cmbBus.addItem("BUS-001");
        cmbBus.addItem("BUS-002");
        cmbBus.addItem("BUS-003");
        cmbBus.addItem("BUS-004");
        cmbBus.addItem("BUS-005");
        
        // Configurar tabla de detalle de carga
        DefaultTableModel modeloTabla = new DefaultTableModel();
        modeloTabla.addColumn("Cantidad");
        modeloTabla.addColumn("Descripcion");
        modeloTabla.addColumn("Peso (Kg)");
        modeloTabla.addColumn("Precio Unit.");
        modeloTabla.addColumn("Subtotal");
        tblDetalleCarga.setModel(modeloTabla);
        
        // Seleccionar radio buttons por defecto
        rbtnEncomienda.setSelected(true);
        rbtnEfectivo.setSelected(true);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanelPrincipal = new javax.swing.JPanel();
        jPanelBarraSuperior = new javax.swing.JPanel();
        btnMovimientos = new javax.swing.JButton();
        btnConsultas = new javax.swing.JButton();
        btnReportes = new javax.swing.JButton();
        btnPersonal = new javax.swing.JButton();
        jPanelDatosDocumento = new javax.swing.JPanel();
        lblTituloDatosDoc = new javax.swing.JLabel();
        lblEmpresa = new javax.swing.JLabel();
        lblDocumento = new javax.swing.JLabel();
        lblSerieNumero = new javax.swing.JLabel();
        cmbEmpresa = new javax.swing.JComboBox<>();
        cmbDocumento = new javax.swing.JComboBox<>();
        txtSerie = new javax.swing.JTextField();
        txtNumero = new javax.swing.JTextField();
        jPanelDatosAdicionales = new javax.swing.JPanel();
        lblTituloDatosAdic = new javax.swing.JLabel();
        lblFechaEmision = new javax.swing.JLabel();
        lblFechaViaje = new javax.swing.JLabel();
        lblUsuario = new javax.swing.JLabel();
        lblHoraViaje = new javax.swing.JLabel();
        lblBus = new javax.swing.JLabel();
        txtFechaEmision = new javax.swing.JTextField();
        txtFechaViaje = new com.toedter.calendar.JDateChooser();
        txtUsuario = new javax.swing.JTextField();
        txtHoraViaje = new javax.swing.JTextField();
        cmbBus = new javax.swing.JComboBox<>();
        jPanelTransaccionesPago = new javax.swing.JPanel();
        lblTituloTransacciones = new javax.swing.JLabel();
        lblTituloPago = new javax.swing.JLabel();
        jPanelTransacciones = new javax.swing.JPanel();
        rbtnEncomienda = new javax.swing.JRadioButton();
        rbtnGiroPostal = new javax.swing.JRadioButton();
        rbtnGiroTerrestre = new javax.swing.JRadioButton();
        jPanelPago = new javax.swing.JPanel();
        rbtnEfectivo = new javax.swing.JRadioButton();
        rbtnPagoDestino = new javax.swing.JRadioButton();
        jPanelRutaDestino = new javax.swing.JPanel();
        lblDestinoBus = new javax.swing.JLabel();
        lblDestinoEnco = new javax.swing.JLabel();
        cmbDestinoBus = new javax.swing.JComboBox<>();
        cmbDestinoEnco = new javax.swing.JComboBox<>();
        jPanelActores = new javax.swing.JPanel();
        jPanelRemitente = new javax.swing.JPanel();
        lblTituloRemitente = new javax.swing.JLabel();
        lblTipoDocRem = new javax.swing.JLabel();
        lblNumDocRem = new javax.swing.JLabel();
        lblRazonSocialRem = new javax.swing.JLabel();
        lblDireccionRem = new javax.swing.JLabel();
        lblTelefonoRem = new javax.swing.JLabel();
        cmbTipoDocRem = new javax.swing.JComboBox<>();
        txtNumDocRem = new javax.swing.JTextField();
        txtRazonSocialRem = new javax.swing.JTextField();
        txtDireccionRem = new javax.swing.JTextField();
        txtTelefonoRem = new javax.swing.JTextField();
        jPanelConsignado = new javax.swing.JPanel();
        lblTituloConsignado = new javax.swing.JLabel();
        lblTipoDocCons = new javax.swing.JLabel();
        lblNumDocCons = new javax.swing.JLabel();
        lblRazonSocialCons = new javax.swing.JLabel();
        lblTelefonoCons = new javax.swing.JLabel();
        cmbTipoDocCons = new javax.swing.JComboBox<>();
        txtNumDocCons = new javax.swing.JTextField();
        txtRazonSocialCons = new javax.swing.JTextField();
        txtTelefonoCons = new javax.swing.JTextField();
        jPanelAuxiliares = new javax.swing.JPanel();
        lblTelfAux = new javax.swing.JLabel();
        txtTelfAux = new javax.swing.JTextField();
        btnCodigoSecreto = new javax.swing.JButton();
        jPanelDetalleCarga = new javax.swing.JPanel();
        jScrollPaneTabla = new javax.swing.JScrollPane();
        tblDetalleCarga = new javax.swing.JTable();
        btnAgregarItem = new javax.swing.JButton();
        btnQuitarItem = new javax.swing.JButton();
        lblTotalKilos = new javax.swing.JLabel();
        lblTotal = new javax.swing.JLabel();
        txtTotalKilos = new javax.swing.JTextField();
        txtTotal = new javax.swing.JTextField();
        jPanelBotonesAccion = new javax.swing.JPanel();
        btnGuardar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        btnSalir = new javax.swing.JButton();
        jPanelBarraEstado = new javax.swing.JPanel();
        lblServidor = new javax.swing.JLabel();
        lblAgencia = new javax.swing.JLabel();
        lblUsuarioEstado = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1200, 800));

        jPanelPrincipal.setBackground(new java.awt.Color(240, 240, 240));
        jPanelPrincipal.setLayout(new javax.swing.BoxLayout(jPanelPrincipal, javax.swing.BoxLayout.Y_AXIS));

        // Barra Superior de Navegación
        jPanelBarraSuperior.setBackground(new java.awt.Color(51, 102, 153));
        jPanelBarraSuperior.setMaximumSize(new java.awt.Dimension(32767, 50));
        jPanelBarraSuperior.setMinimumSize(new java.awt.Dimension(100, 50));
        jPanelBarraSuperior.setPreferredSize(new java.awt.Dimension(1200, 50));

        btnMovimientos.setBackground(new java.awt.Color(255, 255, 255));
        btnMovimientos.setFont(new java.awt.Font("Tahoma", 1, 12));
        btnMovimientos.setForeground(new java.awt.Color(51, 102, 153));
        btnMovimientos.setText("Movimientos");
        btnMovimientos.setBorder(null);
        btnMovimientos.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnMovimientos.setFocusPainted(false);
        btnMovimientos.setMargin(new java.awt.Insets(5, 15, 5, 15));

        btnConsultas.setBackground(new java.awt.Color(255, 255, 255));
        btnConsultas.setFont(new java.awt.Font("Tahoma", 1, 12));
        btnConsultas.setForeground(new java.awt.Color(51, 102, 153));
        btnConsultas.setText("Consultas");
        btnConsultas.setBorder(null);
        btnConsultas.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnConsultas.setFocusPainted(false);
        btnConsultas.setMargin(new java.awt.Insets(5, 15, 5, 15));

        btnReportes.setBackground(new java.awt.Color(255, 255, 255));
        btnReportes.setFont(new java.awt.Font("Tahoma", 1, 12));
        btnReportes.setForeground(new java.awt.Color(51, 102, 153));
        btnReportes.setText("Reportes");
        btnReportes.setBorder(null);
        btnReportes.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnReportes.setFocusPainted(false);
        btnReportes.setMargin(new java.awt.Insets(5, 15, 5, 15));

        btnPersonal.setBackground(new java.awt.Color(255, 255, 255));
        btnPersonal.setFont(new java.awt.Font("Tahoma", 1, 12));
        btnPersonal.setForeground(new java.awt.Color(51, 102, 153));
        btnPersonal.setText("Personal");
        btnPersonal.setBorder(null);
        btnPersonal.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnPersonal.setFocusPainted(false);
        btnPersonal.setMargin(new java.awt.Insets(5, 15, 5, 15));

        javax.swing.GroupLayout jPanelBarraSuperiorLayout = new javax.swing.GroupLayout(jPanelBarraSuperior);
        jPanelBarraSuperior.setLayout(jPanelBarraSuperiorLayout);
        jPanelBarraSuperiorLayout.setHorizontalGroup(
            jPanelBarraSuperiorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelBarraSuperiorLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(btnMovimientos)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnConsultas)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnReportes)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnPersonal)
                .addContainerGap(700, Short.MAX_VALUE))
        );
        jPanelBarraSuperiorLayout.setVerticalGroup(
            jPanelBarraSuperiorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
            .addGroup(jPanelBarraSuperiorLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(jPanelBarraSuperiorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnMovimientos, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnConsultas, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnReportes, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnPersonal, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jPanelPrincipal.add(jPanelBarraSuperior);

        // Bloque 1: Datos del Documento
        jPanelDatosDocumento.setBackground(new java.awt.Color(255, 255, 255));
        jPanelDatosDocumento.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Datos Documento", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 1, 12), new java.awt.Color(51, 102, 153)));
        jPanelDatosDocumento.setMaximumSize(new java.awt.Dimension(32767, 100));
        jPanelDatosDocumento.setMinimumSize(new java.awt.Dimension(400, 100));

        lblTituloDatosDoc.setFont(new java.awt.Font("Tahoma", 1, 11));
        lblTituloDatosDoc.setForeground(new java.awt.Color(51, 102, 153));

        lblEmpresa.setFont(new java.awt.Font("Tahoma", 0, 11));
        lblEmpresa.setText("Empresa:");

        lblDocumento.setFont(new java.awt.Font("Tahoma", 0, 11));
        lblDocumento.setText("Documento:");

        lblSerieNumero.setFont(new java.awt.Font("Tahoma", 0, 11));
        lblSerieNumero.setText("Serie/Número:");

        cmbEmpresa.setFont(new java.awt.Font("Tahoma", 0, 11));
        cmbEmpresa.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        cmbDocumento.setFont(new java.awt.Font("Tahoma", 0, 11));
        cmbDocumento.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbDocumento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbDocumentoActionPerformed(evt);
            }
        });

        txtSerie.setFont(new java.awt.Font("Tahoma", 0, 11));
        txtSerie.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtSerie.setText("0001");
        txtSerie.setPreferredSize(new java.awt.Dimension(60, 25));

        txtNumero.setFont(new java.awt.Font("Tahoma", 0, 11));
        txtNumero.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtNumero.setText("00000001");
        txtNumero.setPreferredSize(new java.awt.Dimension(100, 25));

        javax.swing.GroupLayout jPanelDatosDocumentoLayout = new javax.swing.GroupLayout(jPanelDatosDocumento);
        jPanelDatosDocumento.setLayout(jPanelDatosDocumentoLayout);
        jPanelDatosDocumentoLayout.setHorizontalGroup(
            jPanelDatosDocumentoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelDatosDocumentoLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblEmpresa)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmbEmpresa, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(lblDocumento)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmbDocumento, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(lblSerieNumero)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtSerie, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNumero, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(200, Short.MAX_VALUE))
        );
        jPanelDatosDocumentoLayout.setVerticalGroup(
            jPanelDatosDocumentoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
            .addGroup(jPanelDatosDocumentoLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addGroup(jPanelDatosDocumentoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblEmpresa)
                    .addComponent(cmbEmpresa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblDocumento)
                    .addComponent(cmbDocumento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblSerieNumero)
                    .addComponent(txtSerie, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNumero, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(5, 5, 5))
        );

        jPanelPrincipal.add(jPanelDatosDocumento);

        // Bloque 2: Datos Adicionales
        jPanelDatosAdicionales.setBackground(new java.awt.Color(255, 255, 255));
        jPanelDatosAdicionales.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Datos Adicionales", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 1, 12), new java.awt.Color(51, 102, 153)));
        jPanelDatosAdicionales.setMaximumSize(new java.awt.Dimension(32767, 100));
        jPanelDatosAdicionales.setMinimumSize(new java.awt.Dimension(400, 100));

        lblFechaEmision.setFont(new java.awt.Font("Tahoma", 0, 11));
        lblFechaEmision.setText("Fecha Emisión:");

        lblFechaViaje.setFont(new java.awt.Font("Tahoma", 0, 11));
        lblFechaViaje.setText("Fecha de Viaje:");

        lblUsuario.setFont(new java.awt.Font("Tahoma", 0, 11));
        lblUsuario.setText("Usuario:");

        lblHoraViaje.setFont(new java.awt.Font("Tahoma", 0, 11));
        lblHoraViaje.setText("Hora de Viaje:");

        lblBus.setFont(new java.awt.Font("Tahoma", 0, 11));
        lblBus.setText("BUS:");

        txtFechaEmision.setFont(new java.awt.Font("Tahoma", 0, 11));
        txtFechaEmision.setPreferredSize(new java.awt.Dimension(100, 25));

        txtFechaViaje.setPreferredSize(new java.awt.Dimension(120, 25));

        txtUsuario.setFont(new java.awt.Font("Tahoma", 0, 11));
        txtUsuario.setPreferredSize(new java.awt.Dimension(100, 25));

        txtHoraViaje.setFont(new java.awt.Font("Tahoma", 0, 11));
        txtHoraViaje.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtHoraViaje.setText("08:00");
        txtHoraViaje.setPreferredSize(new java.awt.Dimension(80, 25));

        cmbBus.setFont(new java.awt.Font("Tahoma", 0, 11));
        cmbBus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbBus.setPreferredSize(new java.awt.Dimension(120, 25));

        javax.swing.GroupLayout jPanelDatosAdicionalesLayout = new javax.swing.GroupLayout(jPanelDatosAdicionales);
        jPanelDatosAdicionales.setLayout(jPanelDatosAdicionalesLayout);
        jPanelDatosAdicionalesLayout.setHorizontalGroup(
            jPanelDatosAdicionalesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelDatosAdicionalesLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblFechaEmision)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtFechaEmision, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(lblFechaViaje)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtFechaViaje, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(lblUsuario)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(lblHoraViaje)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtHoraViaje, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(lblBus)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmbBus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(50, Short.MAX_VALUE))
        );
        jPanelDatosAdicionalesLayout.setVerticalGroup(
            jPanelDatosAdicionalesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
            .addGroup(jPanelDatosAdicionalesLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addGroup(jPanelDatosAdicionalesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(lblFechaEmision)
                    .addComponent(txtFechaEmision, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblFechaViaje)
                    .addComponent(txtFechaViaje, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblUsuario)
                    .addComponent(txtUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblHoraViaje)
                    .addComponent(txtHoraViaje, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblBus)
                    .addComponent(cmbBus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(5, 5, 5))
        );

        jPanelPrincipal.add(jPanelDatosAdicionales);

        // Panel Central con Transacciones, Pago y Ruta
        jPanelCentral = new javax.swing.JPanel();
        jPanelCentral.setBackground(new java.awt.Color(240, 240, 240));
        jPanelCentral.setLayout(new java.awt.GridLayout(1, 3, 10, 0));

        // Bloque 3: Tipo de Envío y Pago
        jPanelTransaccionesPago.setBackground(new java.awt.Color(255, 255, 255));
        jPanelTransaccionesPago.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanelTransaccionesPago.setMaximumSize(new java.awt.Dimension(400, 150));
        jPanelTransaccionesPago.setMinimumSize(new java.awt.Dimension(300, 100));

        lblTituloTransacciones.setFont(new java.awt.Font("Tahoma", 1, 11));
        lblTituloTransacciones.setForeground(new java.awt.Color(51, 102, 153));
        lblTituloTransacciones.setText("Transacciones:");

        lblTituloPago.setFont(new java.awt.Font("Tahoma", 1, 11));
        lblTituloPago.setForeground(new java.awt.Color(51, 102, 153));
        lblTituloPago.setText("Pago:");

        jPanelTransacciones.setBackground(new java.awt.Color(255, 255, 255));
        jPanelTransacciones.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(200, 200, 200)));

        rbtnEncomienda.setFont(new java.awt.Font("Tahoma", 0, 11));
        rbtnEncomienda.setSelected(true);
        rbtnEncomienda.setText("Encomienda");
        rbtnEncomienda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbtnEncomiendaActionPerformed(evt);
            }
        });

        rbtnGiroPostal.setFont(new java.awt.Font("Tahoma", 0, 11));
        rbtnGiroPostal.setText("Giro Postal");
        rbtnGiroPostal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbtnGiroPostalActionPerformed(evt);
            }
        });

        rbtnGiroTerrestre.setFont(new java.awt.Font("Tahoma", 0, 11));
        rbtnGiroTerrestre.setText("Giro Terrestre");
        rbtnGiroTerrestre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbtnGiroTerrestreActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanelTransaccionesLayout = new javax.swing.GroupLayout(jPanelTransacciones);
        jPanelTransacciones.setLayout(jPanelTransaccionesLayout);
        jPanelTransaccionesLayout.setHorizontalGroup(
            jPanelTransaccionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelTransaccionesLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(jPanelTransaccionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(rbtnEncomienda)
                    .addComponent(rbtnGiroPostal)
                    .addComponent(rbtnGiroTerrestre))
                .addContainerGap(10, Short.MAX_VALUE))
        );
        jPanelTransaccionesLayout.setVerticalGroup(
            jPanelTransaccionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelTransaccionesLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(rbtnEncomienda)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(rbtnGiroPostal)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(rbtnGiroTerrestre)
                .addGap(5, 5, 5))
        );

        jPanelPago.setBackground(new java.awt.Color(255, 255, 255));
        jPanelPago.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(200, 200, 200)));

        rbtnEfectivo.setFont(new java.awt.Font("Tahoma", 0, 11));
        rbtnEfectivo.setSelected(true);
        rbtnEfectivo.setText("Efectivo");

        rbtnPagoDestino.setFont(new java.awt.Font("Tahoma", 0, 11));
        rbtnPagoDestino.setText("Pago Destino (Contraentrega)");

        javax.swing.GroupLayout jPanelPagoLayout = new javax.swing.GroupLayout(jPanelPago);
        jPanelPago.setLayout(jPanelPagoLayout);
        jPanelPagoLayout.setHorizontalGroup(
            jPanelPagoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelPagoLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(jPanelPagoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(rbtnEfectivo)
                    .addComponent(rbtnPagoDestino))
                .addContainerGap(10, Short.MAX_VALUE))
        );
        jPanelPagoLayout.setVerticalGroup(
            jPanelPagoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelPagoLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(rbtnEfectivo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(rbtnPagoDestino)
                .addGap(15, 15, 15))
        );

        javax.swing.GroupLayout jPanelTransaccionesPagoLayout = new javax.swing.GroupLayout(jPanelTransaccionesPago);
        jPanelTransaccionesPago.setLayout(jPanelTransaccionesPagoLayout);
        jPanelTransaccionesPagoLayout.setHorizontalGroup(
            jPanelTransaccionesPagoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelTransaccionesPagoLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanelTransaccionesPagoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTituloTransacciones)
                    .addComponent(jPanelTransacciones, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(jPanelTransaccionesPagoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTituloPago)
                    .addComponent(jPanelPago, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        jPanelTransaccionesPagoLayout.setVerticalGroup(
            jPanelTransaccionesPagoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelTransaccionesPagoLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(jPanelTransaccionesPagoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTituloTransacciones)
                    .addComponent(lblTituloPago))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanelTransaccionesPagoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanelTransacciones, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanelPago, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(10, 10, 10))
        );

        jPanelCentral.add(jPanelTransaccionesPago);

        // Espaciador
        jPanelCentral.add(new javax.swing.JPanel());

        // Bloque 4: Ruta de Destino
        jPanelRutaDestino.setBackground(new java.awt.Color(255, 255, 255));
        jPanelRutaDestino.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Ruta de Destino", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 1, 12), new java.awt.Color(51, 102, 153)));
        jPanelRutaDestino.setMaximumSize(new java.awt.Dimension(400, 150));
        jPanelRutaDestino.setMinimumSize(new java.awt.Dimension(300, 100));

        lblDestinoBus.setFont(new java.awt.Font("Tahoma", 0, 11));
        lblDestinoBus.setText("Destino Bus:");

        lblDestinoEnco.setFont(new java.awt.Font("Tahoma", 0, 11));
        lblDestinoEnco.setText("Destino Enco - Giro:");

        cmbDestinoBus.setFont(new java.awt.Font("Tahoma", 0, 11));
        cmbDestinoBus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        cmbDestinoEnco.setFont(new java.awt.Font("Tahoma", 0, 11));
        cmbDestinoEnco.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        javax.swing.GroupLayout jPanelRutaDestinoLayout = new javax.swing.GroupLayout(jPanelRutaDestino);
        jPanelRutaDestino.setLayout(jPanelRutaDestinoLayout);
        jPanelRutaDestinoLayout.setHorizontalGroup(
            jPanelRutaDestinoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelRutaDestinoLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanelRutaDestinoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblDestinoBus)
                    .addComponent(cmbDestinoBus, 0, 250, Short.MAX_VALUE))
                .addGap(20, 20, 20)
                .addGroup(jPanelRutaDestinoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblDestinoEnco)
                    .addComponent(cmbDestinoEnco, 0, 250, Short.MAX_VALUE))
                .addGap(15, 15, 15))
        );
        jPanelRutaDestinoLayout.setVerticalGroup(
            jPanelRutaDestinoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelRutaDestinoLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanelRutaDestinoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDestinoBus)
                    .addComponent(lblDestinoEnco))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanelRutaDestinoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbDestinoBus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbDestinoEnco, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15))
        );

        jPanelCentral.add(jPanelRutaDestino);

        jPanelPrincipal.add(jPanelCentral);

        // Bloque 5: Gestión de Actores
        jPanelActores.setBackground(new java.awt.Color(255, 255, 255));
        jPanelActores.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Gestión de Actores", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 1, 12), new java.awt.Color(51, 102, 153)));

        // Fila 1: Remitente
        jPanelRemitente.setBackground(new java.awt.Color(245, 245, 245));
        jPanelRemitente.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "CLIENTE / REMITENTE", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 1, 10)));

        lblTituloRemitente.setFont(new java.awt.Font("Tahoma", 1, 11));

        lblTipoDocRem.setFont(new java.awt.Font("Tahoma", 0, 11));
        lblTipoDocRem.setText("Tipo Doc:");

        lblNumDocRem.setFont(new java.awt.Font("Tahoma", 0, 11));
        lblNumDocRem.setText("Numero Doc:");

        lblRazonSocialRem.setFont(new java.awt.Font("Tahoma", 0, 11));
        lblRazonSocialRem.setText("Razon Social / Nombre:");

        lblDireccionRem.setFont(new java.awt.Font("Tahoma", 0, 11));
        lblDireccionRem.setText("Direccion Legal:");

        lblTelefonoRem.setFont(new java.awt.Font("Tahoma", 0, 11));
        lblTelefonoRem.setText("Telefonos:");

        cmbTipoDocRem.setFont(new java.awt.Font("Tahoma", 0, 11));
        cmbTipoDocRem.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "DNI", "RUC", "CE" }));

        txtNumDocRem.setFont(new java.awt.Font("Tahoma", 0, 11));

        txtRazonSocialRem.setFont(new java.awt.Font("Tahoma", 0, 11));

        txtDireccionRem.setFont(new java.awt.Font("Tahoma", 0, 11));

        txtTelefonoRem.setFont(new java.awt.Font("Tahoma", 0, 11));

        javax.swing.GroupLayout jPanelRemitenteLayout = new javax.swing.GroupLayout(jPanelRemitente);
        jPanelRemitente.setLayout(jPanelRemitenteLayout);
        jPanelRemitenteLayout.setHorizontalGroup(
            jPanelRemitenteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelRemitenteLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(lblTipoDocRem)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmbTipoDocRem, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addComponent(lblNumDocRem)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNumDocRem, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addComponent(lblRazonSocialRem)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtRazonSocialRem, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addComponent(lblDireccionRem)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtDireccionRem, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addComponent(lblTelefonoRem)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtTelefonoRem, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanelRemitenteLayout.setVerticalGroup(
            jPanelRemitenteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
            .addGroup(jPanelRemitenteLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addGroup(jPanelRemitenteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTipoDocRem)
                    .addComponent(cmbTipoDocRem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNumDocRem)
                    .addComponent(txtNumDocRem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblRazonSocialRem)
                    .addComponent(txtRazonSocialRem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblDireccionRem)
                    .addComponent(txtDireccionRem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTelefonoRem)
                    .addComponent(txtTelefonoRem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(5, 5, 5))
        );

        // Fila 2: Consignado
        jPanelConsignado.setBackground(new java.awt.Color(245, 245, 245));
        jPanelConsignado.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "CONSIGNADO (Quien recibe)", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 1, 10)));

        lblTituloConsignado.setFont(new java.awt.Font("Tahoma", 1, 11));

        lblTipoDocCons.setFont(new java.awt.Font("Tahoma", 0, 11));
        lblTipoDocCons.setText("Tipo Doc:");

        lblNumDocCons.setFont(new java.awt.Font("Tahoma", 0, 11));
        lblNumDocCons.setText("Numero Doc:");

        lblRazonSocialCons.setFont(new java.awt.Font("Tahoma", 0, 11));
        lblRazonSocialCons.setText("Razon Social / Nombre:");

        lblTelefonoCons.setFont(new java.awt.Font("Tahoma", 0, 11));
        lblTelefonoCons.setText("Telefonos:");

        cmbTipoDocCons.setFont(new java.awt.Font("Tahoma", 0, 11));
        cmbTipoDocCons.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "DNI", "RUC", "CE" }));

        txtNumDocCons.setFont(new java.awt.Font("Tahoma", 0, 11));

        txtRazonSocialCons.setFont(new java.awt.Font("Tahoma", 0, 11));

        txtTelefonoCons.setFont(new java.awt.Font("Tahoma", 0, 11));

        javax.swing.GroupLayout jPanelConsignadoLayout = new javax.swing.GroupLayout(jPanelConsignado);
        jPanelConsignado.setLayout(jPanelConsignadoLayout);
        jPanelConsignadoLayout.setHorizontalGroup(
            jPanelConsignadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelConsignadoLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(lblTipoDocCons)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmbTipoDocCons, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addComponent(lblNumDocCons)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNumDocCons, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addComponent(lblRazonSocialCons)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtRazonSocialCons, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addComponent(lblTelefonoCons)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtTelefonoCons, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanelConsignadoLayout.setVerticalGroup(
            jPanelConsignadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
            .addGroup(jPanelConsignadoLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addGroup(jPanelConsignadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTipoDocCons)
                    .addComponent(cmbTipoDocCons, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNumDocCons)
                    .addComponent(txtNumDocCons, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblRazonSocialCons)
                    .addComponent(txtRazonSocialCons, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTelefonoCons)
                    .addComponent(txtTelefonoCons, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(5, 5, 5))
        );

        // Fila 3: Auxiliares
        jPanelAuxiliares.setBackground(new java.awt.Color(255, 255, 255));

        lblTelfAux.setFont(new java.awt.Font("Tahoma", 0, 11));
        lblTelfAux.setText("Telf:");

        txtTelfAux.setFont(new java.awt.Font("Tahoma", 0, 11));
        txtTelfAux.setPreferredSize(new java.awt.Dimension(120, 25));

        btnCodigoSecreto.setBackground(new java.awt.Color(100, 200, 100));
        btnCodigoSecreto.setFont(new java.awt.Font("Tahoma", 1, 11));
        btnCodigoSecreto.setForeground(new java.awt.Color(255, 255, 255));
        btnCodigoSecreto.setText("Código Secreto");
        btnCodigoSecreto.setBorder(null);
        btnCodigoSecreto.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnCodigoSecreto.setFocusPainted(false);
        btnCodigoSecreto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCodigoSecretoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanelAuxiliaresLayout = new javax.swing.GroupLayout(jPanelAuxiliares);
        jPanelAuxiliares.setLayout(jPanelAuxiliaresLayout);
        jPanelAuxiliaresLayout.setHorizontalGroup(
            jPanelAuxiliaresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelAuxiliaresLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(lblTelfAux)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtTelfAux, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(btnCodigoSecreto, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanelAuxiliaresLayout.setVerticalGroup(
            jPanelAuxiliaresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
            .addGroup(jPanelAuxiliaresLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addGroup(jPanelAuxiliaresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTelfAux)
                    .addComponent(txtTelfAux, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCodigoSecreto, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(5, 5, 5))
        );

        javax.swing.GroupLayout jPanelActoresLayout = new javax.swing.GroupLayout(jPanelActores);
        jPanelActores.setLayout(jPanelActoresLayout);
        jPanelActoresLayout.setHorizontalGroup(
            jPanelActoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelActoresLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(jPanelActoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanelRemitente, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanelConsignado, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanelAuxiliares, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(10, 10, 10))
        );
        jPanelActoresLayout.setVerticalGroup(
            jPanelActoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelActoresLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(jPanelRemitente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5)
                .addComponent(jPanelConsignado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5)
                .addComponent(jPanelAuxiliares, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5))
        );

        jPanelPrincipal.add(jPanelActores);

        // Bloque 6: Detalle de la Carga
        jPanelDetalleCarga.setBackground(new java.awt.Color(255, 255, 255));
        jPanelDetalleCarga.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Detalle de la Carga", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 1, 12), new java.awt.Color(51, 102, 153)));

        tblDetalleCarga.setFont(new java.awt.Font("Tahoma", 0, 11));
        tblDetalleCarga.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Cantidad", "Descripcion", "Peso (Kg)", "Precio Unit.", "Subtotal"
            }
        ));
        tblDetalleCarga.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        tblDetalleCarga.setColumnSelectionAllowed(false);
        tblDetalleCarga.setSelectionBackground(new java.awt.Color(200, 230, 255));
        jScrollPaneTabla.setViewportView(tblDetalleCarga);

        btnAgregarItem.setBackground(new java.awt.Color(100, 180, 255));
        btnAgregarItem.setFont(new java.awt.Font("Tahoma", 1, 11));
        btnAgregarItem.setForeground(new java.awt.Color(255, 255, 255));
        btnAgregarItem.setText("+ Agregar Item");
        btnAgregarItem.setBorder(null);
        btnAgregarItem.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnAgregarItem.setFocusPainted(false);
        btnAgregarItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarItemActionPerformed(evt);
            }
        });

        btnQuitarItem.setBackground(new java.awt.Color(255, 150, 150));
        btnQuitarItem.setFont(new java.awt.Font("Tahoma", 1, 11));
        btnQuitarItem.setForeground(new java.awt.Color(255, 255, 255));
        btnQuitarItem.setText("- Quitar Item");
        btnQuitarItem.setBorder(null);
        btnQuitarItem.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnQuitarItem.setFocusPainted(false);
        btnQuitarItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQuitarItemActionPerformed(evt);
            }
        });

        lblTotalKilos.setFont(new java.awt.Font("Tahoma", 1, 11));
        lblTotalKilos.setText("Total Kilos:");

        lblTotal.setFont(new java.awt.Font("Tahoma", 1, 11));
        lblTotal.setText("Total:");

        txtTotalKilos.setFont(new java.awt.Font("Tahoma", 1, 11));
        txtTotalKilos.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        txtTotalKilos.setEditable(false);

        txtTotal.setFont(new java.awt.Font("Tahoma", 1, 12));
        txtTotal.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        txtTotal.setEditable(false);
        txtTotal.setForeground(new java.awt.Color(0, 102, 0));

        javax.swing.GroupLayout jPanelDetalleCargaLayout = new javax.swing.GroupLayout(jPanelDetalleCarga);
        jPanelDetalleCarga.setLayout(jPanelDetalleCargaLayout);
        jPanelDetalleCargaLayout.setHorizontalGroup(
            jPanelDetalleCargaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelDetalleCargaLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(jPanelDetalleCargaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPaneTabla)
                    .addGroup(jPanelDetalleCargaLayout.createSequentialGroup()
                        .addComponent(btnAgregarItem, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(btnQuitarItem, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 400, Short.MAX_VALUE)
                        .addComponent(lblTotalKilos)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtTotalKilos, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(20, 20, 20)
                        .addComponent(lblTotal)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(10, 10, 10))
        );
        jPanelDetalleCargaLayout.setVerticalGroup(
            jPanelDetalleCargaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelDetalleCargaLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(jScrollPaneTabla, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addGroup(jPanelDetalleCargaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(btnAgregarItem, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnQuitarItem, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTotalKilos)
                    .addComponent(txtTotalKilos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTotal)
                    .addComponent(txtTotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10))
        );

        jPanelPrincipal.add(jPanelDetalleCarga);

        // Bloque 7: Botones de Acción
        jPanelBotonesAccion.setBackground(new java.awt.Color(240, 240, 240));

        btnGuardar.setBackground(new java.awt.Color(100, 180, 255));
        btnGuardar.setFont(new java.awt.Font("Tahoma", 1, 12));
        btnGuardar.setForeground(new java.awt.Color(255, 255, 255));
        btnGuardar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ProyectoPlantilla/guardar.png"))); // NOI18N
        btnGuardar.setText("Guardar");
        btnGuardar.setBorder(null);
        btnGuardar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnGuardar.setFocusPainted(false);
        btnGuardar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnGuardar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });

        btnCancelar.setBackground(new java.awt.Color(255, 150, 150));
        btnCancelar.setFont(new java.awt.Font("Tahoma", 1, 12));
        btnCancelar.setForeground(new java.awt.Color(255, 255, 255));
        btnCancelar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ProyectoPlantilla/cancelar.png"))); // NOI18N
        btnCancelar.setText("Cancelar");
        btnCancelar.setBorder(null);
        btnCancelar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnCancelar.setFocusPainted(false);
        btnCancelar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnCancelar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });

        btnSalir.setBackground(new java.awt.Color(200, 200, 200));
        btnSalir.setFont(new java.awt.Font("Tahoma", 1, 12));
        btnSalir.setForeground(new java.awt.Color(50, 50, 50));
        btnSalir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ProyectoPlantilla/salir.png"))); // NOI18N
        btnSalir.setText("Salir");
        btnSalir.setBorder(null);
        btnSalir.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnSalir.setFocusPainted(false);
        btnSalir.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnSalir.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalirActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanelBotonesAccionLayout = new javax.swing.GroupLayout(jPanelBotonesAccion);
        jPanelBotonesAccion.setLayout(jPanelBotonesAccionLayout);
        jPanelBotonesAccionLayout.setHorizontalGroup(
            jPanelBotonesAccionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelBotonesAccionLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(btnSalir, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );
        jPanelBotonesAccionLayout.setVerticalGroup(
            jPanelBotonesAccionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
            .addGroup(jPanelBotonesAccionLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(jPanelBotonesAccionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSalir, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10))
        );

        jPanelPrincipal.add(jPanelBotonesAccion);

        // Barra de Estado Inferior
        jPanelBarraEstado.setBackground(new java.awt.Color(51, 102, 153));
        jPanelBarraEstado.setMaximumSize(new java.awt.Dimension(32767, 30));
        jPanelBarraEstado.setMinimumSize(new java.awt.Dimension(100, 30));

        lblServidor.setFont(new java.awt.Font("Tahoma", 0, 10));
        lblServidor.setForeground(new java.awt.Color(255, 255, 255));
        lblServidor.setText("Servidor: 86.94.96.51");

        lblAgencia.setFont(new java.awt.Font("Tahoma", 0, 10));
        lblAgencia.setForeground(new java.awt.Color(255, 255, 255));
        lblAgencia.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ProyectoPlantilla/ubicacion.png"))); // NOI18N
        lblAgencia.setText("Agencia: 004 - CHALHUANCA");

        lblUsuarioEstado.setFont(new java.awt.Font("Tahoma", 0, 10));
        lblUsuarioEstado.setForeground(new java.awt.Color(255, 255, 255));
        lblUsuarioEstado.setText("Usuario: CPAICOG");

        javax.swing.GroupLayout jPanelBarraEstadoLayout = new javax.swing.GroupLayout(jPanelBarraEstado);
        jPanelBarraEstado.setLayout(jPanelBarraEstadoLayout);
        jPanelBarraEstadoLayout.setHorizontalGroup(
            jPanelBarraEstadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelBarraEstadoLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(lblServidor)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 400, Short.MAX_VALUE)
                .addComponent(lblAgencia)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 400, Short.MAX_VALUE)
                .addComponent(lblUsuarioEstado)
                .addGap(10, 10, 10))
        );
        jPanelBarraEstadoLayout.setVerticalGroup(
            jPanelBarraEstadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
            .addGroup(jPanelBarraEstadoLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(jPanelBarraEstadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(lblServidor)
                    .addComponent(lblAgencia)
                    .addComponent(lblUsuarioEstado))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        getContentPane().setLayout(new javax.swing.BoxLayout(getContentPane(), javax.swing.BoxLayout.Y_AXIS));
        getContentPane().add(jPanelPrincipal);
        getContentPane().add(jPanelBarraEstado);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmbDocumentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbDocumentoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbDocumentoActionPerformed

    private void rbtnEncomiendaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbtnEncomiendaActionPerformed
        // Habilitar campo Total Kilos cuando es Encomienda
        txtTotalKilos.setEditable(true);
    }//GEN-LAST:event_rbtnEncomiendaActionPerformed

    private void rbtnGiroPostalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbtnGiroPostalActionPerformed
        // Deshabilitar campo Total Kilos cuando es Giro Postal
        txtTotalKilos.setEditable(false);
        txtTotalKilos.setText("");
    }//GEN-LAST:event_rbtnGiroPostalActionPerformed

    private void rbtnGiroTerrestreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbtnGiroTerrestreActionPerformed
        // Deshabilitar campo Total Kilos cuando es Giro Terrestre
        txtTotalKilos.setEditable(false);
        txtTotalKilos.setText("");
    }//GEN-LAST:event_rbtnGiroTerrestreActionPerformed

    private void btnCodigoSecretoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCodigoSecretoActionPerformed
        JOptionPane.showMessageDialog(this, 
            "Código Secreto Generado: " + (int)(Math.random() * 9000 + 1000), 
            "Código de Seguridad", 
            JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btnCodigoSecretoActionPerformed

    private void btnAgregarItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarItemActionPerformed
        DefaultTableModel modelo = (DefaultTableModel) tblDetalleCarga.getModel();
        modelo.addRow(new Object[]{0, "", 0, 0.0, 0.0});
        actualizarTotales();
    }//GEN-LAST:event_btnAgregarItemActionPerformed

    private void btnQuitarItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuitarItemActionPerformed
        int filaSeleccionada = tblDetalleCarga.getSelectedRow();
        if (filaSeleccionada != -1) {
            DefaultTableModel modelo = (DefaultTableModel) tblDetalleCarga.getModel();
            modelo.removeRow(filaSeleccionada);
            actualizarTotales();
        } else {
            JOptionPane.showMessageDialog(this, 
                "Seleccione una fila para eliminar", 
                "Advertencia", 
                JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_btnQuitarItemActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        // Validaciones requeridas
        if (txtNumDocRem.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "El campo 'Numero Doc' del Remitente no puede estar vacío", 
                "Error de Validación", 
                JOptionPane.ERROR_MESSAGE);
            txtNumDocRem.requestFocus();
            return;
        }
        
        if (txtRazonSocialRem.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "El campo 'Razon Social / Nombre' del Remitente no puede estar vacío", 
                "Error de Validación", 
                JOptionPane.ERROR_MESSAGE);
            txtRazonSocialRem.requestFocus();
            return;
        }
        
        if (txtNumDocCons.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "El campo 'Numero Doc' del Consignado no puede estar vacío", 
                "Error de Validación", 
                JOptionPane.ERROR_MESSAGE);
            txtNumDocCons.requestFocus();
            return;
        }
        
        if (txtRazonSocialCons.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "El campo 'Razon Social / Nombre' del Consignado no puede estar vacío", 
                "Error de Validación", 
                JOptionPane.ERROR_MESSAGE);
            txtRazonSocialCons.requestFocus();
            return;
        }
        
        if (cmbDestinoBus.getSelectedItem() == null || cmbDestinoBus.getSelectedItem().toString().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Debe seleccionar un Destino Bus", 
                "Error de Validación", 
                JOptionPane.ERROR_MESSAGE);
            cmbDestinoBus.requestFocus();
            return;
        }
        
        // Si todas las validaciones pasan
        JOptionPane.showMessageDialog(this, 
            "Encomienda registrada con éxito", 
            "Operación Exitosa", 
            JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        int confirmacion = JOptionPane.showConfirmDialog(this, 
            "¿Está seguro de cancelar la operación?", 
            "Confirmar Cancelación", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirmacion == JOptionPane.YES_OPTION) {
            limpiarFormulario();
        }
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalirActionPerformed
        int confirmacion = JOptionPane.showConfirmDialog(this, 
            "¿Está seguro de salir del sistema?", 
            "Confirmar Salida", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirmacion == JOptionPane.YES_OPTION) {
            this.dispose();
        }
    }//GEN-LAST:event_btnSalirActionPerformed

    // Método para actualizar totales
    private void actualizarTotales() {
        DefaultTableModel modelo = (DefaultTableModel) tblDetalleCarga.getModel();
        double totalKilos = 0;
        double totalMonetario = 0;
        
        for (int i = 0; i < modelo.getRowCount(); i++) {
            try {
                Object pesoObj = modelo.getValueAt(i, 2);
                Object subtotalObj = modelo.getValueAt(i, 4);
                
                if (pesoObj != null) {
                    totalKilos += Double.parseDouble(pesoObj.toString());
                }
                if (subtotalObj != null) {
                    totalMonetario += Double.parseDouble(subtotalObj.toString());
                }
            } catch (NumberFormatException e) {
                // Ignorar valores no numéricos
            }
        }
        
        txtTotalKilos.setText(String.valueOf(totalKilos));
        txtTotal.setText(String.format("%.2f", totalMonetario));
    }
    
    // Método para limpiar formulario
    private void limpiarFormulario() {
        txtNumDocRem.setText("");
        txtRazonSocialRem.setText("");
        txtDireccionRem.setText("");
        txtTelefonoRem.setText("");
        txtNumDocCons.setText("");
        txtRazonSocialCons.setText("");
        txtTelefonoCons.setText("");
        txtTelfAux.setText("");
        txtTotalKilos.setText("");
        txtTotal.setText("");
        
        DefaultTableModel modelo = (DefaultTableModel) tblDetalleCarga.getModel();
        modelo.setRowCount(0);
        
        rbtnEncomienda.setSelected(true);
        rbtnEfectivo.setSelected(true);
        txtTotalKilos.setEditable(true);
    }

    // Variables declaration
    private javax.swing.JPanel jPanelPrincipal;
    private javax.swing.JPanel jPanelBarraSuperior;
    private javax.swing.JButton btnMovimientos;
    private javax.swing.JButton btnConsultas;
    private javax.swing.JButton btnReportes;
    private javax.swing.JButton btnPersonal;
    private javax.swing.JPanel jPanelDatosDocumento;
    private javax.swing.JLabel lblTituloDatosDoc;
    private javax.swing.JLabel lblEmpresa;
    private javax.swing.JLabel lblDocumento;
    private javax.swing.JLabel lblSerieNumero;
    private javax.swing.JComboBox<String> cmbEmpresa;
    private javax.swing.JComboBox<String> cmbDocumento;
    private javax.swing.JTextField txtSerie;
    private javax.swing.JTextField txtNumero;
    private javax.swing.JPanel jPanelDatosAdicionales;
    private javax.swing.JLabel lblTituloDatosAdic;
    private javax.swing.JLabel lblFechaEmision;
    private javax.swing.JLabel lblFechaViaje;
    private javax.swing.JLabel lblUsuario;
    private javax.swing.JLabel lblHoraViaje;
    private javax.swing.JLabel lblBus;
    private javax.swing.JTextField txtFechaEmision;
    private com.toedter.calendar.JDateChooser txtFechaViaje;
    private javax.swing.JTextField txtUsuario;
    private javax.swing.JTextField txtHoraViaje;
    private javax.swing.JComboBox<String> cmbBus;
    private javax.swing.JPanel jPanelCentral;
    private javax.swing.JPanel jPanelTransaccionesPago;
    private javax.swing.JLabel lblTituloTransacciones;
    private javax.swing.JLabel lblTituloPago;
    private javax.swing.JPanel jPanelTransacciones;
    private javax.swing.JRadioButton rbtnEncomienda;
    private javax.swing.JRadioButton rbtnGiroPostal;
    private javax.swing.JRadioButton rbtnGiroTerrestre;
    private javax.swing.JPanel jPanelPago;
    private javax.swing.JRadioButton rbtnEfectivo;
    private javax.swing.JRadioButton rbtnPagoDestino;
    private javax.swing.JPanel jPanelRutaDestino;
    private javax.swing.JLabel lblDestinoBus;
    private javax.swing.JLabel lblDestinoEnco;
    private javax.swing.JComboBox<String> cmbDestinoBus;
    private javax.swing.JComboBox<String> cmbDestinoEnco;
    private javax.swing.JPanel jPanelActores;
    private javax.swing.JPanel jPanelRemitente;
    private javax.swing.JLabel lblTituloRemitente;
    private javax.swing.JLabel lblTipoDocRem;
    private javax.swing.JLabel lblNumDocRem;
    private javax.swing.JLabel lblRazonSocialRem;
    private javax.swing.JLabel lblDireccionRem;
    private javax.swing.JLabel lblTelefonoRem;
    private javax.swing.JComboBox<String> cmbTipoDocRem;
    private javax.swing.JTextField txtNumDocRem;
    private javax.swing.JTextField txtRazonSocialRem;
    private javax.swing.JTextField txtDireccionRem;
    private javax.swing.JTextField txtTelefonoRem;
    private javax.swing.JPanel jPanelConsignado;
    private javax.swing.JLabel lblTituloConsignado;
    private javax.swing.JLabel lblTipoDocCons;
    private javax.swing.JLabel lblNumDocCons;
    private javax.swing.JLabel lblRazonSocialCons;
    private javax.swing.JLabel lblTelefonoCons;
    private javax.swing.JComboBox<String> cmbTipoDocCons;
    private javax.swing.JTextField txtNumDocCons;
    private javax.swing.JTextField txtRazonSocialCons;
    private javax.swing.JTextField txtTelefonoCons;
    private javax.swing.JPanel jPanelAuxiliares;
    private javax.swing.JLabel lblTelfAux;
    private javax.swing.JTextField txtTelfAux;
    private javax.swing.JButton btnCodigoSecreto;
    private javax.swing.JPanel jPanelDetalleCarga;
    private javax.swing.JScrollPane jScrollPaneTabla;
    private javax.swing.JTable tblDetalleCarga;
    private javax.swing.JButton btnAgregarItem;
    private javax.swing.JButton btnQuitarItem;
    private javax.swing.JLabel lblTotalKilos;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JTextField txtTotalKilos;
    private javax.swing.JTextField txtTotal;
    private javax.swing.JPanel jPanelBotonesAccion;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnSalir;
    private javax.swing.JPanel jPanelBarraEstado;
    private javax.swing.JLabel lblServidor;
    private javax.swing.JLabel lblAgencia;
    private javax.swing.JLabel lblUsuarioEstado;
}
