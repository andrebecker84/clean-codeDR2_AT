package br.com.logistica.ui.config;

import java.awt.*;

/**
 * Constantes de UI para o Sistema de Logística.
 * 
 * <p>
 * Esta classe centraliza todas as constantes visuais do sistema,
 * incluindo cores, dimensões, espaçamentos e fontes, seguindo um
 * design moderno inspirado em temas dark/cyberpunk.
 * </p>
 * 
 * @author Sistema de Logística
 * @version 1.0.0
 * @since 1.0.0
 */
public final class UIConstants {

    private UIConstants() {
        throw new UnsupportedOperationException("Classe de constantes não pode ser instanciada");
    }

    // Dimensões
    /** Largura padrão da janela principal. */
    public static final int WINDOW_WIDTH = 1200;
    /** Altura padrão da janela principal. */
    public static final int WINDOW_HEIGHT = 800;
    /** Largura da barra lateral. */
    public static final int SIDEBAR_WIDTH = 300; // Sidebar mais larga
    /** Largura padrão dos botões. */
    public static final int BUTTON_WIDTH = 220;
    /** Altura padrão dos botões. */
    public static final int BUTTON_HEIGHT = 50; // Botões mais altos
    /** Raio de arredondamento de bordas. */
    public static final int BORDER_RADIUS = 20; // Mais arredondado
    /** Altura padrão dos campos de entrada. */
    public static final int INPUT_HEIGHT = 45;

    // Espaçamento
    /** Padding grande para espaçamento generoso. */
    public static final int PADDING_LARGE = 24; // Mais respiro
    /** Padding médio para espaçamento padrão. */
    public static final int PADDING_MEDIUM = 16;
    /** Padding pequeno para espaçamento compacto. */
    public static final int PADDING_SMALL = 8;
    /** Padding mínimo para espaçamento muito compacto. */
    public static final int PADDING_TINY = 4;
    /** Gap pequeno entre elementos. */
    public static final int GAP_SMALL = 10;

    // Cores de Fundo - Paleta Dark Modern (Cyberpunk/Dracula inspired)
    /** Cor de fundo principal escura. */
    public static final Color BG_DARK = new Color(18, 18, 24); // Fundo principal mais profundo
    /** Cor de fundo para cards e painéis. */
    public static final Color BG_CARD = new Color(30, 30, 40); // Cards levemente mais claros
    /** Cor de fundo para botões. */
    public static final Color BG_BUTTON = new Color(50, 45, 70);
    /** Cor de fundo para áreas de output/console. */
    public static final Color BG_OUTPUT = new Color(25, 25, 35); // Console/Output
    /** Cor de borda padrão. */
    public static final Color BG_BORDER = new Color(60, 60, 80);
    /** Cor de fundo para trilhas de scroll. */
    public static final Color BG_TRACK = new Color(40, 40, 50);
    /** Cor do thumb da scrollbar. */
    public static final Color SB_THUMB = new Color(80, 80, 100);
    /** Cor do thumb da scrollbar em hover. */
    public static final Color SB_THUMB_HOVER = new Color(100, 100, 120);

    // Cores de Texto
    /** Cor primária de texto (alta legibilidade). */
    public static final Color TEXT_PRIMARY = new Color(240, 240, 245);
    /** Cor secundária de texto (legibilidade média). */
    public static final Color TEXT_SECONDARY = new Color(160, 160, 175);
    /** Cor de texto para hints e placeholders. */
    public static final Color TEXT_HINT = new Color(100, 100, 115);

    // Cores de Destaque (Gradients base)
    /** Cor de destaque primária (roxo neon). */
    public static final Color ACCENT_PRIMARY = new Color(138, 75, 255); // Roxo neon
    /** Cor de destaque secundária (azul claro). */
    public static final Color ACCENT_SECONDARY = new Color(100, 200, 255); // Azul claro
    /** Cor de sucesso (verde menta). */
    public static final Color ACCENT_SUCCESS = new Color(50, 220, 150); // Verde menta
    /** Cor de aviso (laranja). */
    public static final Color ACCENT_WARNING = new Color(255, 180, 80); // Laranja
    /** Cor de erro (vermelho suave). */
    public static final Color ACCENT_ERROR = new Color(255, 80, 80); // Vermelho suave
    /** Cor de informação (azul info). */
    public static final Color ACCENT_INFO = new Color(60, 160, 255); // Azul info

    // Fontes
    /** Família de fonte padrão do sistema. */
    public static final String FONT_FAMILY = "Segoe UI"; // Fonte moderna padrão Windows
    /** Família de fonte monoespaçada. */
    public static final String FONT_MONO = "Consolas";
    /** Tamanho de fonte para títulos. */
    public static final int FONT_SIZE_TITLE = 24;
    /** Tamanho de fonte para subtítulos. */
    public static final int FONT_SIZE_SUBTITLE = 14;
    /** Tamanho de fonte grande. */
    public static final int FONT_SIZE_LARGE = 16;
    /** Tamanho de fonte médio. */
    public static final int FONT_SIZE_MEDIUM = 14;
    /** Tamanho de fonte pequeno. */
    public static final int FONT_SIZE_SMALL = 12;
    // Sidebar
    /** Cor de fundo da barra lateral. */
    public static final Color BG_SIDEBAR = new Color(25, 25, 30);

    // Arrays de Dados
    /** Lista de siglas dos estados brasileiros. */
    public static final String[] ESTADOS_BRASIL = {
            "AC", "AL", "AP", "AM", "BA", "CE", "DF", "ES", "GO", "MA", "MT", "MS", "MG", "PA",
            "PB", "PR", "PE", "PI", "RJ", "RN", "RS", "RO", "RR", "SC", "SP", "SE", "TO"
    };
}