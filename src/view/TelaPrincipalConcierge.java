package view;

import controller.*;
import model.*;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Date;

public class TelaPrincipalConcierge extends JFrame {

    private Concierge concierge;
    private JPanel    painelConteudo;
    private CardLayout cardLayout;

    private ReservaController  reservaCtrl  = new ReservaController();
    private VistoriaController vistoriaCtrl = new VistoriaController();
    private EntregaController  entregaCtrl  = new EntregaController();
    private AvisoController    avisoCtrl    = new AvisoController();

    private static final String CARD_PAINEL    = "PAINEL";
    private static final String CARD_RESERVAS  = "RESERVAS";
    private static final String CARD_VISTORIAS = "VISTORIAS";
    private static final String CARD_ENTREGAS  = "ENTREGAS";
    private static final String CARD_AVISOS    = "AVISOS";
    private static final String CARD_AJUSTES   = "AJUSTES";

    public TelaPrincipalConcierge(Concierge concierge) {
        this.concierge = concierge;
        setTitle("Smartbooking - Concierge");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 680);
        setLocationRelativeTo(null);
        setResizable(true);
        construirTela();
    }

    private void construirTela() {
        JPanel raiz = new JPanel(new BorderLayout());
        raiz.setBackground(Cores.AZUL_ESCURO);
        raiz.add(criarSidebar(), BorderLayout.WEST);

        cardLayout     = new CardLayout();
        painelConteudo = new JPanel(cardLayout);
        painelConteudo.setBackground(new Color(241, 245, 249));

        painelConteudo.add(criarPainelPainel(),    CARD_PAINEL);
        painelConteudo.add(criarPainelReservas(),  CARD_RESERVAS);
        painelConteudo.add(criarPainelVistorias(), CARD_VISTORIAS);
        painelConteudo.add(criarPainelEntregas(),  CARD_ENTREGAS);
        painelConteudo.add(criarPainelAvisos(),    CARD_AVISOS);
        painelConteudo.add(criarPainelAjustes(),   CARD_AJUSTES);

        raiz.add(painelConteudo, BorderLayout.CENTER);
        setContentPane(raiz);
    }

    private JPanel criarSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setBackground(Cores.AZUL_ESCURO);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setPreferredSize(new Dimension(200, 680));
        sidebar.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        JLabel logo = new JLabel("  Smartbooking");
        logo.setFont(Cores.FONTE_LOGO);
        logo.setForeground(Cores.TEXTO_CLARO);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(30));

        String[][] itens = {
            {"Painel",    CARD_PAINEL},
            {"Reservas",  CARD_RESERVAS},
            {"Vistorias", CARD_VISTORIAS},
            {"Entregas",  CARD_ENTREGAS},
            {"Avisos",    CARD_AVISOS},
            {"Ajustes",   CARD_AJUSTES}
        };
        for (String[] item : itens) sidebar.add(criarBotaoMenu(item[0], item[1]));

        sidebar.add(Box.createVerticalGlue());
        sidebar.add(criarBotaoSair());
        return sidebar;
    }

    private JButton criarBotaoMenu(String texto, String card) {
        JButton btn = new JButton(texto);
        btn.setFont(Cores.FONTE_MENU);
        btn.setForeground(Cores.TEXTO_CLARO);
        btn.setBackground(Cores.AZUL_ESCURO);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setMaximumSize(new Dimension(200, 44));
        btn.setPreferredSize(new Dimension(200, 44));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 0));
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(Cores.AZUL_MEDIO); btn.setOpaque(true); }
            public void mouseExited(MouseEvent e)  { btn.setBackground(Cores.AZUL_ESCURO); btn.setOpaque(false); }
        });
        btn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { cardLayout.show(painelConteudo, card); }
        });
        return btn;
    }

    private JButton criarBotaoSair() {
        JButton btn = new JButton("Sair");
        btn.setFont(Cores.FONTE_MENU);
        btn.setForeground(new Color(248, 113, 113));
        btn.setBackground(Cores.AZUL_ESCURO);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setMaximumSize(new Dimension(200, 44));
        btn.setPreferredSize(new Dimension(200, 44));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 0));
        btn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new AuthController().logout();
                new TelaLogin().setVisible(true);
                dispose();
            }
        });
        return btn;
    }

    // ===================== PAINEL =====================

    private JPanel criarPainelPainel() {
        JPanel painel = new JPanel(new BorderLayout(20, 20));
        painel.setBackground(new Color(241, 245, 249));
        painel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel titulo = new JLabel("Seja bem-vindo, " + concierge.getNome() + "!");
        titulo.setFont(Cores.FONTE_TITULO);
        titulo.setForeground(Cores.TEXTO_ESCURO);
        painel.add(titulo, BorderLayout.NORTH);

        JPanel cards = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 0));
        cards.setOpaque(false);

        int reservasHoje = reservaCtrl.contarReservasHoje();
        int pendentes    = vistoriaCtrl.contarPendentes();

        cards.add(criarCard("Reservas de hoje:", reservasHoje));
        cards.add(criarCard("Vistorias pendentes:", pendentes));

        painel.add(cards, BorderLayout.CENTER);

        JLabel info = new JLabel("Turno: " + concierge.getTurno() + "  |  Use o menu lateral para navegar.");
        info.setFont(Cores.FONTE_NORMAL);
        info.setForeground(new Color(100, 116, 139));
        painel.add(info, BorderLayout.SOUTH);
        return painel;
    }

    private JPanel criarCard(String titulo, int numero) {
        JPanel card = new JPanel(new BorderLayout(0, 6));
        card.setBackground(Cores.BRANCO);
        card.setPreferredSize(new Dimension(200, 110));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Cores.CINZA_CLARO, 1, true),
            BorderFactory.createEmptyBorder(14, 14, 14, 14)
        ));
        JLabel lblTit = new JLabel(titulo);
        lblTit.setFont(Cores.FONTE_NORMAL);
        JLabel lblNum = new JLabel(String.valueOf(numero));
        lblNum.setFont(Cores.FONTE_CARD_NUM);
        lblNum.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(lblTit, BorderLayout.NORTH);
        card.add(lblNum, BorderLayout.CENTER);
        return card;
    }

    // ===================== RESERVAS (HOJE) =====================

    private JPanel criarPainelReservas() {
        JPanel painel = new JPanel(new BorderLayout(0, 16));
        painel.setBackground(new Color(241, 245, 249));
        painel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel titulo = new JLabel("Reservas do Dia");
        titulo.setFont(Cores.FONTE_TITULO);
        titulo.setForeground(Cores.TEXTO_ESCURO);
        painel.add(titulo, BorderLayout.NORTH);

        String[] colunas = {"ID", "Espaco", "Turno", "Morador", "Apt.", "Status", "Check-in"};
        List<Reserva> lista = reservaCtrl.listarDeHoje();
        Object[][] dados = new Object[lista.size()][7];
        SimpleDateFormat sdfHora = new SimpleDateFormat("HH:mm");
        for (int i = 0; i < lista.size(); i++) {
            Reserva r = lista.get(i);
            dados[i][0] = r.getId();
            dados[i][1] = r.getEspaco() != null ? r.getEspaco().getNome() : "-";
            dados[i][2] = r.getTurno().getDescricao();
            dados[i][3] = r.getMorador() != null ? r.getMorador().getNome() : "-";
            dados[i][4] = r.getMorador() != null ? r.getMorador().getApartamento() : "-";
            dados[i][5] = r.getStatus().name();
            dados[i][6] = r.getDataCheckIn() != null ? sdfHora.format(r.getDataCheckIn()) : "-";
        }

        DefaultTableModel modelo = new DefaultTableModel(dados, colunas) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tabela = new JTable(modelo);
        estilizarTabela(tabela);

        JPanel bots = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        bots.setOpaque(false);

        JButton btnCI = criarBotaoAcao("Registrar Check-in", new Color(34, 197, 94));
        btnCI.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int row = tabela.getSelectedRow();
                if (row < 0) { JOptionPane.showMessageDialog(TelaPrincipalConcierge.this, "Selecione uma reserva."); return; }
                int id = (int) modelo.getValueAt(row, 0);
                if (reservaCtrl.registrarCheckIn(id)) {
                    modelo.setValueAt(new java.text.SimpleDateFormat("HH:mm").format(new java.util.Date()), row, 6);
                    JOptionPane.showMessageDialog(TelaPrincipalConcierge.this, "Check-in registrado!");
                }
            }
        });

        JButton btnCO = criarBotaoAcao("Registrar Check-out", Cores.DOURADO);
        btnCO.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int row = tabela.getSelectedRow();
                if (row < 0) { JOptionPane.showMessageDialog(TelaPrincipalConcierge.this, "Selecione uma reserva."); return; }
                int id = (int) modelo.getValueAt(row, 0);
                if (reservaCtrl.registrarCheckOut(id)) {
                    modelo.setValueAt("CONCLUIDA", row, 5);
                    JOptionPane.showMessageDialog(TelaPrincipalConcierge.this, "Check-out registrado!");
                }
            }
        });

        bots.add(btnCI);
        bots.add(btnCO);
        painel.add(new JScrollPane(tabela), BorderLayout.CENTER);
        painel.add(bots, BorderLayout.SOUTH);
        return painel;
    }

    // ===================== VISTORIAS =====================

    private JPanel criarPainelVistorias() {
        JPanel painel = new JPanel(new BorderLayout(0, 16));
        painel.setBackground(new Color(241, 245, 249));
        painel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel titulo = new JLabel("Execucao de Vistoria");
        titulo.setFont(Cores.FONTE_TITULO);
        titulo.setForeground(Cores.TEXTO_ESCURO);
        painel.add(titulo, BorderLayout.NORTH);

        String[] colunas = {"ID", "Espaco", "Tipo", "Concierge", "Finalizada"};
        List<Vistoria> lista = vistoriaCtrl.listarPendentes();
        Object[][] dados = new Object[lista.size()][5];
        for (int i = 0; i < lista.size(); i++) {
            Vistoria v = lista.get(i);
            dados[i][0] = v.getId();
            dados[i][1] = (v.getReserva() != null && v.getReserva().getEspaco() != null)
                          ? v.getReserva().getEspaco().getNome() : "-";
            dados[i][2] = v.getTipo();
            dados[i][3] = v.getConcierge() != null ? v.getConcierge().getNome() : "-";
            dados[i][4] = v.isFinalizada() ? "Sim" : "Nao";
        }

        DefaultTableModel modelo = new DefaultTableModel(dados, colunas) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tabela = new JTable(modelo);
        estilizarTabela(tabela);

        JPanel bots = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        bots.setOpaque(false);

        JButton btnNova = criarBotaoAcao("Nova Vistoria", Cores.AZUL_MEDIO);
        btnNova.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                abrirDialogNovaVistoria(modelo);
            }
        });

        JButton btnExec = criarBotaoAcao("Executar Vistoria Selecionada", Cores.DOURADO);
        btnExec.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int row = tabela.getSelectedRow();
                if (row < 0) { JOptionPane.showMessageDialog(TelaPrincipalConcierge.this, "Selecione uma vistoria."); return; }
                int vistoriaId = (int) modelo.getValueAt(row, 0);
                abrirDialogExecucaoVistoria(vistoriaId, modelo, row);
            }
        });

        bots.add(btnNova);
        bots.add(btnExec);
        painel.add(new JScrollPane(tabela), BorderLayout.CENTER);
        painel.add(bots, BorderLayout.SOUTH);
        return painel;
    }

    private void abrirDialogNovaVistoria(DefaultTableModel modelo) {
        JDialog dialog = new JDialog(this, "Nova Vistoria", true);
        dialog.setSize(380, 220);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new GridBagLayout());
        dialog.getContentPane().setBackground(Cores.BRANCO);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 10, 8, 10);

        List<Reserva> reservasHoje = reservaCtrl.listarDeHoje();
        String[] opcoes = new String[reservasHoje.size()];
        for (int i = 0; i < reservasHoje.size(); i++) {
            Reserva r = reservasHoje.get(i);
            String espNome = r.getEspaco() != null ? r.getEspaco().getNome() : "?";
            opcoes[i] = "#" + r.getId() + " - " + espNome + " (" + r.getTurno().name() + ")";
        }

        gbc.gridx = 0; gbc.gridy = 0;
        dialog.add(new JLabel("Reserva:"), gbc);
        gbc.gridx = 1;
        JComboBox<String> cbReserva = new JComboBox<String>(opcoes.length > 0 ? opcoes : new String[]{"(sem reservas hoje)"});
        dialog.add(cbReserva, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        dialog.add(new JLabel("Tipo:"), gbc);
        gbc.gridx = 1;
        JComboBox<String> cbTipo = new JComboBox<String>(new String[]{"CHECKIN", "CHECKOUT"});
        dialog.add(cbTipo, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        JButton btnCriar = criarBotaoAcao("Criar Vistoria", Cores.AZUL_MEDIO);
        dialog.add(btnCriar, gbc);

        btnCriar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (reservasHoje.isEmpty()) { JOptionPane.showMessageDialog(dialog, "Nenhuma reserva hoje."); return; }
                int idx = cbReserva.getSelectedIndex();
                Reserva reserva = reservasHoje.get(idx);
                String tipo = (String) cbTipo.getSelectedItem();
                int vId = vistoriaCtrl.criarVistoria(reserva.getId(), concierge.getId(), tipo);
                if (vId > 0) {
                    String espNome = reserva.getEspaco() != null ? reserva.getEspaco().getNome() : "-";
                    modelo.addRow(new Object[]{vId, espNome, tipo, concierge.getNome(), "Nao"});
                    JOptionPane.showMessageDialog(dialog, "Vistoria criada! ID: " + vId);
                    dialog.dispose();
                }
            }
        });

        dialog.setVisible(true);
    }

    private void abrirDialogExecucaoVistoria(int vistoriaId, DefaultTableModel modeloTabela, int row) {
        List<ItemVistoria> itens = vistoriaCtrl.listarItens(vistoriaId);

        JDialog dialog = new JDialog(this, "Execucao de Vistoria - ID " + vistoriaId, true);
        dialog.setSize(560, 480);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout(10, 10));
        dialog.getContentPane().setBackground(Cores.BRANCO);

        JPanel topo = new JPanel(new BorderLayout());
        topo.setBackground(Cores.AZUL_ESCURO);
        topo.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        JLabel lblTopo = new JLabel("Vistoria #" + vistoriaId + " - Concierge: " + concierge.getNome());
        lblTopo.setFont(Cores.FONTE_SUBTITULO);
        lblTopo.setForeground(Cores.TEXTO_CLARO);
        topo.add(lblTopo);
        dialog.add(topo, BorderLayout.NORTH);

        JPanel painelItens = new JPanel();
        painelItens.setLayout(new BoxLayout(painelItens, BoxLayout.Y_AXIS));
        painelItens.setBackground(Cores.BRANCO);
        painelItens.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JTextField[] camposObs = new JTextField[itens.size()];
        ButtonGroup[] grupos   = new ButtonGroup[itens.size()];

        for (int i = 0; i < itens.size(); i++) {
            final ItemVistoria item = itens.get(i);
            final int idx = i;

            JPanel linha = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
            linha.setBackground(Cores.BRANCO);

            JLabel lblItem = new JLabel(item.getDescricao());
            lblItem.setFont(Cores.FONTE_NORMAL);
            lblItem.setPreferredSize(new Dimension(160, 28));

            JRadioButton rbOk  = criarRadio("[Ok]",     Cores.VERDE);
            JRadioButton rbAva = criarRadio("[Avariado]", Cores.VERMELHO);
            rbOk.setSelected(true);

            ButtonGroup bg = new ButtonGroup();
            bg.add(rbOk); bg.add(rbAva);
            grupos[i] = bg;

            JTextField tfObs = new JTextField(15);
            tfObs.setFont(Cores.FONTE_PEQUENA);
            tfObs.setBackground(new Color(240, 253, 244));
            tfObs.setBorder(BorderFactory.createTitledBorder("Descricao da avaria"));
            tfObs.setVisible(false);
            camposObs[i] = tfObs;

            rbAva.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) { camposObs[idx].setVisible(true); }
            });
            rbOk.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) { camposObs[idx].setVisible(false); }
            });

            linha.add(lblItem);
            linha.add(rbOk);
            linha.add(rbAva);
            linha.add(tfObs);

            painelItens.add(linha);
            painelItens.add(new JSeparator());
        }

        JScrollPane scroll = new JScrollPane(painelItens);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        dialog.add(scroll, BorderLayout.CENTER);

        JButton btnFinalizar = criarBotaoAcao("[Finalizar vistoria]", Cores.AZUL_ESCURO);
        btnFinalizar.setPreferredSize(new Dimension(0, 46));
        dialog.add(btnFinalizar, BorderLayout.SOUTH);

        btnFinalizar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                for (int i = 0; i < itens.size(); i++) {
                    boolean ok = !camposObs[i].isVisible();
                    String obs  = camposObs[i].getText();
                    vistoriaCtrl.atualizarItem(itens.get(i).getId(), ok, obs);
                }
                vistoriaCtrl.finalizarVistoria(vistoriaId);
                modeloTabela.setValueAt("Sim", row, 4);
                JOptionPane.showMessageDialog(dialog, "Vistoria finalizada com sucesso!");
                dialog.dispose();
            }
        });

        dialog.setVisible(true);
    }

    private JRadioButton criarRadio(String texto, Color cor) {
        JRadioButton rb = new JRadioButton(texto);
        rb.setFont(Cores.FONTE_NORMAL);
        rb.setForeground(cor);
        rb.setBackground(Cores.BRANCO);
        rb.setBorder(BorderFactory.createLineBorder(cor, 1));
        rb.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return rb;
    }

    // ===================== ENTREGAS =====================

    private JPanel criarPainelEntregas() {
        JPanel painel = new JPanel(new BorderLayout(0, 16));
        painel.setBackground(new Color(241, 245, 249));
        painel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel titulo = new JLabel("Registro de Entregas");
        titulo.setFont(Cores.FONTE_TITULO);
        titulo.setForeground(Cores.TEXTO_ESCURO);
        painel.add(titulo, BorderLayout.NORTH);

        String[] colunas = {"ID", "Apt.", "Destinatario", "Descricao", "Data/Hora", "Retirado"};
        DefaultTableModel modelo = new DefaultTableModel(colunas, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        List<Entrega> entregas = entregaCtrl.listarTodas();
        for (int i = 0; i < entregas.size(); i++) {
            Entrega en = entregas.get(i);
            modelo.addRow(new Object[]{
                en.getId(),
                en.getApartamento(),
                en.getDestinatario(),
                en.getDescricao(),
                sdf.format(en.getDataHora()),
                en.isRetirado() ? "Sim" : "Nao"
            });
        }

        JTable tabela = new JTable(modelo);
        estilizarTabela(tabela);

        JPanel bots = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        bots.setOpaque(false);

        JButton btnRegistrar = criarBotaoAcao("Registrar Entrega", Cores.AZUL_MEDIO);
        btnRegistrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JTextField tfApto = new JTextField(8);
                JTextField tfDest = new JTextField(20);
                JTextField tfDesc = new JTextField(20);
                Object[] campos = {"Apartamento:", tfApto, "Destinatario:", tfDest, "Descricao:", tfDesc};
                int op = JOptionPane.showConfirmDialog(TelaPrincipalConcierge.this,
                    campos, "Nova Entrega", JOptionPane.OK_CANCEL_OPTION);
                if (op == JOptionPane.OK_OPTION) {
                    String apto = tfApto.getText().trim();
                    String dest = tfDest.getText().trim();
                    String desc = tfDesc.getText().trim();
                    if (!apto.isEmpty() && !dest.isEmpty()) {
                        if (entregaCtrl.registrar(apto, dest, desc)) {
                            String agora = new SimpleDateFormat("dd/MM/yyyy HH:mm").format(new Date());
                            List<Entrega> atualizadas = entregaCtrl.listarTodas();
                            Entrega ultima = atualizadas.get(0);
                            modelo.insertRow(0, new Object[]{ultima.getId(), apto, dest, desc, agora, "Nao"});
                        }
                    }
                }
            }
        });

        JButton btnRetirado = criarBotaoAcao("Marcar Retirado", new Color(34, 197, 94));
        btnRetirado.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int row = tabela.getSelectedRow();
                if (row < 0) { JOptionPane.showMessageDialog(TelaPrincipalConcierge.this, "Selecione uma entrega."); return; }
                int id = (int) modelo.getValueAt(row, 0);
                if (entregaCtrl.marcarRetirado(id)) {
                    modelo.setValueAt("Sim", row, 5);
                }
            }
        });

        bots.add(btnRegistrar);
        bots.add(btnRetirado);
        painel.add(new JScrollPane(tabela), BorderLayout.CENTER);
        painel.add(bots, BorderLayout.SOUTH);
        return painel;
    }

    // ===================== AVISOS =====================

    private JPanel criarPainelAvisos() {
        JPanel painel = new JPanel(new BorderLayout(0, 16));
        painel.setBackground(new Color(241, 245, 249));
        painel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel titulo = new JLabel("Mural de Avisos");
        titulo.setFont(Cores.FONTE_TITULO);
        titulo.setForeground(Cores.TEXTO_ESCURO);
        painel.add(titulo, BorderLayout.NORTH);

        JTextArea area = new JTextArea();
        area.setFont(Cores.FONTE_NORMAL);
        area.setEditable(false);
        area.setBackground(Cores.BRANCO);
        area.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        List<Aviso> avisos = avisoCtrl.listarAtivos();
        StringBuilder sb = new StringBuilder("--- Avisos do Condominio ---\n\n");
        for (int i = 0; i < avisos.size(); i++) {
            Aviso av = avisos.get(i);
            sb.append(sdf.format(av.getDataPublicacao()));
            sb.append(" - ");
            sb.append(av.getTitulo());
            sb.append("\n");
            sb.append(av.getConteudo());
            sb.append("\n\n");
        }
        if (avisos.isEmpty()) sb.append("Nenhum aviso no momento.");
        area.setText(sb.toString());

        painel.add(new JScrollPane(area), BorderLayout.CENTER);
        return painel;
    }

    // ===================== AJUSTES =====================

    private JPanel criarPainelAjustes() {
        JPanel painel = new JPanel();
        painel.setBackground(new Color(241, 245, 249));
        painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));
        painel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        JLabel titulo = new JLabel("Meu Perfil");
        titulo.setFont(Cores.FONTE_TITULO);
        titulo.setForeground(Cores.TEXTO_ESCURO);
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        painel.add(titulo);
        painel.add(Box.createVerticalStrut(24));

        JPanel card = new JPanel(new GridLayout(4, 2, 10, 12));
        card.setBackground(Cores.BRANCO);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Cores.CINZA_CLARO),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        adicionarCampoInfo(card, "Nome:",    concierge.getNome());
        adicionarCampoInfo(card, "E-mail:",  concierge.getEmail());
        adicionarCampoInfo(card, "Turno:",   concierge.getTurno());
        adicionarCampoInfo(card, "Status:",  concierge.isAtivo() ? "Ativo" : "Inativo");

        painel.add(card);
        return painel;
    }

    private void adicionarCampoInfo(JPanel card, String label, String valor) {
        JLabel lbl = new JLabel(label);
        lbl.setFont(Cores.FONTE_BOTAO);
        lbl.setForeground(new Color(71, 85, 105));
        JLabel val = new JLabel(valor);
        val.setFont(Cores.FONTE_NORMAL);
        val.setForeground(Cores.TEXTO_ESCURO);
        card.add(lbl);
        card.add(val);
    }

    // ===================== UTILITARIOS =====================

    private void estilizarTabela(JTable tabela) {
        tabela.setFont(Cores.FONTE_NORMAL);
        tabela.setRowHeight(28);
        tabela.setGridColor(Cores.CINZA_CLARO);
        tabela.setBackground(Cores.BRANCO);
        tabela.setForeground(Cores.TEXTO_ESCURO);
        tabela.setSelectionBackground(new Color(219, 234, 254));
        tabela.setFillsViewportHeight(true);

        JTableHeader header = tabela.getTableHeader();
        header.setFont(Cores.FONTE_BOTAO);
        header.setBackground(Cores.DOURADO);
        header.setForeground(Cores.TEXTO_CLARO);
        header.setReorderingAllowed(false);
    }

    private JButton criarBotaoAcao(String texto, Color cor) {
        JButton btn = new JButton(texto);
        btn.setFont(Cores.FONTE_BOTAO);
        btn.setForeground(Cores.TEXTO_CLARO);
        btn.setBackground(cor);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        return btn;
    }
}
