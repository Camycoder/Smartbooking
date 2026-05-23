package view;

import controller.*;
import model.*;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.List;

public class TelaPrincipalAdmin extends JFrame {

    private Administrador admin;
    private JPanel        painelConteudo;
    private CardLayout    cardLayout;

    private ReservaController  reservaCtrl  = new ReservaController();
    private VistoriaController vistoriaCtrl = new VistoriaController();
    private EspacoController   espacoCtrl   = new EspacoController();
    private UsuarioController  usuarioCtrl  = new UsuarioController();

    private static final String CARD_VISAO       = "VISAO";
    private static final String CARD_RESERVAS    = "RESERVAS";
    private static final String CARD_VISTORIAS   = "VISTORIAS";
    private static final String CARD_MORADORES   = "MORADORES";
    private static final String CARD_CONFIG      = "CONFIG";

    public TelaPrincipalAdmin(Administrador admin) {
        this.admin = admin;
        setTitle("Smartbooking - Administrador");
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

        painelConteudo.add(criarPainelVisaoGeral(),  CARD_VISAO);
        painelConteudo.add(criarPainelReservas(),    CARD_RESERVAS);
        painelConteudo.add(criarPainelVistorias(),   CARD_VISTORIAS);
        painelConteudo.add(criarPainelMoradores(),   CARD_MORADORES);
        painelConteudo.add(criarPainelConfig(),      CARD_CONFIG);

        raiz.add(painelConteudo, BorderLayout.CENTER);
        setContentPane(raiz);
    }

    // ===================== SIDEBAR =====================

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
            {"Visao geral",   CARD_VISAO},
            {"Reservas",      CARD_RESERVAS},
            {"Vistorias",     CARD_VISTORIAS},
            {"Moradores",     CARD_MORADORES},
            {"Configuracoes", CARD_CONFIG}
        };

        for (String[] item : itens) {
            sidebar.add(criarBotaoMenu(item[0], item[1]));
        }

        sidebar.add(Box.createVerticalGlue());
        sidebar.add(criarBotaoSair());
        return sidebar;
    }

    private JButton criarBotaoMenu(final String texto, final String card) {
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
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(painelConteudo, card);
            }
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

    // ===================== VISAO GERAL =====================

    private JPanel criarPainelVisaoGeral() {
        JPanel painel = new JPanel(new BorderLayout(20, 20));
        painel.setBackground(new Color(241, 245, 249));
        painel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        // Topo: busca + boas-vindas
        JPanel topoNorth = new JPanel(new BorderLayout(0, 8));
        topoNorth.setOpaque(false);

        JTextField busca = new JTextField("Busca");
        busca.setFont(Cores.FONTE_NORMAL);
        busca.setHorizontalAlignment(SwingConstants.CENTER);
        busca.setPreferredSize(new Dimension(300, 36));
        JPanel topoBusca = new JPanel(new FlowLayout(FlowLayout.CENTER));
        topoBusca.setOpaque(false);
        topoBusca.add(busca);

        JLabel lblBemVindo = new JLabel("Seja bem vindo administrador()!");
        lblBemVindo.setFont(Cores.FONTE_SUBTITULO);
        lblBemVindo.setForeground(Cores.TEXTO_ESCURO);
        lblBemVindo.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));

        topoNorth.add(topoBusca,   BorderLayout.NORTH);
        topoNorth.add(lblBemVindo, BorderLayout.SOUTH);
        painel.add(topoNorth, BorderLayout.NORTH);

        // Centro: cards + tabela
        JPanel centro = new JPanel(new BorderLayout(20, 20));
        centro.setOpaque(false);

        // Cards de estatistica
        JPanel painelCards = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 0));
        painelCards.setOpaque(false);

        int reservasHoje    = reservaCtrl.contarReservasHoje();
        int vistoriasPend   = vistoriaCtrl.contarPendentes();

        painelCards.add(criarCard("Reservas de hoje:", reservasHoje));
        painelCards.add(criarCard("Vistorias pendentes:", vistoriasPend));

        centro.add(painelCards, BorderLayout.NORTH);

        // Tabela ultimas atividades
        JPanel painelTabela = new JPanel(new BorderLayout());
        painelTabela.setOpaque(false);

        JLabel lblAtiv = new JLabel("  Ultimas atividades:");
        lblAtiv.setFont(Cores.FONTE_SUBTITULO);
        lblAtiv.setForeground(Cores.TEXTO_ESCURO);

        String[] colunas = {"Local", "Horario", "Status"};
        List<Reserva> reservas = reservaCtrl.listarTodas();
        int linhas = Math.min(reservas.size(), 8);
        Object[][] dados = new Object[linhas][3];
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        for (int i = 0; i < linhas; i++) {
            Reserva r = reservas.get(i);
            dados[i][0] = r.getEspaco() != null ? r.getEspaco().getNome() : "-";
            dados[i][1] = sdf.format(r.getData()) + " " + r.getTurno().name();
            dados[i][2] = r.getStatus().name();
        }

        JTable tabela = criarTabela(dados, colunas);
        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setBorder(BorderFactory.createEmptyBorder());

        JPanel wrapTabela = new JPanel(new BorderLayout());
        wrapTabela.setBackground(Cores.BRANCO);
        wrapTabela.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Cores.CINZA_CLARO),
            BorderFactory.createEmptyBorder(0, 0, 0, 0)
        ));
        JPanel headerTabela = new JPanel(new BorderLayout());
        headerTabela.setBackground(Cores.DOURADO);
        headerTabela.add(lblAtiv, BorderLayout.WEST);
        headerTabela.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        wrapTabela.add(headerTabela, BorderLayout.NORTH);
        wrapTabela.add(scroll, BorderLayout.CENTER);

        painelTabela.add(wrapTabela, BorderLayout.CENTER);
        centro.add(painelTabela, BorderLayout.CENTER);

        painel.add(centro, BorderLayout.CENTER);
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
        lblTit.setForeground(Cores.TEXTO_ESCURO);

        JLabel lblNum = new JLabel(String.valueOf(numero));
        lblNum.setFont(Cores.FONTE_CARD_NUM);
        lblNum.setForeground(Cores.TEXTO_ESCURO);
        lblNum.setHorizontalAlignment(SwingConstants.CENTER);

        card.add(lblTit, BorderLayout.NORTH);
        card.add(lblNum, BorderLayout.CENTER);
        return card;
    }

    // ===================== RESERVAS =====================

    private JPanel criarPainelReservas() {
        JPanel painel = new JPanel(new BorderLayout(0, 16));
        painel.setBackground(new Color(241, 245, 249));
        painel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel titulo = new JLabel("Gestao de Reservas");
        titulo.setFont(Cores.FONTE_TITULO);
        titulo.setForeground(Cores.TEXTO_ESCURO);
        painel.add(titulo, BorderLayout.NORTH);

        String[] colunas = {"ID", "Espaco", "Data", "Turno", "Morador", "Status"};
        List<Reserva> reservas = reservaCtrl.listarTodas();
        Object[][] dados = new Object[reservas.size()][6];
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        for (int i = 0; i < reservas.size(); i++) {
            Reserva r = reservas.get(i);
            dados[i][0] = r.getId();
            dados[i][1] = r.getEspaco() != null ? r.getEspaco().getNome() : "-";
            dados[i][2] = sdf.format(r.getData());
            dados[i][3] = r.getTurno().getDescricao();
            dados[i][4] = r.getMorador() != null ? r.getMorador().getNome() : "-";
            dados[i][5] = r.getStatus().name();
        }

        DefaultTableModel modelo = new DefaultTableModel(dados, colunas) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tabela = criarTabela(dados, colunas);
        tabela.setModel(modelo);
        JScrollPane scroll = new JScrollPane(tabela);

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        painelBotoes.setOpaque(false);

        JButton btnCancelar = criarBotaoAcao("Cancelar Reserva", Cores.VERMELHO);
        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int row = tabela.getSelectedRow();
                if (row < 0) { JOptionPane.showMessageDialog(TelaPrincipalAdmin.this, "Selecione uma reserva."); return; }
                int id = (int) modelo.getValueAt(row, 0);
                if (reservaCtrl.cancelarReserva(id)) {
                    modelo.setValueAt("CANCELADA", row, 5);
                    JOptionPane.showMessageDialog(TelaPrincipalAdmin.this, "Reserva cancelada.");
                } else {
                    JOptionPane.showMessageDialog(TelaPrincipalAdmin.this, "Nao foi possivel cancelar (status ja alterado).");
                }
            }
        });

        JButton btnNoShow = criarBotaoAcao("Marcar No-Show", Cores.DOURADO);
        btnNoShow.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int row = tabela.getSelectedRow();
                if (row < 0) { JOptionPane.showMessageDialog(TelaPrincipalAdmin.this, "Selecione uma reserva."); return; }
                int id = (int) modelo.getValueAt(row, 0);
                if (reservaCtrl.marcarNoShow(id)) {
                    modelo.setValueAt("NO_SHOW", row, 5);
                } else {
                    JOptionPane.showMessageDialog(TelaPrincipalAdmin.this, "Nao foi possivel marcar (apenas reservas CONFIRMADAS).");
                }
            }
        });

        painelBotoes.add(btnCancelar);
        painelBotoes.add(btnNoShow);

        painel.add(scroll, BorderLayout.CENTER);
        painel.add(painelBotoes, BorderLayout.SOUTH);
        return painel;
    }

    // ===================== VISTORIAS =====================

    private JPanel criarPainelVistorias() {
        JPanel painel = new JPanel(new BorderLayout(0, 16));
        painel.setBackground(new Color(241, 245, 249));
        painel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel titulo = new JLabel("Vistorias");
        titulo.setFont(Cores.FONTE_TITULO);
        titulo.setForeground(Cores.TEXTO_ESCURO);
        painel.add(titulo, BorderLayout.NORTH);

        String[] colunas = {"ID", "Reserva ID", "Espaco", "Concierge", "Tipo", "Finalizada"};
        List<Vistoria> lista = vistoriaCtrl.listarTodas();
        Object[][] dados = new Object[lista.size()][6];
        for (int i = 0; i < lista.size(); i++) {
            Vistoria v = lista.get(i);
            dados[i][0] = v.getId();
            dados[i][1] = v.getReserva() != null ? v.getReserva().getId() : "-";
            dados[i][2] = (v.getReserva() != null && v.getReserva().getEspaco() != null)
                          ? v.getReserva().getEspaco().getNome() : "-";
            dados[i][3] = v.getConcierge() != null ? v.getConcierge().getNome() : "-";
            dados[i][4] = v.getTipo();
            dados[i][5] = v.isFinalizada() ? "Sim" : "Nao";
        }

        DefaultTableModel modelo = new DefaultTableModel(dados, colunas) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tabela = criarTabela(dados, colunas);
        tabela.setModel(modelo);

        painel.add(new JScrollPane(tabela), BorderLayout.CENTER);

        JPanel bots = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bots.setOpaque(false);

        JButton btnPen = criarBotaoAcao("Aplicar Penalidade", Cores.VERMELHO);
        btnPen.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                abrirDialogPenalidade();
            }
        });
        bots.add(btnPen);
        painel.add(bots, BorderLayout.SOUTH);
        return painel;
    }

    private void abrirDialogPenalidade() {
        JDialog dialog = new JDialog(this, "Aplicar Penalidade", true);
        dialog.setSize(420, 340);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new GridBagLayout());
        dialog.getContentPane().setBackground(Cores.BRANCO);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(6, 10, 6, 10);
        gbc.gridx = 0; gbc.gridy = 0;

        List<Morador> moradores = usuarioCtrl.listarMoradores();
        String[] nomes = new String[moradores.size()];
        for (int i = 0; i < moradores.size(); i++) nomes[i] = moradores.get(i).getNome();

        dialog.add(new JLabel("Morador:"), gbc); gbc.gridx = 1;
        JComboBox<String> cbMorador = new JComboBox<String>(nomes);
        dialog.add(cbMorador, gbc);

        gbc.gridx = 0; gbc.gridy++;
        dialog.add(new JLabel("Tipo:"), gbc); gbc.gridx = 1;
        JComboBox<String> cbTipo = new JComboBox<String>(new String[]{"ADVERTENCIA", "MULTA"});
        dialog.add(cbTipo, gbc);

        gbc.gridx = 0; gbc.gridy++;
        dialog.add(new JLabel("Motivo:"), gbc); gbc.gridx = 1;
        JTextField tfMotivo = new JTextField(20);
        dialog.add(tfMotivo, gbc);

        gbc.gridx = 0; gbc.gridy++;
        dialog.add(new JLabel("Valor (R$):"), gbc); gbc.gridx = 1;
        JTextField tfValor = new JTextField("0.00", 10);
        dialog.add(tfValor, gbc);

        gbc.gridx = 0; gbc.gridy++; gbc.gridwidth = 2;
        JButton btnConf = criarBotaoAcao("Confirmar", Cores.AZUL_MEDIO);
        dialog.add(btnConf, gbc);

        btnConf.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int idx  = cbMorador.getSelectedIndex();
                if (idx < 0 || moradores.isEmpty()) return;
                Morador m  = moradores.get(idx);
                String tipo   = (String) cbTipo.getSelectedItem();
                String motivo = tfMotivo.getText().trim();
                double valor  = 0;
                try { valor = Double.parseDouble(tfValor.getText().replace(",", ".")); } catch (NumberFormatException ex) {}
                vistoriaCtrl.aplicarPenalidade(m.getId(), 0, tipo, motivo, valor);
                JOptionPane.showMessageDialog(dialog, "Penalidade aplicada com sucesso!");
                dialog.dispose();
            }
        });

        dialog.setVisible(true);
    }

    // ===================== MORADORES =====================

    private JPanel criarPainelMoradores() {
        JPanel painel = new JPanel(new BorderLayout(0, 16));
        painel.setBackground(new Color(241, 245, 249));
        painel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel titulo = new JLabel("Moradores");
        titulo.setFont(Cores.FONTE_TITULO);
        titulo.setForeground(Cores.TEXTO_ESCURO);
        painel.add(titulo, BorderLayout.NORTH);

        String[] colunas = {"ID", "Nome", "E-mail", "Apartamento", "Advertencias", "Ativo"};
        List<Morador> moradores = usuarioCtrl.listarMoradores();
        Object[][] dados = montarDadosMoradores(moradores);

        DefaultTableModel modelo = new DefaultTableModel(dados, colunas) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tabela = criarTabela(dados, colunas);
        tabela.setModel(modelo);

        JPanel bots = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        bots.setOpaque(false);

        JButton btnCad = criarBotaoAcao("Cadastrar Morador", Cores.AZUL_MEDIO);
        btnCad.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                abrirDialogCadastroMorador(modelo);
            }
        });

        JButton btnDes = criarBotaoAcao("Desativar", Cores.VERMELHO);
        btnDes.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int row = tabela.getSelectedRow();
                if (row < 0) { JOptionPane.showMessageDialog(TelaPrincipalAdmin.this, "Selecione um morador."); return; }
                int id = (int) modelo.getValueAt(row, 0);
                usuarioCtrl.alterarAtivo(id, false);
                modelo.setValueAt("Nao", row, 5);
            }
        });

        bots.add(btnCad);
        bots.add(btnDes);

        painel.add(new JScrollPane(tabela), BorderLayout.CENTER);
        painel.add(bots, BorderLayout.SOUTH);
        return painel;
    }

    private Object[][] montarDadosMoradores(List<Morador> moradores) {
        Object[][] dados = new Object[moradores.size()][6];
        for (int i = 0; i < moradores.size(); i++) {
            Morador m = moradores.get(i);
            dados[i][0] = m.getId();
            dados[i][1] = m.getNome();
            dados[i][2] = m.getEmail();
            dados[i][3] = m.getApartamento();
            dados[i][4] = m.getAdvertencias();
            dados[i][5] = m.isAtivo() ? "Sim" : "Nao";
        }
        return dados;
    }

    private void abrirDialogCadastroMorador(DefaultTableModel modelo) {
        JDialog dialog = new JDialog(this, "Cadastrar Morador", true);
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new GridBagLayout());
        dialog.getContentPane().setBackground(Cores.BRANCO);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(6, 10, 6, 10);

        JTextField tfNome  = new JTextField(20);
        JTextField tfEmail = new JTextField(20);
        JPasswordField pfSenha  = new JPasswordField(20);
        JTextField tfApto  = new JTextField(10);

        String[][] campos = {{"Nome:", ""}, {"E-mail:", ""}, {"Senha:", ""}, {"Apartamento:", ""}};
        JComponent[] comps = {tfNome, tfEmail, pfSenha, tfApto};

        for (int i = 0; i < campos.length; i++) {
            gbc.gridx = 0; gbc.gridy = i;
            dialog.add(new JLabel(campos[i][0]), gbc);
            gbc.gridx = 1;
            dialog.add(comps[i], gbc);
        }

        gbc.gridx = 0; gbc.gridy = campos.length; gbc.gridwidth = 2;
        JButton btnSalvar = criarBotaoAcao("Salvar", Cores.AZUL_MEDIO);
        dialog.add(btnSalvar, gbc);

        btnSalvar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nome  = tfNome.getText().trim();
                String email = tfEmail.getText().trim();
                String senha = new String(pfSenha.getPassword());
                String apto  = tfApto.getText().trim();
                if (nome.isEmpty() || email.isEmpty() || senha.isEmpty() || apto.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Preencha todos os campos."); return;
                }
                if (usuarioCtrl.emailJaCadastrado(email)) {
                    JOptionPane.showMessageDialog(dialog, "E-mail ja cadastrado."); return;
                }
                if (usuarioCtrl.cadastrarMorador(nome, email, senha, apto)) {
                    JOptionPane.showMessageDialog(dialog, "Morador cadastrado com sucesso!");
                    dialog.dispose();
                    // Recarrega lista
                    List<Morador> lista = usuarioCtrl.listarMoradores();
                    modelo.setRowCount(0);
                    Object[][] novos = montarDadosMoradores(lista);
                    for (Object[] row : novos) modelo.addRow(row);
                }
            }
        });

        dialog.setVisible(true);
    }

    // ===================== CONFIGURACOES =====================

    private JPanel criarPainelConfig() {
        JPanel painel = new JPanel(new BorderLayout(0, 16));
        painel.setBackground(new Color(241, 245, 249));
        painel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel titulo = new JLabel("Configuracoes");
        titulo.setFont(Cores.FONTE_TITULO);
        titulo.setForeground(Cores.TEXTO_ESCURO);
        painel.add(titulo, BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(Cores.FONTE_NORMAL);
        tabs.addTab("Espacos",  criarAbaEspacos());
        tabs.addTab("Usuarios", criarAbaUsuarios());
        painel.add(tabs, BorderLayout.CENTER);
        return painel;
    }

    private JPanel criarAbaEspacos() {
        JPanel p = new JPanel(new BorderLayout(0, 10));
        p.setBackground(Cores.BRANCO);
        p.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] colunas = {"ID", "Nome", "Capacidade", "Ativo"};
        List<Espaco> lista = espacoCtrl.listarTodos();
        Object[][] dados = new Object[lista.size()][4];
        for (int i = 0; i < lista.size(); i++) {
            Espaco es = lista.get(i);
            dados[i][0] = es.getId();
            dados[i][1] = es.getNome();
            dados[i][2] = es.getCapacidade();
            dados[i][3] = es.isAtivo() ? "Sim" : "Nao";
        }

        DefaultTableModel modelo = new DefaultTableModel(dados, colunas) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tabela = new JTable(modelo);
        estilizarTabela(tabela);

        JPanel bots = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        bots.setOpaque(false);

        JButton btnNovo = criarBotaoAcao("Novo Espaco", Cores.AZUL_MEDIO);
        btnNovo.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                abrirDialogEspaco(null, modelo);
            }
        });

        JButton btnEdit = criarBotaoAcao("Editar", Cores.DOURADO);
        btnEdit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int row = tabela.getSelectedRow();
                if (row < 0) { JOptionPane.showMessageDialog(TelaPrincipalAdmin.this, "Selecione um espaco."); return; }
                int id = (int) modelo.getValueAt(row, 0);
                abrirDialogEspaco(espacoCtrl.buscarPorId(id), modelo);
            }
        });

        JButton btnDes = criarBotaoAcao("Desativar/Ativar", Cores.VERMELHO);
        btnDes.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int row = tabela.getSelectedRow();
                if (row < 0) return;
                int id = (int) modelo.getValueAt(row, 0);
                boolean ativoAtual = "Sim".equals(modelo.getValueAt(row, 3));
                espacoCtrl.alterarAtivo(id, !ativoAtual);
                modelo.setValueAt(!ativoAtual ? "Sim" : "Nao", row, 3);
            }
        });

        bots.add(btnNovo); bots.add(btnEdit); bots.add(btnDes);
        p.add(new JScrollPane(tabela), BorderLayout.CENTER);
        p.add(bots, BorderLayout.SOUTH);
        return p;
    }

    private void abrirDialogEspaco(Espaco espaco, DefaultTableModel modelo) {
        boolean edicao = (espaco != null);
        JDialog dialog = new JDialog(this, edicao ? "Editar Espaco" : "Novo Espaco", true);
        dialog.setSize(420, 360);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new GridBagLayout());
        dialog.getContentPane().setBackground(Cores.BRANCO);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(6, 10, 6, 10);

        JTextField tfNome  = new JTextField(edicao ? espaco.getNome() : "", 20);
        JTextField tfDesc  = new JTextField(edicao ? espaco.getDescricao() : "", 20);
        JTextField tfCap   = new JTextField(edicao ? String.valueOf(espaco.getCapacidade()) : "0", 10);
        JTextField tfRegras = new JTextField(edicao ? espaco.getRegras() : "", 20);

        String[][] campos = {{"Nome:", ""}, {"Descricao:", ""}, {"Capacidade:", ""}, {"Regras:", ""}};
        JComponent[] comps = {tfNome, tfDesc, tfCap, tfRegras};

        for (int i = 0; i < campos.length; i++) {
            gbc.gridx = 0; gbc.gridy = i;
            dialog.add(new JLabel(campos[i][0]), gbc);
            gbc.gridx = 1;
            dialog.add(comps[i], gbc);
        }

        gbc.gridx = 0; gbc.gridy = campos.length; gbc.gridwidth = 2;
        JButton btnSalvar = criarBotaoAcao("Salvar", Cores.AZUL_MEDIO);
        dialog.add(btnSalvar, gbc);

        btnSalvar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nome  = tfNome.getText().trim();
                String desc  = tfDesc.getText().trim();
                String regras = tfRegras.getText().trim();
                int cap = 0;
                try { cap = Integer.parseInt(tfCap.getText().trim()); } catch (NumberFormatException ex) {}
                if (nome.isEmpty()) { JOptionPane.showMessageDialog(dialog, "Informe o nome."); return; }

                if (edicao) {
                    espacoCtrl.atualizar(espaco.getId(), nome, desc, cap, regras);
                    JOptionPane.showMessageDialog(dialog, "Espaco atualizado!");
                } else {
                    espacoCtrl.cadastrar(nome, desc, cap, regras);
                    JOptionPane.showMessageDialog(dialog, "Espaco cadastrado!");
                }
                dialog.dispose();
                // Recarrega
                List<Espaco> todos = espacoCtrl.listarTodos();
                modelo.setRowCount(0);
                for (Espaco es : todos) {
                    modelo.addRow(new Object[]{es.getId(), es.getNome(), es.getCapacidade(), es.isAtivo() ? "Sim" : "Nao"});
                }
            }
        });

        dialog.setVisible(true);
    }

    private JPanel criarAbaUsuarios() {
        JPanel p = new JPanel(new BorderLayout(0, 10));
        p.setBackground(Cores.BRANCO);
        p.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] colunas = {"ID", "Nome", "Tipo", "E-mail", "Ativo"};
        List<Usuario> lista = usuarioCtrl.listarTodos();
        Object[][] dados = new Object[lista.size()][5];
        for (int i = 0; i < lista.size(); i++) {
            Usuario u = lista.get(i);
            dados[i][0] = u.getId();
            dados[i][1] = u.getNome();
            dados[i][2] = u.getTipo().name();
            dados[i][3] = u.getEmail();
            dados[i][4] = u.isAtivo() ? "Sim" : "Nao";
        }

        DefaultTableModel modelo = new DefaultTableModel(dados, colunas) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tabela = new JTable(modelo);
        estilizarTabela(tabela);

        JPanel bots = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        bots.setOpaque(false);

        JButton btnConcierge = criarBotaoAcao("Cadastrar Concierge", Cores.AZUL_MEDIO);
        btnConcierge.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                abrirDialogCadastroConcierge(modelo);
            }
        });

        JButton btnDes = criarBotaoAcao("Desativar/Ativar", Cores.VERMELHO);
        btnDes.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int row = tabela.getSelectedRow();
                if (row < 0) return;
                int id = (int) modelo.getValueAt(row, 0);
                boolean ativoAtual = "Sim".equals(modelo.getValueAt(row, 4));
                usuarioCtrl.alterarAtivo(id, !ativoAtual);
                modelo.setValueAt(!ativoAtual ? "Sim" : "Nao", row, 4);
            }
        });

        bots.add(btnConcierge); bots.add(btnDes);
        p.add(new JScrollPane(tabela), BorderLayout.CENTER);
        p.add(bots, BorderLayout.SOUTH);
        return p;
    }

    private void abrirDialogCadastroConcierge(DefaultTableModel modelo) {
        JDialog dialog = new JDialog(this, "Cadastrar Concierge", true);
        dialog.setSize(400, 280);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new GridBagLayout());
        dialog.getContentPane().setBackground(Cores.BRANCO);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(6, 10, 6, 10);

        JTextField tfNome  = new JTextField(20);
        JTextField tfEmail = new JTextField(20);
        JPasswordField pfSenha = new JPasswordField(20);
        JComboBox<String> cbTurno = new JComboBox<String>(new String[]{"Manha", "Tarde", "Noite"});

        Object[][] campos = {{"Nome:", tfNome}, {"E-mail:", tfEmail}, {"Senha:", pfSenha}, {"Turno:", cbTurno}};
        for (int i = 0; i < campos.length; i++) {
            gbc.gridx = 0; gbc.gridy = i;
            dialog.add(new JLabel((String) campos[i][0]), gbc);
            gbc.gridx = 1;
            dialog.add((Component) campos[i][1], gbc);
        }

        gbc.gridx = 0; gbc.gridy = campos.length; gbc.gridwidth = 2;
        JButton btnSalvar = criarBotaoAcao("Salvar", Cores.AZUL_MEDIO);
        dialog.add(btnSalvar, gbc);

        btnSalvar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nome  = tfNome.getText().trim();
                String email = tfEmail.getText().trim();
                String senha = new String(pfSenha.getPassword());
                String turno = (String) cbTurno.getSelectedItem();
                if (nome.isEmpty() || email.isEmpty() || senha.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Preencha todos os campos."); return;
                }
                if (usuarioCtrl.emailJaCadastrado(email)) {
                    JOptionPane.showMessageDialog(dialog, "E-mail ja cadastrado."); return;
                }
                if (usuarioCtrl.cadastrarConcierge(nome, email, senha, turno)) {
                    JOptionPane.showMessageDialog(dialog, "Concierge cadastrado com sucesso!");
                    dialog.dispose();
                    List<Usuario> todos = usuarioCtrl.listarTodos();
                    modelo.setRowCount(0);
                    for (Usuario u : todos) {
                        modelo.addRow(new Object[]{u.getId(), u.getNome(), u.getTipo().name(), u.getEmail(), u.isAtivo() ? "Sim" : "Nao"});
                    }
                }
            }
        });

        dialog.setVisible(true);
    }

    // ===================== UTILITARIOS =====================

    private JTable criarTabela(Object[][] dados, String[] colunas) {
        DefaultTableModel modelo = new DefaultTableModel(dados, colunas) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tabela = new JTable(modelo);
        estilizarTabela(tabela);
        return tabela;
    }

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
