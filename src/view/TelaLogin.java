package view;

import controller.AuthController;
import model.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TelaLogin extends JFrame {

    private JTextField  campEmail;
    private JPasswordField campSenha;
    private AuthController authCtrl = new AuthController();

    public TelaLogin() {
        setTitle("Smartbooking - Acesse sua conta");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 560);
        setLocationRelativeTo(null);
        setResizable(false);
        construirTela();
    }

    private void construirTela() {
        JPanel raiz = new JPanel(new BorderLayout());
        raiz.setBackground(Cores.AZUL_ESCURO);

        // --- Painel esquerdo (formulario) ---
        JPanel esquerda = new JPanel();
        esquerda.setBackground(Cores.AZUL_ESCURO);
        esquerda.setLayout(new BoxLayout(esquerda, BoxLayout.Y_AXIS));
        esquerda.setBorder(BorderFactory.createEmptyBorder(50, 60, 50, 40));

        JLabel lblLogo = new JLabel("Smartbooking");
        lblLogo.setFont(Cores.FONTE_LOGO);
        lblLogo.setForeground(Cores.TEXTO_CLARO);
        lblLogo.setAlignmentX(Component.LEFT_ALIGNMENT);
        esquerda.add(lblLogo);

        esquerda.add(Box.createVerticalStrut(40));

        JLabel lblTitulo = new JLabel("Acesse sua conta");
        lblTitulo.setFont(Cores.FONTE_TITULO);
        lblTitulo.setForeground(Cores.TEXTO_CLARO);
        lblTitulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        esquerda.add(lblTitulo);

        esquerda.add(Box.createVerticalStrut(30));

        campEmail = new JTextField("Usuario ou e-mail");
        estilizarCampo(campEmail);
        campEmail.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (campEmail.getText().equals("Usuario ou e-mail")) campEmail.setText("");
            }
        });
        esquerda.add(campEmail);

        esquerda.add(Box.createVerticalStrut(12));

        campSenha = new JPasswordField();
        campSenha.setEchoChar('*');
        campSenha.putClientProperty("placeholder", "Senha");
        estilizarCampo(campSenha);
        esquerda.add(campSenha);

        esquerda.add(Box.createVerticalStrut(6));

        JLabel lblEsqueci = new JLabel("Esqueci minha senha");
        lblEsqueci.setFont(Cores.FONTE_PEQUENA);
        lblEsqueci.setForeground(new Color(148, 163, 184));
        lblEsqueci.setAlignmentX(Component.RIGHT_ALIGNMENT);
        lblEsqueci.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        esquerda.add(lblEsqueci);

        esquerda.add(Box.createVerticalStrut(8));

        JCheckBox chkLembrar = new JCheckBox("Lembrar de mim");
        chkLembrar.setFont(Cores.FONTE_PEQUENA);
        chkLembrar.setForeground(new Color(148, 163, 184));
        chkLembrar.setBackground(Cores.AZUL_ESCURO);
        chkLembrar.setAlignmentX(Component.LEFT_ALIGNMENT);
        esquerda.add(chkLembrar);

        esquerda.add(Box.createVerticalStrut(20));

        JButton btnEntrar = criarBotaoEntrar("Entrar");
        btnEntrar.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnEntrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                realizarLogin();
            }
        });
        getRootPane().setDefaultButton(btnEntrar);
        esquerda.add(btnEntrar);

        esquerda.add(Box.createVerticalStrut(20));

        JLabel lblPrimeiro = new JLabel("Primeiro acesso  /  Ativar conta");
        lblPrimeiro.setFont(Cores.FONTE_PEQUENA);
        lblPrimeiro.setForeground(new Color(148, 163, 184));
        lblPrimeiro.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblPrimeiro.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        lblPrimeiro.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                JOptionPane.showMessageDialog(TelaLogin.this,
                    "Contate o administrador do condominio para ativar sua conta.",
                    "Ativar Conta", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        esquerda.add(lblPrimeiro);

        // --- Painel direito (placeholder) ---
        JPanel direita = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(new Color(203, 213, 225));
                g.fillRoundRect(20, 20, getWidth() - 40, getHeight() - 40, 30, 30);
                g.setColor(new Color(148, 163, 184));
                g.drawLine(20, 20, getWidth() - 20, getHeight() - 20);
                g.drawLine(getWidth() - 20, 20, 20, getHeight() - 20);
            }
        };
        direita.setBackground(Cores.AZUL_ESCURO);
        direita.setPreferredSize(new Dimension(320, 400));

        raiz.add(esquerda, BorderLayout.CENTER);
        raiz.add(direita,  BorderLayout.EAST);
        setContentPane(raiz);
    }

    private void estilizarCampo(JTextField campo) {
        campo.setFont(Cores.FONTE_NORMAL);
        campo.setForeground(Cores.TEXTO_ESCURO);
        campo.setBackground(Cores.BRANCO);
        campo.setMaximumSize(new Dimension(340, 40));
        campo.setPreferredSize(new Dimension(340, 40));
        campo.setAlignmentX(Component.LEFT_ALIGNMENT);
        campo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Cores.CINZA_CLARO, 1, true),
            BorderFactory.createEmptyBorder(4, 10, 4, 10)
        ));
    }

    private JButton criarBotaoEntrar(String texto) {
        JButton btn = new JButton(texto);
        btn.setFont(Cores.FONTE_BOTAO);
        btn.setForeground(Cores.TEXTO_CLARO);
        btn.setBackground(new Color(23, 52, 105));
        btn.setOpaque(true);
        btn.setContentAreaFilled(true);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(160, 44));
        btn.setMaximumSize(new Dimension(160, 44));
        return btn;
    }

    private void realizarLogin() {
        String email = campEmail.getText().trim();
        String senha = new String(campSenha.getPassword());

        if (email.isEmpty() || email.equals("Usuario ou e-mail") || senha.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Preencha o e-mail e a senha.", "Atencao", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Usuario usuario = authCtrl.autenticar(email, senha);
        if (usuario == null) {
            JOptionPane.showMessageDialog(this,
                "E-mail ou senha incorretos.", "Erro de Login", JOptionPane.ERROR_MESSAGE);
            return;
        }

        dispose();

        if (usuario.getTipo() == model.TipoUsuario.ADMINISTRADOR) {
            new TelaPrincipalAdmin((model.Administrador) usuario).setVisible(true);
        } else if (usuario.getTipo() == model.TipoUsuario.CONCIERGE) {
            new TelaPrincipalConcierge((model.Concierge) usuario).setVisible(true);
        } else {
            new TelaPrincipalMorador((model.Morador) usuario).setVisible(true);
        }
    }
}
