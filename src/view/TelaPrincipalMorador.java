package view;

import controller.*;
import model.*;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class TelaPrincipalMorador extends JFrame {

    private Morador   morador;
    private JPanel    painelConteudo;
    private CardLayout cardLayout;

    private ReservaController reservaCtrl = new ReservaController();
    private EspacoController  espacoCtrl  = new EspacoController();
    private AvisoController   avisoCtrl   = new AvisoController();

    private static final String CARD_INICIO    = "INICIO";
    private static final String CARD_NOVA      = "NOVA";
    private static final String CARD_MINHAS    = "MINHAS";
    private static final String CARD_MURAL     = "MURAL";
    private static final String CARD_PERFIL    = "PERFIL";

    // Estado da tela Nova Reserva
    private Espaco       espacoSelecionado;
    private TurnoReserva turnoSelecionado;
    private JLabel       lblResumo;

    public TelaPrincipalMorador(Morador morador) {
        this.morador = morador;
        setTitle("Smartbooking - Morador");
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

        painelConteudo.add(criarPainelInicio(),    CARD_INICIO);
        painelConteudo.add(criarPainelNovaReserva(), CARD_NOVA);
        painelConteudo.add(criarPainelMinhasReservas(), CARD_MINHAS);
        painelConteudo.add(criarPainelMural(),     CARD_MURAL);
        painelConteudo.add(criarPainelPerfil(),    CARD_PERFIL);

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
            {"Inicio",          CARD_INICIO},
            {"Nova reserva",    CARD_NOVA},
            {"Minhas reservas", CARD_MINHAS},
            {"Mural de avisos", CARD_MURAL},
            {"Meu perfil",      CARD_PERFIL}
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

    // ===================== INICIO =====================

    private JPanel criarPainelInicio() {
        JPanel painel = new JPanel(new BorderLayout(20, 20));
        painel.setBackground(new Color(241, 245, 249));
        painel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        JLabel titulo = new JLabel("Ola, " + morador.getNome() + "!");
        titulo.setFont(Cores.FONTE_TITULO);
        titulo.setForeground(Cores.TEXTO_ESCURO);
        painel.add(titulo, BorderLayout.NORTH);

        JPanel centro = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 20));
        centro.setOpaque(false);

        // Card proxima reserva
        List<Reserva> minhas = reservaCtrl.listarPorMorador(morador.getId());
        JPanel cardProxima = new JPanel(new BorderLayout(0, 8));
        cardProxima.setBackground(Cores.BRANCO);
        cardProxima.setPreferredSize(new Dimension(300, 140));
        cardProxima.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Cores.DOURADO, 2, true),
            BorderFactory.createEmptyBorder(16, 16, 16, 16)
        ));

        JLabel lblCardTit = new JLabel("Proxima Reserva");
        lblCardTit.setFont(Cores.FONTE_SUBTITULO);
        lblCardTit.setForeground(Cores.DOURADO);
        cardProxima.add(lblCardTit, BorderLayout.NORTH);

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        String textoProxima = "Nenhuma reserva futura.";
        for (int i = 0; i < minhas.size(); i++) {
            Reserva r = minhas.get(i);
            if (r.getStatus() == StatusReserva.CONFIRMADA && r.getData().after(new Date())) {
                String espNome = r.getEspaco() != null ? r.getEspaco().getNome() : "-";
                textoProxima = "<html>" + espNome + "<br>" + sdf.format(r.getData()) + " - " + r.getTurno().getDescricao() + "</html>";
                break;
            }
        }
        JLabel lblProx = new JLabel(textoProxima);
        lblProx.setFont(Cores.FONTE_NORMAL);
        lblProx.setForeground(Cores.TEXTO_ESCURO);
        cardProxima.add(lblProx, BorderLayout.CENTER);
        centro.add(cardProxima);

        // Card total de reservas
        JPanel cardTotal = new JPanel(new BorderLayout(0, 8));
        cardTotal.setBackground(Cores.BRANCO);
        cardTotal.setPreferredSize(new Dimension(220, 140));
        cardTotal.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Cores.CINZA_CLARO, 1, true),
            BorderFactory.createEmptyBorder(16, 16, 16, 16)
        ));
        JLabel lblTotalTit = new JLabel("Total de Reservas");
        lblTotalTit.setFont(Cores.FONTE_NORMAL);
        JLabel lblTotalNum = new JLabel(String.valueOf(minhas.size()));
        lblTotalNum.setFont(Cores.FONTE_CARD_NUM);
        lblTotalNum.setHorizontalAlignment(SwingConstants.CENTER);
        cardTotal.add(lblTotalTit, BorderLayout.NORTH);
        cardTotal.add(lblTotalNum, BorderLayout.CENTER);
        centro.add(cardTotal);

        painel.add(centro, BorderLayout.CENTER);

        JLabel info = new JLabel("Apartamento: " + morador.getApartamento() + "  |  Advertencias: " + morador.getAdvertencias());
        info.setFont(Cores.FONTE_NORMAL);
        info.setForeground(new Color(100, 116, 139));
        painel.add(info, BorderLayout.SOUTH);

        return painel;
    }

    // ===================== NOVA RESERVA =====================

    private JPanel criarPainelNovaReserva() {
        JPanel painel = new JPanel(new BorderLayout(0, 0));
        painel.setBackground(new Color(241, 245, 249));
        painel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JPanel card = new JPanel(new BorderLayout(0, 16));
        card.setBackground(Cores.BRANCO);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Cores.CINZA_CLARO),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        // Titulo
        JLabel titulo = new JLabel("Nova reserva");
        titulo.setFont(Cores.FONTE_SUBTITULO);
        titulo.setForeground(Cores.BRANCO);
        titulo.setOpaque(true);
        titulo.setBackground(Cores.AZUL_ESCURO);
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        card.add(titulo, BorderLayout.NORTH);

        JPanel corpo = new JPanel();
        corpo.setLayout(new BoxLayout(corpo, BoxLayout.Y_AXIS));
        corpo.setBackground(Cores.BRANCO);

        // Selecao de espaco
        JLabel lblEsp = new JLabel("Selecione o espaco");
        lblEsp.setFont(Cores.FONTE_SUBTITULO);
        lblEsp.setForeground(Cores.TEXTO_ESCURO);
        lblEsp.setAlignmentX(Component.LEFT_ALIGNMENT);
        corpo.add(lblEsp);
        corpo.add(Box.createVerticalStrut(10));

        JPanel painelEspacos = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        painelEspacos.setOpaque(false);
        List<Espaco> espacos = espacoCtrl.listarAtivos();
        JButton[] btsEspacos = new JButton[espacos.size()];

        for (int i = 0; i < espacos.size(); i++) {
            final Espaco esp = espacos.get(i);
            final int idx = i;

            JPanel cardEsp = new JPanel(new BorderLayout(0, 4));
            cardEsp.setBackground(Cores.BRANCO);
            cardEsp.setPreferredSize(new Dimension(120, 100));
            cardEsp.setBorder(BorderFactory.createLineBorder(Cores.CINZA_CLARO));

            // Placeholder de imagem
            JPanel img = new JPanel() {
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    g.setColor(Cores.CINZA_CLARO);
                    g.fillRect(0, 0, getWidth(), getHeight());
                    g.setColor(new Color(148, 163, 184));
                    g.drawLine(0, 0, getWidth(), getHeight());
                    g.drawLine(getWidth(), 0, 0, getHeight());
                }
            };
            img.setPreferredSize(new Dimension(120, 60));

            JLabel lblNome = new JLabel(esp.getNome(), SwingConstants.CENTER);
            lblNome.setFont(Cores.FONTE_PEQUENA);

            JButton btnSel = new JButton("[Selecionar]");
            btnSel.setFont(Cores.FONTE_PEQUENA);
            btnSel.setBackground(Cores.CINZA_CLARO);
            btnSel.setForeground(Cores.TEXTO_ESCURO);
            btnSel.setBorderPainted(false);
            btnSel.setFocusPainted(false);
            btnSel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            btsEspacos[idx] = btnSel;

            btnSel.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    espacoSelecionado = esp;
                    for (JButton b : btsEspacos) {
                        b.setText("[Selecionar]");
                        b.setBackground(Cores.CINZA_CLARO);
                        b.setForeground(Cores.TEXTO_ESCURO);
                    }
                    btnSel.setText("[Selecionado]");
                    btnSel.setBackground(Cores.DOURADO);
                    btnSel.setForeground(Cores.TEXTO_CLARO);
                    atualizarResumo();
                }
            });

            cardEsp.add(img, BorderLayout.NORTH);
            cardEsp.add(lblNome, BorderLayout.CENTER);
            cardEsp.add(btnSel, BorderLayout.SOUTH);
            painelEspacos.add(cardEsp);
        }

        JScrollPane scrollEsp = new JScrollPane(painelEspacos, JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollEsp.setPreferredSize(new Dimension(600, 115));
        scrollEsp.setAlignmentX(Component.LEFT_ALIGNMENT);
        corpo.add(scrollEsp);

        corpo.add(Box.createVerticalStrut(16));

        // Selecao de data e turno
        JLabel lblData = new JLabel("Selecione a data e o horario:");
        lblData.setFont(Cores.FONTE_SUBTITULO);
        lblData.setAlignmentX(Component.LEFT_ALIGNMENT);
        corpo.add(lblData);
        corpo.add(Box.createVerticalStrut(10));

        JPanel painelDataTurno = new JPanel(new BorderLayout(20, 0));
        painelDataTurno.setOpaque(false);
        painelDataTurno.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Spinner de data (calendario simplificado)
        SpinnerDateModel modeloData = new SpinnerDateModel(new Date(), null, null, Calendar.DAY_OF_MONTH);
        JSpinner spinnerData = new JSpinner(modeloData);
        JSpinner.DateEditor editor = new JSpinner.DateEditor(spinnerData, "dd/MM/yyyy");
        spinnerData.setEditor(editor);
        spinnerData.setFont(Cores.FONTE_NORMAL);
        spinnerData.setPreferredSize(new Dimension(160, 120));
        painelDataTurno.add(spinnerData, BorderLayout.WEST);

        // Botoes de turno
        JPanel painelTurnos = new JPanel();
        painelTurnos.setLayout(new BoxLayout(painelTurnos, BoxLayout.Y_AXIS));
        painelTurnos.setOpaque(false);
        ButtonGroup bgTurno = new ButtonGroup();

        TurnoReserva[] turnos = TurnoReserva.values();
        JToggleButton[] btsTurno = new JToggleButton[turnos.length];

        for (int i = 0; i < turnos.length; i++) {
            final TurnoReserva t = turnos[i];
            final int idx = i;

            JToggleButton btn = new JToggleButton(t.getDescricao());
            btn.setFont(Cores.FONTE_NORMAL);
            btn.setBackground(Cores.BRANCO);
            btn.setForeground(Cores.TEXTO_ESCURO);
            btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Cores.CINZA_CLARO),
                BorderFactory.createEmptyBorder(8, 16, 8, 16)
            ));
            btn.setFocusPainted(false);
            btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            btn.setAlignmentX(Component.LEFT_ALIGNMENT);
            btsTurno[idx] = btn;
            bgTurno.add(btn);

            btn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    turnoSelecionado = t;
                    for (JToggleButton b : btsTurno) {
                        b.setBackground(Cores.BRANCO);
                        b.setForeground(Cores.TEXTO_ESCURO);
                    }
                    btn.setBackground(Cores.AZUL_ESCURO);
                    btn.setForeground(Cores.TEXTO_CLARO);
                    atualizarResumo();
                }
            });

            painelTurnos.add(btn);
            painelTurnos.add(Box.createVerticalStrut(6));
        }

        painelDataTurno.add(painelTurnos, BorderLayout.CENTER);
        painelDataTurno.setMaximumSize(new Dimension(600, 140));
        corpo.add(painelDataTurno);

        corpo.add(Box.createVerticalStrut(16));

        // Resumo
        lblResumo = new JLabel("Resumo: Selecione um espaco, data e horario.");
        lblResumo.setFont(Cores.FONTE_NORMAL);
        lblResumo.setForeground(new Color(71, 85, 105));
        lblResumo.setAlignmentX(Component.LEFT_ALIGNMENT);
        corpo.add(lblResumo);

        corpo.add(Box.createVerticalStrut(16));

        // Botao confirmar
        JButton btnConfirmar = new JButton("[CONFIRMAR RESERVA]");
        btnConfirmar.setFont(Cores.FONTE_BOTAO);
        btnConfirmar.setForeground(Cores.TEXTO_CLARO);
        btnConfirmar.setBackground(Cores.AZUL_ESCURO);
        btnConfirmar.setOpaque(true);
        btnConfirmar.setBorderPainted(false);
        btnConfirmar.setFocusPainted(false);
        btnConfirmar.setPreferredSize(new Dimension(300, 46));
        btnConfirmar.setMaximumSize(new Dimension(300, 46));
        btnConfirmar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnConfirmar.setAlignmentX(Component.LEFT_ALIGNMENT);

        btnConfirmar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (espacoSelecionado == null) {
                    JOptionPane.showMessageDialog(TelaPrincipalMorador.this, "Selecione um espaco."); return;
                }
                if (turnoSelecionado == null) {
                    JOptionPane.showMessageDialog(TelaPrincipalMorador.this, "Selecione um horario."); return;
                }
                Date dataSel = (Date) spinnerData.getValue();
                boolean ok = reservaCtrl.criarReserva(morador.getId(), espacoSelecionado.getId(), dataSel, turnoSelecionado);
                if (ok) {
                    JOptionPane.showMessageDialog(TelaPrincipalMorador.this,
                        "Reserva confirmada!\n" + espacoSelecionado.getNome() + " em " +
                        new SimpleDateFormat("dd/MM/yyyy").format(dataSel) + " - " + turnoSelecionado.getDescricao(),
                        "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(TelaPrincipalMorador.this,
                        "Este horario ja esta ocupado. Escolha outro.", "Indisponivel", JOptionPane.WARNING_MESSAGE);
                }
            }
        });

        corpo.add(btnConfirmar);

        card.add(new JScrollPane(corpo), BorderLayout.CENTER);
        painel.add(card, BorderLayout.CENTER);
        return painel;
    }

    private void atualizarResumo() {
        if (lblResumo == null) return;
        if (espacoSelecionado != null && turnoSelecionado != null) {
            lblResumo.setText("Resumo: " + espacoSelecionado.getNome() + " - " + turnoSelecionado.getDescricao());
        } else if (espacoSelecionado != null) {
            lblResumo.setText("Resumo: " + espacoSelecionado.getNome() + " - Selecione o horario.");
        } else if (turnoSelecionado != null) {
            lblResumo.setText("Resumo: Selecione o espaco - " + turnoSelecionado.getDescricao());
        }
    }

    // ===================== MINHAS RESERVAS =====================

    private JPanel criarPainelMinhasReservas() {
        JPanel painel = new JPanel(new BorderLayout(0, 16));
        painel.setBackground(new Color(241, 245, 249));
        painel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel titulo = new JLabel("Minhas Reservas");
        titulo.setFont(Cores.FONTE_TITULO);
        titulo.setForeground(Cores.TEXTO_ESCURO);
        painel.add(titulo, BorderLayout.NORTH);

        String[] colunas = {"ID", "Espaco", "Data", "Turno", "Status"};
        List<Reserva> lista = reservaCtrl.listarPorMorador(morador.getId());
        Object[][] dados = new Object[lista.size()][5];
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        for (int i = 0; i < lista.size(); i++) {
            Reserva r = lista.get(i);
            dados[i][0] = r.getId();
            dados[i][1] = r.getEspaco() != null ? r.getEspaco().getNome() : "-";
            dados[i][2] = sdf.format(r.getData());
            dados[i][3] = r.getTurno().getDescricao();
            dados[i][4] = r.getStatus().name();
        }

        DefaultTableModel modelo = new DefaultTableModel(dados, colunas) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tabela = new JTable(modelo);
        estilizarTabela(tabela);

        JPanel bots = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bots.setOpaque(false);

        JButton btnCancelar = criarBotaoAcao("Cancelar Reserva", Cores.VERMELHO);
        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int row = tabela.getSelectedRow();
                if (row < 0) { JOptionPane.showMessageDialog(TelaPrincipalMorador.this, "Selecione uma reserva."); return; }
                String status = (String) modelo.getValueAt(row, 4);
                if (!"CONFIRMADA".equals(status)) {
                    JOptionPane.showMessageDialog(TelaPrincipalMorador.this, "Apenas reservas CONFIRMADAS podem ser canceladas."); return;
                }
                int id = (int) modelo.getValueAt(row, 0);
                if (reservaCtrl.cancelarReserva(id)) {
                    modelo.setValueAt("CANCELADA", row, 4);
                    JOptionPane.showMessageDialog(TelaPrincipalMorador.this, "Reserva cancelada com sucesso.");
                }
            }
        });

        bots.add(btnCancelar);
        painel.add(new JScrollPane(tabela), BorderLayout.CENTER);
        painel.add(bots, BorderLayout.SOUTH);
        return painel;
    }

    // ===================== MURAL =====================

    private JPanel criarPainelMural() {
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
        StringBuilder sb = new StringBuilder("--- Comunicados do Condominio ---\n\n");
        for (int i = 0; i < avisos.size(); i++) {
            Aviso av = avisos.get(i);
            sb.append(sdf.format(av.getDataPublicacao()));
            sb.append(" - ");
            sb.append(av.getTitulo());
            sb.append("\n");
            sb.append(av.getConteudo());
            sb.append("\n\n");
        }
        if (avisos.isEmpty()) sb.append("Nenhum comunicado no momento.");
        area.setText(sb.toString());

        painel.add(new JScrollPane(area), BorderLayout.CENTER);
        return painel;
    }

    // ===================== PERFIL =====================

    private JPanel criarPainelPerfil() {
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

        JPanel card = new JPanel(new GridLayout(5, 2, 10, 12));
        card.setBackground(Cores.BRANCO);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Cores.CINZA_CLARO),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        adicionarCampoInfo(card, "Nome:",          morador.getNome());
        adicionarCampoInfo(card, "E-mail:",        morador.getEmail());
        adicionarCampoInfo(card, "Apartamento:",   morador.getApartamento());
        adicionarCampoInfo(card, "Advertencias:",  String.valueOf(morador.getAdvertencias()));
        adicionarCampoInfo(card, "Status:",        morador.isAtivo() ? "Ativo" : "Inativo");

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
