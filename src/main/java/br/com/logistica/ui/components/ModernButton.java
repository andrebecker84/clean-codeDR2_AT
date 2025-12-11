package br.com.logistica.ui.components;

import br.com.logistica.ui.config.UIConstants;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

/**
 * Botão moderno com efeitos visuais e gradientes.
 * 
 * <p>
 * Este componente oferece um botão estilizado com:
 * </p>
 * <ul>
 * <li>Bordas arredondadas</li>
 * <li>Efeitos de hover e press</li>
 * <li>Gradientes de cor</li>
 * <li>Suporte a ícones</li>
 * </ul>
 * 
 * @author Sistema de Logística
 * @version 1.0.0
 * @since 1.0.0
 */
public class ModernButton extends JButton {

    private final Color primaryColor;
    private Color currentColor;
    private boolean isHovered = false;
    private Icon icon;

    /**
     * Construtor do botão moderno.
     * 
     * @param text     o texto a ser exibido no botão
     * @param iconName o nome do ícone a ser exibido (pode ser null)
     * @param color    a cor primária do botão
     * @param action   a ação a ser executada ao clicar (pode ser null)
     */
    public ModernButton(String text, String iconName, Color color, Runnable action) {
        super(text);
        this.primaryColor = color;
        this.currentColor = color;

        setFont(new Font(UIConstants.FONT_FAMILY, Font.BOLD, UIConstants.FONT_SIZE_MEDIUM));
        setForeground(Color.WHITE);
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));

        if (iconName != null) {
            this.icon = Icons.getIcon(iconName, 18, Color.WHITE);
            setIcon(this.icon);
            setIconTextGap(UIConstants.GAP_SMALL);
        }

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                isHovered = true;
                currentColor = primaryColor.brighter();
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                isHovered = false;
                currentColor = primaryColor;
                repaint();
            }

            @Override
            public void mousePressed(MouseEvent e) {
                currentColor = primaryColor.darker();
                repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                if (isHovered)
                    currentColor = primaryColor.brighter();
                else
                    currentColor = primaryColor;
                repaint();
            }
        });

        if (action != null) {
            addActionListener(e -> action.run());
        }

        // Bordas arredondadas e tamanho fixo preferencial
        setPreferredSize(new Dimension(UIConstants.BUTTON_WIDTH, UIConstants.BUTTON_HEIGHT));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

        // Sombra difusa para profundidade (sempre visível)
        int shadowSize = 4;
        for (int i = shadowSize; i > 0; i--) {
            float alpha = (float) (0.08 * (shadowSize - i) / shadowSize);
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha));
            g2.setColor(Color.BLACK);
            g2.fillRoundRect(
                i,
                i + 1,
                getWidth() - i * 2,
                getHeight() - i * 2 + 1,
                UIConstants.BORDER_RADIUS,
                UIConstants.BORDER_RADIUS);
        }

        // Resetar composite
        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1.0f));

        // Sombreamento adicional no hover
        if (isHovered) {
            g2.setColor(new Color(0, 0, 0, 30));
            g2.fillRoundRect(1, 2, getWidth() - 2, getHeight() - 2, UIConstants.BORDER_RADIUS,
                    UIConstants.BORDER_RADIUS);
        }

        // Fundo com Gradiente Sutil
        GradientPaint gp = new GradientPaint(0, 0, currentColor, 0, getHeight(), currentColor.darker());
        g2.setPaint(gp);

        g2.fillRoundRect(0, 0, getWidth(), getHeight(), UIConstants.BORDER_RADIUS, UIConstants.BORDER_RADIUS);

        // Borda sutil ao redor do botão
        g2.setColor(currentColor.brighter());
        g2.setStroke(new BasicStroke(1.0f));
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1,
                        UIConstants.BORDER_RADIUS, UIConstants.BORDER_RADIUS);

        super.paintComponent(g);
        g2.dispose();
    }
}
