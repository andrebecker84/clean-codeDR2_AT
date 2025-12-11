package br.com.logistica.ui.components;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;

public class Icons {

    // Paths SVG Oficiais fornecidos pelo usuário
    // GitHub: ViewBox 0 0 640 640
    private static final String SVG_GITHUB = "M237.9 461.4C237.9 463.4 235.6 465 232.7 465C229.4 465.3 227.1 463.7 227.1 461.4C227.1 459.4 229.4 457.8 232.3 457.8C235.3 457.5 237.9 459.1 237.9 461.4zM206.8 456.9C206.1 458.9 208.1 461.2 211.1 461.8C213.7 462.8 216.7 461.8 217.3 459.8C217.9 457.8 216 455.5 213 454.6C210.4 453.9 207.5 454.9 206.8 456.9zM251 455.2C248.1 455.9 246.1 457.8 246.4 460.1C246.7 462.1 249.3 463.4 252.3 462.7C255.2 462 257.2 460.1 256.9 458.1C256.6 456.2 253.9 454.9 251 455.2zM316.8 72C178.1 72 72 177.3 72 316C72 426.9 141.8 521.8 241.5 555.2C254.3 557.5 258.8 549.6 258.8 543.1C258.8 536.9 258.5 502.7 258.5 481.7C258.5 481.7 188.5 496.7 173.8 451.9C173.8 451.9 162.4 422.8 146 415.3C146 415.3 123.1 399.6 147.6 399.9C147.6 399.9 172.5 401.9 186.2 425.7C208.1 464.3 244.8 453.2 259.1 446.6C261.4 430.6 267.9 419.5 275.1 412.9C219.2 406.7 162.8 398.6 162.8 302.4C162.8 274.9 170.4 261.1 186.4 243.5C183.8 237 175.3 210.2 189 175.6C209.9 169.1 258 202.6 258 202.6C278 197 299.5 194.1 320.8 194.1C342.1 194.1 363.6 197 383.6 202.6C383.6 202.6 431.7 169 452.6 175.6C466.3 210.3 457.8 237 455.2 243.5C471.2 261.2 481 275 481 302.4C481 398.9 422.1 406.6 366.2 412.9C375.4 420.8 383.2 435.8 383.2 459.3C383.2 493 382.9 534.7 382.9 542.9C382.9 549.4 387.5 557.3 400.2 555C500.2 521.8 568 426.9 568 316C568 177.3 455.5 72 316.8 72zM169.2 416.9C167.9 417.9 168.2 420.2 169.9 422.1C171.5 423.7 173.8 424.4 175.1 423.1C176.4 422.1 176.1 419.8 174.4 417.9C172.8 416.3 170.5 415.6 169.2 416.9zM158.4 408.8C157.7 410.1 158.7 411.7 160.7 412.7C162.3 413.7 164.3 413.4 165 412C165.7 410.7 164.7 409.1 162.7 408.1C160.7 407.5 159.1 407.8 158.4 408.8zM190.8 444.4C189.2 445.7 189.8 448.7 192.1 450.6C194.4 452.9 197.3 453.2 198.6 451.6C199.9 450.3 199.3 447.3 197.3 445.4C195.1 443.1 192.1 442.8 190.8 444.4zM179.4 429.7C177.8 430.7 177.8 433.3 179.4 435.6C181 437.9 183.7 438.9 185 437.9C186.6 436.6 186.6 434 185 431.7C183.6 429.4 181 428.4 179.4 429.7z";

    // LinkedIn: ViewBox 0 0 640 640
    private static final String SVG_LINKEDIN = "M160 96C124.7 96 96 124.7 96 160L96 480C96 515.3 124.7 544 160 544L480 544C515.3 544 544 515.3 544 480L544 160C544 124.7 515.3 96 480 96L160 96zM165 266.2L231.5 266.2L231.5 480L165 480L165 266.2zM236.7 198.5C236.7 219.8 219.5 237 198.2 237C176.9 237 159.7 219.8 159.7 198.5C159.7 177.2 176.9 160 198.2 160C219.5 160 236.7 177.2 236.7 198.5zM413.9 480L413.9 376C413.9 351.2 413.4 319.3 379.4 319.3C344.8 319.3 339.5 346.3 339.5 374.2L339.5 480L273.1 480L273.1 266.2L336.8 266.2L336.8 295.4L337.7 295.4C346.6 278.6 368.3 260.9 400.6 260.9C467.8 260.9 480.3 305.2 480.3 362.8L480.3 480L413.9 480z";

    public static Icon getIcon(String name, int size, Color color) {
        return new VectorIcon(name, size, color);
    }

    private static class VectorIcon implements Icon {
        private final String name;
        private final int size;
        private final Color color;

        public VectorIcon(String name, int size, Color color) {
            this.name = name;
            this.size = size;
            this.color = color;
        }

        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.translate(x, y);
            g2.setColor(color);

            switch (name) {
                // SVGs com paths oficiais
                case "GITHUB":
                    drawSvgPath(g2, SVG_GITHUB, 640, 640);
                    break;
                case "LINKEDIN":
                    drawSvgPath(g2, SVG_LINKEDIN, 640, 640);
                    break;

                // Ícones geométricos (base 24x24)
                default:
                    double baseScale = size / 24.0;
                    g2.scale(baseScale, baseScale);
                    switch (name) {
                        case "TRUCK": drawTruck(g2); break;
                        case "USER": drawUser(g2); break;
                        case "SEARCH": drawSearch(g2); break;
                        case "MAP": drawMap(g2); break;
                        case "TAG": drawTag(g2); break;
                        case "BOX": drawBox(g2); break;
                        case "CALCULATOR": drawCalculator(g2); break;
                        case "DOC": drawDoc(g2); break;
                        case "TRASH": drawTrash(g2); break;
                        case "CHECK": drawCheck(g2); break;
                        case "CROSS": drawCross(g2); break;
                        case "ARROW_DOWN": drawArrowDown(g2); break;
                        case "WINDOW_CLOSE": drawWindowClose(g2); break;
                        case "WINDOW_MAXIMIZE": drawWindowMaximize(g2); break;
                        case "WINDOW_RESTORE": drawWindowRestore(g2); break;
                        case "WINDOW_MINIMIZE": drawWindowMinimize(g2); break;
                        case "DASHBOARD": drawDashboard(g2); break;
                        case "FOLDER": drawFolder(g2); break;
                        case "SETTINGS": drawSettings(g2); break;
                        case "HELP": drawHelp(g2); break;
                        case "HOME": drawHome(g2); break;
                    }
                    break;
            }

            g2.dispose();
        }

        private void drawSvgPath(Graphics2D g, String svgData, int viewW, int viewH) {
            double scaleX = (double) size / viewW;
            double scaleY = (double) size / viewH;
            double scale = Math.min(scaleX, scaleY);

            double tx = (size - (viewW * scale)) / 2;
            double ty = (size - (viewH * scale)) / 2;

            g.translate(tx, ty);
            g.scale(scale, scale);

            Shape shape = SVGParser.parsePath(svgData);
            g.fill(shape);
        }

        // Ícones geométricos simples (24x24 base)
        private void drawTruck(Graphics2D g) {
            g.fillRect(2, 6, 12, 10);
            g.fillRect(14, 10, 6, 6);
            g.fillPolygon(new int[]{14, 20, 14}, new int[]{6, 10, 10}, 3);
            g.fillOval(4, 14, 4, 4);
            g.fillOval(14, 14, 4, 4);
        }

        private void drawUser(Graphics2D g) {
            g.fillOval(8, 4, 8, 8);
            g.fillArc(4, 12, 16, 12, 0, 180);
        }

        private void drawSearch(Graphics2D g) {
            g.setStroke(new BasicStroke(2f));
            g.drawOval(4, 4, 10, 10);
            g.drawLine(12, 12, 18, 18);
        }

        private void drawMap(Graphics2D g) {
            g.setStroke(new BasicStroke(1.5f));
            g.drawRect(5, 4, 14, 16);
            g.fillOval(10, 10, 4, 4);
        }

        private void drawTag(Graphics2D g) {
            Path2D p = new Path2D.Double();
            p.moveTo(20, 12);
            p.lineTo(12, 20);
            p.lineTo(4, 12);
            p.lineTo(4, 4);
            p.lineTo(12, 4);
            p.closePath();
            g.fill(p);
        }

        private void drawBox(Graphics2D g) {
            g.fillRect(4, 8, 16, 12);
            g.setStroke(new BasicStroke(2f));
            g.drawLine(4, 8, 12, 14);
            g.drawLine(20, 8, 12, 14);
            g.drawLine(12, 14, 12, 20);
        }

        private void drawCalculator(Graphics2D g) {
            g.fillRect(5, 3, 14, 18);
            Color old = g.getColor();
            g.setColor(new Color(255, 255, 255, 100));
            g.fillRect(7, 5, 10, 4);
            g.setColor(old);
        }

        private void drawDoc(Graphics2D g) {
            Path2D p = new Path2D.Double();
            p.moveTo(6, 2);
            p.lineTo(14, 2);
            p.lineTo(18, 6);
            p.lineTo(18, 20);
            p.lineTo(6, 20);
            p.closePath();
            g.fill(p);
        }

        private void drawTrash(Graphics2D g) {
            g.fillRect(6, 6, 12, 14);
            g.fillRect(4, 4, 16, 2);
            g.fillRect(10, 2, 4, 2);
        }

        private void drawCheck(Graphics2D g) {
            g.setStroke(new BasicStroke(3f));
            g.drawLine(4, 12, 9, 17);
            g.drawLine(9, 17, 20, 6);
        }

        private void drawCross(Graphics2D g) {
            g.setStroke(new BasicStroke(3f));
            g.drawLine(6, 6, 18, 18);
            g.drawLine(18, 6, 6, 18);
        }

        private void drawArrowDown(Graphics2D g) {
            // Seta para baixo (triângulo)
            int[] xPoints = {6, 18, 12};
            int[] yPoints = {8, 8, 16};
            g.fillPolygon(xPoints, yPoints, 3);
        }

        private void drawWindowClose(Graphics2D g) {
            g.setStroke(new BasicStroke(2f));
            g.drawLine(8, 8, 16, 16);
            g.drawLine(16, 8, 8, 16);
        }

        private void drawWindowMaximize(Graphics2D g) {
            g.setStroke(new BasicStroke(2f));
            g.drawRect(8, 8, 8, 8);
        }

        private void drawWindowRestore(Graphics2D g) {
            g.setStroke(new BasicStroke(1.5f));
            g.drawRect(10, 8, 6, 6);
            g.drawRect(8, 10, 6, 6);
        }

        private void drawWindowMinimize(Graphics2D g) {
            g.setStroke(new BasicStroke(2f));
            g.drawLine(8, 16, 16, 16);
        }

        private void drawDashboard(Graphics2D g) {
            g.fillRect(4, 4, 7, 7);
            g.fillRect(13, 4, 7, 7);
            g.fillRect(4, 13, 7, 7);
            g.fillRect(13, 13, 7, 7);
        }

        private void drawFolder(Graphics2D g) {
            GeneralPath p = new GeneralPath();
            p.moveTo(2, 4);
            p.lineTo(8, 4);
            p.lineTo(10, 6);
            p.lineTo(18, 6);
            p.lineTo(18, 16);  
            p.lineTo(2, 16);  
            p.closePath();
            g.fill(p);
        }

        private void drawSettings(Graphics2D g) {
            g.fillOval(5, 5, 14, 14);
            g.setColor(new Color(0, 0, 0, 0));
            g.fillOval(9, 9, 6, 6);
        }

        private void drawHelp(Graphics2D g) {
            g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
            g.drawString("?", 7, 18);
        }

        private void drawHome(Graphics2D g) {
            Path2D p = new Path2D.Double();
            p.moveTo(12, 4);
            p.lineTo(4, 10);
            p.lineTo(4, 20);
            p.lineTo(20, 20);
            p.lineTo(20, 10);
            p.closePath();
            g.fill(p);
        }

        @Override
        public int getIconWidth() {
            return size;
        }

        @Override
        public int getIconHeight() {
            return size;
        }
    }

    // Parser SVG para interpretar paths do FontAwesome
    static class SVGParser {
        public static Path2D parsePath(String d) {
            Path2D path = new Path2D.Double();
            if (d == null || d.isEmpty()) return path;

            String s = d.replaceAll("([a-zA-Z])", " $1 ").replaceAll("-", " -").replace(",", " ");
            String[] tokens = s.trim().split("\\s+");

            int i = 0;
            double cx = 0, cy = 0; // Current point
            double sx = 0, sy = 0; // Subpath start
            double c1x = 0, c1y = 0; // Last control point
            char lastCmd = ' ';

            while (i < tokens.length) {
                String token = tokens[i];
                if (token.isEmpty()) {
                    i++;
                    continue;
                }

                char cmd = token.charAt(0);
                if (Character.isLetter(cmd)) {
                    i++;
                    lastCmd = cmd;
                } else {
                    if (Character.toLowerCase(lastCmd) == 'm')
                        cmd = (lastCmd == 'm') ? 'l' : 'L';
                    else
                        cmd = lastCmd;
                }

                switch (cmd) {
                    case 'M':
                        cx = Double.parseDouble(tokens[i++]);
                        cy = Double.parseDouble(tokens[i++]);
                        path.moveTo(cx, cy);
                        sx = cx;
                        sy = cy;
                        c1x = cx;
                        c1y = cy;
                        break;
                    case 'm':
                        cx += Double.parseDouble(tokens[i++]);
                        cy += Double.parseDouble(tokens[i++]);
                        path.moveTo(cx, cy);
                        sx = cx;
                        sy = cy;
                        c1x = cx;
                        c1y = cy;
                        break;
                    case 'L':
                        cx = Double.parseDouble(tokens[i++]);
                        cy = Double.parseDouble(tokens[i++]);
                        path.lineTo(cx, cy);
                        c1x = cx;
                        c1y = cy;
                        break;
                    case 'l':
                        cx += Double.parseDouble(tokens[i++]);
                        cy += Double.parseDouble(tokens[i++]);
                        path.lineTo(cx, cy);
                        c1x = cx;
                        c1y = cy;
                        break;
                    case 'H':
                        cx = Double.parseDouble(tokens[i++]);
                        path.lineTo(cx, cy);
                        c1x = cx;
                        c1y = cy;
                        break;
                    case 'h':
                        cx += Double.parseDouble(tokens[i++]);
                        path.lineTo(cx, cy);
                        c1x = cx;
                        c1y = cy;
                        break;
                    case 'V':
                        cy = Double.parseDouble(tokens[i++]);
                        path.lineTo(cx, cy);
                        c1x = cx;
                        c1y = cy;
                        break;
                    case 'v':
                        cy += Double.parseDouble(tokens[i++]);
                        path.lineTo(cx, cy);
                        c1x = cx;
                        c1y = cy;
                        break;
                    case 'C':
                        double x1 = Double.parseDouble(tokens[i++]);
                        double y1 = Double.parseDouble(tokens[i++]);
                        double x2 = Double.parseDouble(tokens[i++]);
                        double y2 = Double.parseDouble(tokens[i++]);
                        cx = Double.parseDouble(tokens[i++]);
                        cy = Double.parseDouble(tokens[i++]);
                        path.curveTo(x1, y1, x2, y2, cx, cy);
                        c1x = x2;
                        c1y = y2;
                        break;
                    case 'c':
                        x1 = cx + Double.parseDouble(tokens[i++]);
                        y1 = cy + Double.parseDouble(tokens[i++]);
                        x2 = cx + Double.parseDouble(tokens[i++]);
                        y2 = cy + Double.parseDouble(tokens[i++]);
                        cx += Double.parseDouble(tokens[i++]);
                        cy += Double.parseDouble(tokens[i++]);
                        path.curveTo(x1, y1, x2, y2, cx, cy);
                        c1x = x2;
                        c1y = y2;
                        break;
                    case 'S':
                        double cx1 = 2 * cx - c1x;
                        double cy1 = 2 * cy - c1y;
                        x2 = Double.parseDouble(tokens[i++]);
                        y2 = Double.parseDouble(tokens[i++]);
                        cx = Double.parseDouble(tokens[i++]);
                        cy = Double.parseDouble(tokens[i++]);
                        path.curveTo(cx1, cy1, x2, y2, cx, cy);
                        c1x = x2;
                        c1y = y2;
                        break;
                    case 's':
                        cx1 = 2 * cx - c1x;
                        cy1 = 2 * cy - c1y;
                        x2 = cx + Double.parseDouble(tokens[i++]);
                        y2 = cy + Double.parseDouble(tokens[i++]);
                        cx += Double.parseDouble(tokens[i++]);
                        cy += Double.parseDouble(tokens[i++]);
                        path.curveTo(cx1, cy1, x2, y2, cx, cy);
                        c1x = x2;
                        c1y = y2;
                        break;
                    case 'Z':
                    case 'z':
                        path.closePath();
                        cx = sx;
                        cy = sy;
                        c1x = cx;
                        c1y = cy;
                        break;
                }
            }
            return path;
        }
    }
}
