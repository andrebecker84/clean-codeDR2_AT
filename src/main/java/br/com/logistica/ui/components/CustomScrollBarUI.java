package br.com.logistica.ui.components;

import br.com.logistica.ui.config.UIConstants;

import javax.swing.*;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class CustomScrollBarUI extends BasicScrollBarUI {

    private static final int THUMB_SIZE = 8;
    private static final int THUMB_MARGIN = 2;
    private static final int THUMB_RADIUS = 6;

    private boolean isHovering = false;
    private float thumbAlpha = 0.5f;

    @Override
    protected void installListeners() {
        super.installListeners();
        scrollbar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                isHovering = true;
                scrollbar.repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                isHovering = false;
                scrollbar.repaint();
            }
        });
    }

    @Override
    protected void configureScrollBarColors() {
        this.thumbColor = UIConstants.SB_THUMB;
        this.trackColor = UIConstants.BG_TRACK;
    }

    @Override
    protected JButton createDecreaseButton(int orientation) {
        return createZeroButton();
    }

    @Override
    protected JButton createIncreaseButton(int orientation) {
        return createZeroButton();
    }

    private JButton createZeroButton() {
        JButton btn = new JButton();
        btn.setPreferredSize(new Dimension(0, 0));
        btn.setMinimumSize(new Dimension(0, 0));
        btn.setMaximumSize(new Dimension(0, 0));
        return btn;
    }

    @Override
    protected void paintThumb(Graphics g, JComponent c, Rectangle thumbBounds) {
        if (thumbBounds.isEmpty() || !scrollbar.isEnabled()) {
            return;
        }

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

        // Determinar cor e alpha baseado no estado
        Color thumbColor;
        if (isDragging) {
            thumbColor = UIConstants.ACCENT_PRIMARY;
            thumbAlpha = 1.0f;
        } else if (isThumbRollover() || isHovering) {
            thumbColor = UIConstants.SB_THUMB_HOVER;
            thumbAlpha = 0.8f;
        } else {
            thumbColor = UIConstants.SB_THUMB;
            thumbAlpha = 0.5f;
        }

        // Aplicar transparência
        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, thumbAlpha));

        // Desenhar thumb com bordas arredondadas
        int x = thumbBounds.x + THUMB_MARGIN;
        int y = thumbBounds.y + THUMB_MARGIN;
        int width = thumbBounds.width - (THUMB_MARGIN * 2);
        int height = thumbBounds.height - (THUMB_MARGIN * 2);

        // Sombra sutil
        if (isDragging || isThumbRollover()) {
            g2.setColor(new Color(0, 0, 0, 30));
            g2.fillRoundRect(x + 1, y + 1, width, height, THUMB_RADIUS, THUMB_RADIUS);
        }

        // Thumb principal
        g2.setColor(thumbColor);
        g2.fillRoundRect(x, y, width, height, THUMB_RADIUS, THUMB_RADIUS);

        g2.dispose();
    }

    @Override
    protected void paintTrack(Graphics g, JComponent c, Rectangle trackBounds) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Track transparente/invisível para design minimalista
        g2.setColor(UIConstants.BG_TRACK);
        g2.fillRect(trackBounds.x, trackBounds.y, trackBounds.width, trackBounds.height);

        g2.dispose();
    }

    @Override
    public Dimension getPreferredSize(JComponent c) {
        // Scrollbar mais fina e moderna
        if (scrollbar.getOrientation() == JScrollBar.VERTICAL) {
            return new Dimension(THUMB_SIZE + (THUMB_MARGIN * 2), 0);
        } else {
            return new Dimension(0, THUMB_SIZE + (THUMB_MARGIN * 2));
        }
    }
}
