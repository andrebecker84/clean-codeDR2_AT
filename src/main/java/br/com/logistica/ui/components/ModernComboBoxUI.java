package br.com.logistica.ui.components;

import br.com.logistica.ui.config.UIConstants;

import javax.swing.*;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.plaf.basic.BasicComboPopup;
import javax.swing.plaf.basic.ComboPopup;
import java.awt.*;

public class ModernComboBoxUI extends BasicComboBoxUI {

    @Override
    protected JButton createArrowButton() {
        JButton btn = new JButton();
        // Mudança para ícone de seta para baixo
        btn.setIcon(Icons.getIcon("ARROW_DOWN", 12, UIConstants.ACCENT_PRIMARY));
        btn.setContentAreaFilled(false);
        btn.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 10)); // Margem direita para a seta não colar
        btn.setFocusPainted(false);
        // Interação visual simples - poderia rotacionar com timer, mas vamos mudar cor
        // no press
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent e) {
                btn.setIcon(Icons.getIcon("ARROW_DOWN", 12, UIConstants.ACCENT_SECONDARY));
            }

            public void mouseReleased(java.awt.event.MouseEvent e) {
                btn.setIcon(Icons.getIcon("ARROW_DOWN", 12, UIConstants.ACCENT_PRIMARY));
            }
        });
        return btn;
    }

    @Override
    public void paintCurrentValueBackground(Graphics g, Rectangle bounds, boolean hasFocus) {
        // Não desenha o fundo padrão do renderer, pois o paintComponent do pai fará
        // isso
    }

    @Override
    protected ComboPopup createPopup() {
        BasicComboPopup popup = new BasicComboPopup(comboBox) {
            @Override
            protected JScrollPane createScroller() {
                JScrollPane scroller = super.createScroller();
                scroller.getVerticalScrollBar().setUI(new CustomScrollBarUI());
                scroller.setBorder(null);
                return scroller;
            }
        };
        popup.setBorder(BorderFactory.createLineBorder(UIConstants.BG_BORDER));
        return popup;
    }

    // Sobrescrevendo paint para desenhar fundo arredondado no componente em si
    @Override
    public void paint(Graphics g, JComponent c) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Fundo Arredondado
        g2.setColor(UIConstants.BG_OUTPUT);
        g2.fillRoundRect(0, 0, c.getWidth() - 1, c.getHeight() - 1, UIConstants.BORDER_RADIUS,
                UIConstants.BORDER_RADIUS);

        // Borda Arredondada
        g2.setColor(UIConstants.BG_BORDER);
        if (c.isFocusOwner()) { // Simplificado pois JComboBox é composto
            g2.setColor(UIConstants.ACCENT_PRIMARY);
            g2.setStroke(new BasicStroke(1f)); // Padronizado para 1f
        } else {
            g2.setStroke(new BasicStroke(1f)); // Padronizado para 1f
        }
        g2.drawRoundRect(0, 0, c.getWidth() - 1, c.getHeight() - 1, UIConstants.BORDER_RADIUS,
                UIConstants.BORDER_RADIUS);

        g2.dispose();

        super.paint(g, c);
    }

    public static JComboBox<String> createModernComboBox(String[] items) {
        JComboBox<String> combo = new JComboBox<>(items);
        combo.setUI(new ModernComboBoxUI());

        combo.setBackground(UIConstants.BG_OUTPUT);
        combo.setForeground(UIConstants.TEXT_PRIMARY);
        combo.setFont(new Font(UIConstants.FONT_FAMILY, Font.PLAIN, UIConstants.FONT_SIZE_MEDIUM));
        // Removido setOpaque(false) para evitar sobreposição

        // Padding interno ajustado
        combo.setBorder(BorderFactory.createEmptyBorder(2, 10, 2, 10));
        combo.setPreferredSize(new Dimension(200, UIConstants.INPUT_HEIGHT));
        combo.setMaximumSize(new Dimension(Integer.MAX_VALUE, UIConstants.INPUT_HEIGHT));

        // Custom Renderer para o Popup Menu e item selecionado
        combo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);

                // Garantir que o texto seja sempre visível
                setFont(new Font(UIConstants.FONT_FAMILY, Font.PLAIN, UIConstants.FONT_SIZE_MEDIUM));

                if (isSelected) {
                    setBackground(UIConstants.BG_OUTPUT); // Fundo CONSTANTE
                    setForeground(UIConstants.ACCENT_PRIMARY); // Apenas fonte muda de cor
                } else {
                    setBackground(UIConstants.BG_OUTPUT);
                    setForeground(UIConstants.TEXT_PRIMARY);
                }

                setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
                setOpaque(true); // Importante para renderizar o fundo

                return this;
            }
        });

        return combo;
    }
}
