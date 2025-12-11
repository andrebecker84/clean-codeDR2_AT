package br.com.logistica.ui.components;

import br.com.logistica.ui.config.UIConstants;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ResultCard extends JPanel {

    private final String title;
    private final String summary;
    private final String fullDetails;
    private final Color accentColor;
    private boolean isHovered = false;

    public ResultCard(String title, String summary, String fullDetails, Color accentColor) {
        this.title = title;
        this.summary = summary;
        this.fullDetails = fullDetails;
        this.accentColor = accentColor;

        setLayout(new BorderLayout());
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        setPreferredSize(new Dimension(0, 70)); // Altura base fechado
        setMaximumSize(new Dimension(Integer.MAX_VALUE, 70));

        add(createContent(), BorderLayout.CENTER);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                zoomDetails();
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                isHovered = true;
                repaint();
                setCursor(new Cursor(Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                isHovered = false;
                repaint();
                setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
            }
        });
    }

    private JPanel createContent() {
        JPanel content = new JPanel(new BorderLayout(10, 0));
        content.setOpaque(false);
        content.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        // Ícone Pasta
        JLabel iconLabel = new JLabel(Icons.getIcon("FOLDER", 24, accentColor));

        // Textos
        JPanel textPanel = new JPanel(new GridLayout(2, 1));
        textPanel.setOpaque(false);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font(UIConstants.FONT_FAMILY, Font.BOLD, 14));
        titleLabel.setForeground(UIConstants.TEXT_PRIMARY);

        JLabel summaryLabel = new JLabel(summary);
        summaryLabel.setFont(new Font(UIConstants.FONT_FAMILY, Font.PLAIN, 12));
        summaryLabel.setForeground(UIConstants.TEXT_SECONDARY);

        textPanel.add(titleLabel);
        textPanel.add(summaryLabel);

        content.add(iconLabel, BorderLayout.WEST);
        content.add(textPanel, BorderLayout.CENTER);

        return content;
    }

    private void zoomDetails() {
        // Efeito de Zoom (Dialog Modal com detalhes)
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), title, true);
        dialog.setUndecorated(true);
        dialog.setBackground(new Color(0, 0, 0, 0));

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(UIConstants.BG_CARD);
        mainPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(accentColor, 2),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)));

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        JLabel headTitle = new JLabel(title);
        headTitle.setFont(new Font(UIConstants.FONT_FAMILY, Font.BOLD, 22));
        headTitle.setForeground(accentColor);

        JButton closeBtn = new JButton("FECHAR");
        closeBtn.setForeground(UIConstants.TEXT_SECONDARY);
        closeBtn.setContentAreaFilled(false);
        closeBtn.setBorderPainted(false);
        closeBtn.setFocusPainted(false);
        closeBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        closeBtn.addActionListener(e -> dialog.dispose());

        header.add(headTitle, BorderLayout.WEST);
        header.add(closeBtn, BorderLayout.EAST);

        // Conteúdo
        JTextArea detailsArea = new JTextArea(fullDetails);
        detailsArea.setFont(new Font(UIConstants.FONT_MONO, Font.PLAIN, 14));
        detailsArea.setForeground(UIConstants.TEXT_PRIMARY);
        detailsArea.setBackground(UIConstants.BG_OUTPUT);
        detailsArea.setEditable(false);
        detailsArea.setLineWrap(true);
        detailsArea.setWrapStyleWord(true);
        detailsArea.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JScrollPane scroll = new JScrollPane(detailsArea);
        scroll.setBorder(null);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.getVerticalScrollBar().setUI(new CustomScrollBarUI());

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(scroll, BorderLayout.CENTER);

        dialog.setContentPane(mainPanel);
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Desenha estilo "Pasta Suspensa"

        if (isHovered) {
            g2.translate(0, -2); // Lift effect
            g2.setColor(UIConstants.BG_BUTTON.brighter());
        } else {
            g2.setColor(UIConstants.BG_CARD);
        }

        // Shape da pasta
        g2.fillRoundRect(0, 5, getWidth(), getHeight() - 5, 10, 10);

        // Aba superior da pasta (visual only)
        g2.setColor(accentColor);
        g2.fillRect(0, 5, 4, getHeight() - 5);

        g2.dispose();
    }
}
