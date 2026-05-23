package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TelaBemVindo extends JFrame {

    public TelaBemVindo() {
        setTitle("Smartbooking");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 560);
        setLocationRelativeTo(null);
        setResizable(false);
        construirTela();
    }

    private void construirTela() {
        JPanel raiz = new JPanel(new BorderLayout());
        raiz.setBackground(Cores.AZUL_ESCURO);

        // Painel esquerdo
        JPanel esquerda = new JPanel();
        esquerda.setBackground(Cores.AZUL_ESCURO);
        esquerda.setLayout(new BoxLayout(esquerda, BoxLayout.Y_AXIS));
        esquerda.setBorder(BorderFactory.createEmptyBorder(50, 60, 50, 40));

        JLabel lblLogo = new JLabel("Smartbooking");
        lblLogo.setFont(Cores.FONTE_LOGO);
        lblLogo.setForeground(Cores.TEXTO_CLARO);
        lblLogo.setAlignmentX(Component.LEFT_ALIGNMENT);

        esquerda.add(lblLogo);
        esquerda.add(Box.createVerticalStrut(60));

        JLabel lblTitulo = new JLabel("<html>Viva momentos<br>exclusivos</html>");
        lblTitulo.setFont(Cores.FONTE_TITULO);
        lblTitulo.setForeground(Cores.TEXTO_CLARO);
        lblTitulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        esquerda.add(lblTitulo);

        esquerda.add(Box.createVerticalStrut(30));

        JLabel lblSub = new JLabel("<html>Reserve seus espacos de lazer com a<br>simplicidade que voce merece.</html>");
        lblSub.setFont(Cores.FONTE_NORMAL);
        lblSub.setForeground(new Color(148, 163, 184));
        lblSub.setAlignmentX(Component.LEFT_ALIGNMENT);
        esquerda.add(lblSub);

        esquerda.add(Box.createVerticalStrut(50));

        JButton btnComecar = criarBotaoPrimario("Comecar");
        btnComecar.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnComecar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new TelaLogin().setVisible(true);
                dispose();
            }
        });
        esquerda.add(btnComecar);

        // Painel direito (placeholder de imagem)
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

    private JButton criarBotaoPrimario(String texto) {
        JButton btn = new JButton(texto) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setText(texto);
        btn.setFont(Cores.FONTE_BOTAO);
        btn.setForeground(Cores.TEXTO_CLARO);
        btn.setBackground(new Color(37, 70, 130));
        btn.setOpaque(false);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(160, 42));
        btn.setMaximumSize(new Dimension(160, 42));
        return btn;
    }
}
