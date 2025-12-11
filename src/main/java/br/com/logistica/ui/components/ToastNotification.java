package br.com.logistica.ui.components;

import br.com.logistica.ui.config.UIConstants;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ToastNotification extends JWindow {

    private static final int TOAST_WIDTH = 380;
    private static final int TOAST_HEIGHT = 70;
    private static final int DISPLAY_DURATION = 4000;
    private static final int MARGIN_TOP = 25;

    private final JFrame parent;
    private float opacity = 0.0f;
    private Timer fadeInTimer;
    private Timer fadeOutTimer;

    public enum TipoToast {
        SUCESSO(UIConstants.ACCENT_SUCCESS, "CHECK"),
        ERRO(UIConstants.ACCENT_ERROR, "CROSS"),
        AVISO(UIConstants.ACCENT_WARNING, "TAG"),
        INFO(UIConstants.ACCENT_INFO, "DOC");

        private final Color cor;
        private final String iconName;

        TipoToast(Color cor, String iconName) {
            this.cor = cor;
            this.iconName = iconName;
        }
    }

    public ToastNotification(JFrame parent, String mensagem, TipoToast tipo) {
        super(parent);
        this.parent = parent;

        // Define o fundo da JANELA como transparente
        setBackground(new Color(0, 0, 0, 0));
        setSize(TOAST_WIDTH, TOAST_HEIGHT);
        setAlwaysOnTop(true);
        setLayout(new BorderLayout());

        // Remove qualquer decoração padrão
        getRootPane().setOpaque(false);
        ((JComponent) getContentPane()).setOpaque(false);

        JPanel painel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

                // Fundo Dark Glass
                g2.setColor(new Color(30, 30, 40, 230));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), UIConstants.BORDER_RADIUS * 2,
                        UIConstants.BORDER_RADIUS * 2);

                // Glow Border
                g2.setColor(new Color(tipo.cor.getRed(), tipo.cor.getGreen(), tipo.cor.getBlue(), 100));
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawRoundRect(1, 1, getWidth() - 2, getHeight() - 2, UIConstants.BORDER_RADIUS * 2,
                        UIConstants.BORDER_RADIUS * 2);

                // Status Bar
                g2.setColor(tipo.cor);
                g2.fillRoundRect(6, 15, 4, getHeight() - 30, 2, 2);

                // Ícone
                Icon icon = Icons.getIcon(tipo.iconName, 24, tipo.cor);
                icon.paintIcon(this, g2, 20, (getHeight() - 24) / 2);

                // Texto Mensagem
                g2.setFont(new Font(UIConstants.FONT_FAMILY, Font.PLAIN, 13));
                g2.setColor(Color.WHITE);
                FontMetrics fm = g2.getFontMetrics();
                int textX = 60;
                int textY = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
                g2.drawString(mensagem, textX, textY);

                // Texto Fechar 'x'
                g2.setFont(new Font(UIConstants.FONT_FAMILY, Font.BOLD, 18));
                g2.setColor(new Color(150, 150, 160));
                String closeText = "×";
                int closeTextX = TOAST_WIDTH - 25;
                int closeTextY = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
                g2.drawString(closeText, closeTextX, closeTextY);

                g2.dispose();
            }
        };
        painel.setOpaque(false);
        painel.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {
                // Área de clique do botão fechar (aprox)
                if (e.getX() > TOAST_WIDTH - 40) {
                    fechar();
                } else {
                    // Clique no corpo fecha também imediatamente
                    fechar();
                }
            }

        });

        add(painel, BorderLayout.CENTER);
    }

    private void posicionar() {
        if (parent != null && parent.isVisible()) {
            Point loc = parent.getLocationOnScreen();
            int x = loc.x + (parent.getWidth() - TOAST_WIDTH) / 2;
            int y = loc.y + MARGIN_TOP; // Um pouco abaixo do topo do frame
            setLocation(x, y);
        } else {
            // Centraliza na tela se não tiver parent visível
            Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
            setLocation((screen.width - TOAST_WIDTH) / 2, 50);
        }
    }

    public void exibir() {
        posicionar(); // Set initial position before animation
        setVisible(true);
        animarEntrada();

        Timer displayTimer = new Timer(DISPLAY_DURATION, e -> fechar());
        displayTimer.setRepeats(false);
        displayTimer.start();
    }

    private void fechar() {
        if (fadeOutTimer != null && fadeOutTimer.isRunning())
            return;
        animarSaida();
    }

    private void animarEntrada() {
        opacity = 0.0f;
        setOpacity(opacity);
        // Slide down effect
        final int finalY = getY(); // Get the calculated Y from posicionar()
        final int startY = finalY - 20; // Start 20 pixels above final position
        setLocation(getX(), startY);

        fadeInTimer = new Timer(20, e -> {
            opacity += 0.05f;
            int currentY = getY();
            if (currentY < finalY) {
                setLocation(getX(), currentY + 1); // Slide down pixel by pixel
            }

            if (opacity >= 0.95f) { // Translucidez final
                opacity = 0.95f;
                setOpacity(opacity);
                fadeInTimer.stop();
            } else {
                setOpacity(opacity);
            }
        });
        fadeInTimer.start();
    }

    private void animarSaida() {
        fadeOutTimer = new Timer(20, e -> {
            opacity -= 0.05f;
            if (opacity <= 0.0f) {
                opacity = 0.0f;
                setOpacity(opacity);
                fadeOutTimer.stop();
                dispose();
            } else {
                setOpacity(opacity);
            }
        });
        fadeOutTimer.start();
    }

    public static void mostrarSucesso(JFrame parent, String msg) {
        new ToastNotification(parent, msg, TipoToast.SUCESSO).exibir();
    }

    public static void mostrarErro(JFrame parent, String msg) {
        new ToastNotification(parent, msg, TipoToast.ERRO).exibir();
    }

    public static void mostrarAviso(JFrame parent, String msg) {
        new ToastNotification(parent, msg, TipoToast.AVISO).exibir();
    }

    public static void mostrarInfo(JFrame parent, String msg) {
        new ToastNotification(parent, msg, TipoToast.INFO).exibir();
    }
}