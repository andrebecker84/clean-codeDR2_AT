package br.com.logistica.ui.components;

import br.com.logistica.ui.config.UIConstants;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

public class ModernTextField extends JTextField {

    private final String placeholder;
    private boolean isFocused = false;
    private final Icon icon;

    public ModernTextField(String placeholder, String iconName) {
        this.placeholder = placeholder;
        this.icon = iconName != null ? Icons.getIcon(iconName, 16, UIConstants.TEXT_SECONDARY) : null;

        setFont(new Font(UIConstants.FONT_FAMILY, Font.PLAIN, UIConstants.FONT_SIZE_MEDIUM));
        setForeground(UIConstants.TEXT_PRIMARY);
        setBackground(UIConstants.BG_OUTPUT);
        setCaretColor(UIConstants.ACCENT_PRIMARY);

        // Padding para texto não bater na borda ou no ícone
        int leftPadding = icon != null ? 35 : UIConstants.PADDING_MEDIUM;
        setBorder(new EmptyBorder(0, leftPadding, 0, UIConstants.PADDING_MEDIUM));

        setPreferredSize(new Dimension(200, UIConstants.INPUT_HEIGHT));
        setOpaque(false); // Para desenharmos o background manualmente

        addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                isFocused = true;
                repaint();
            }

            @Override
            public void focusLost(FocusEvent e) {
                isFocused = false;
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Fundo
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, UIConstants.BORDER_RADIUS, UIConstants.BORDER_RADIUS);

        // Borda
        if (isFocused) {
            // Borda com foco
            g2.setColor(UIConstants.ACCENT_PRIMARY);
            g2.setStroke(new BasicStroke(1f)); // Padronizado para 1f
        } else {
            g2.setColor(UIConstants.BG_BORDER);
            g2.setStroke(new BasicStroke(1f)); // Padronizado para 1f
        }
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, UIConstants.BORDER_RADIUS, UIConstants.BORDER_RADIUS);

        // Icone
        if (icon != null) {
            icon.paintIcon(this, g2, 10, (getHeight() - icon.getIconHeight()) / 2);
        }

        // Placeholder
        if (getText().isEmpty() && !isFocused) {
            g2.setColor(UIConstants.TEXT_HINT);
            g2.setFont(getFont());
            int padding = icon != null ? 35 : UIConstants.PADDING_MEDIUM;
            FontMetrics fm = g2.getFontMetrics();
            int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
            g2.drawString(placeholder, padding, y);
        }

        super.paintComponent(g);
        g2.dispose();
    }
}
