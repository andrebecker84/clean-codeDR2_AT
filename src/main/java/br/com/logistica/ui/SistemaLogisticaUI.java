package br.com.logistica.ui;

import br.com.logistica.domain.Entrega;
import br.com.logistica.exception.DadosInvalidosException;
import br.com.logistica.factory.CalculadoraFreteFactory;
import br.com.logistica.service.EtiquetaService;
import br.com.logistica.strategy.CalculadoraFrete;
import br.com.logistica.ui.config.UIConstants;
import br.com.logistica.ui.components.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.ActionListener; // Adicionado
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class SistemaLogisticaUI extends JFrame {

    private final CalculadoraFreteFactory factory;

    // Campos
    private ModernTextField campoDestinatario;
    private ModernTextField campoCep;
    private ModernTextField campoLogradouro;
    private ModernTextField campoNumero;
    private ModernTextField campoBairro; // Adicionado
    private ModernTextField campoCidade; // Alterado para TextField para permitir edição livre
    private JComboBox<String> comboUf;
    private ModernTextField campoPeso;
    private JComboBox<String> comboTipoFrete;

    // Substituindo areaResultado por um container de cards
    private JPanel painelResultadosContainer;

    private JLabel labelValorFrete;
    private JLabel statusLabel;
    private JPanel statusPanelIndicator;

    public SistemaLogisticaUI() {
        setUndecorated(true); // Barra customizada requer isso
        this.factory = new CalculadoraFreteFactory();
        configurarJanela();
        configurarIcone();
        inicializarUI();
    }

    private void configurarIcone() {
        try {
            URL iconURL = getClass().getClassLoader().getResource("icon.png");
            if (iconURL != null) {
                ImageIcon icon = new ImageIcon(iconURL);
                setIconImage(icon.getImage());
            }
        } catch (Exception e) {
            System.err.println("Não foi possível carregar o ícone: " + e.getMessage());
        }
    }

    private void configurarJanela() {
        setTitle("Sistema de Logística - Clean Code");
        setSize(UIConstants.WINDOW_WIDTH, UIConstants.WINDOW_HEIGHT);
        setMinimumSize(new Dimension(900, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Remover decoração padrão
        setUndecorated(true);

        // Fundo completamente transparente
        setBackground(new Color(0, 0, 0, 0));

        // Criar painel principal com sombra sutil
        JPanel mainPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

                int shadowSize = 15; // Aumentado para efeito mais difuso
                int cornerRadius = 20;

                // Sombra difusa (área maior, intensidade menor)
                for (int i = shadowSize; i > 0; i--) {
                    float alpha = (float) (0.015 * (shadowSize - i) / shadowSize); // Alpha reduzido para difusão
                    g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha));
                    g2.setColor(Color.BLACK);
                    g2.fillRoundRect(
                            shadowSize - i,
                            shadowSize - i,
                            getWidth() - 2 * (shadowSize - i),
                            getHeight() - 2 * (shadowSize - i),
                            cornerRadius,
                            cornerRadius);
                }

                // Resetar composite
                g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1.0f));

                // Fundo principal
                g2.setColor(UIConstants.BG_DARK);
                g2.fillRoundRect(
                        shadowSize,
                        shadowSize,
                        getWidth() - 2 * shadowSize,
                        getHeight() - 2 * shadowSize,
                        cornerRadius,
                        cornerRadius);

                g2.dispose();
            }

            @Override
            protected void paintChildren(Graphics g) {
                super.paintChildren(g); // Desenha os filhos primeiro

                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int shadowSize = 15;
                int cornerRadius = 20;

                // Borda com mesma cor das internas - Desenhada POR CIMA dos filhos
                g2.setColor(UIConstants.BG_BORDER);
                g2.setStroke(new BasicStroke(1.0f));
                g2.drawRoundRect(
                        shadowSize,
                        shadowSize,
                        getWidth() - 2 * shadowSize - 1,
                        getHeight() - 2 * shadowSize - 1,
                        cornerRadius,
                        cornerRadius);

                g2.dispose();
            }
        };
        mainPanel.setOpaque(false);
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15)); // Aumentado para acomodar sombra difusa

        setContentPane(mainPanel);
    }

    // Método novo para UI
    private void inicializarUI() {
        // Topo: Barra de Menu Customizada (titlebar)
        add(criarBarraMenu(), BorderLayout.NORTH);

        // Esquerda: Sidebar vertical
        add(criarSidebarVertical(), BorderLayout.WEST);

        // Centro: Conteúdo Principal
        add(criarConteudoPrincipal(), BorderLayout.CENTER);

        // Rodapé: Status
        add(criarBarraStatus(), BorderLayout.SOUTH);
    }

    // Variáveis para drag da janela
    private int pX, pY;

    private JPanel criarBarraMenu() {
        JPanel menuBar = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Desenha fundo com cantos superiores arredondados
                g2.setColor(UIConstants.BG_DARK);
                g2.fillRoundRect(0, 0, getWidth(), getHeight() + 20, 20, 20);

                g2.dispose();
            }
        };
        menuBar.setOpaque(false);
        menuBar.setBackground(UIConstants.BG_DARK);

        // Padding reduzido nas laterais
        menuBar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(60, 64, 70)),
                new EmptyBorder(8, 10, 8, 10)));

        // Lógica de Arrastar Janela
        menuBar.addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent me) {
                pX = me.getX();
                pY = me.getY();
            }
        });
        menuBar.addMouseMotionListener(new MouseAdapter() {
            public void mouseDragged(MouseEvent me) {
                setLocation(getLocation().x + me.getX() - pX, getLocation().y + me.getY() - pY);
            }
        });

        // Logo / Título (esquerda)
        JPanel logoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        logoPanel.setOpaque(false);

        JLabel iconApp = new JLabel();
        try {
            java.net.URL iconURL = getClass().getClassLoader().getResource("icon.png");
            if (iconURL != null) {
                ImageIcon icon = new ImageIcon(iconURL);
                // Redimensionar para 24x24
                Image img = icon.getImage().getScaledInstance(24, 24, Image.SCALE_SMOOTH);
                iconApp.setIcon(new ImageIcon(img));
            } else {
                iconApp.setIcon(Icons.getIcon("TRUCK", 24, UIConstants.ACCENT_PRIMARY));
            }
        } catch (Exception e) {
            iconApp.setIcon(Icons.getIcon("TRUCK", 24, UIConstants.ACCENT_PRIMARY));
        }

        JLabel titleApp = new JLabel("LogísticaClean");
        titleApp.setFont(new Font(UIConstants.FONT_FAMILY, Font.BOLD, 18));
        titleApp.setForeground(UIConstants.TEXT_PRIMARY);

        logoPanel.add(iconApp);
        logoPanel.add(titleApp);

        // Controles de Janela (direita)
        JPanel actionsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actionsPanel.setOpaque(false);

        JButton btnMinimize = criarBotaoJanela("WINDOW_MINIMIZE", e -> setState(Frame.ICONIFIED));

        JButton btnMaximize = criarBotaoJanela("WINDOW_MAXIMIZE", null);
        btnMaximize.addActionListener(e -> {
            if (getExtendedState() == JFrame.MAXIMIZED_BOTH) {
                setExtendedState(JFrame.NORMAL);
                btnMaximize.setIcon(Icons.getIcon("WINDOW_MAXIMIZE", 18, UIConstants.TEXT_SECONDARY));
            } else {
                setExtendedState(JFrame.MAXIMIZED_BOTH);
                btnMaximize.setIcon(Icons.getIcon("WINDOW_RESTORE", 18, UIConstants.TEXT_SECONDARY));
            }
        });

        JButton btnClose = criarBotaoJanela("WINDOW_CLOSE", e -> System.exit(0));

        actionsPanel.add(btnMinimize);
        actionsPanel.add(btnMaximize);
        actionsPanel.add(btnClose);

        menuBar.add(logoPanel, BorderLayout.WEST);
        menuBar.add(actionsPanel, BorderLayout.EAST);

        // Duplo clique para maximizar
        menuBar.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent me) {
                if (me.getClickCount() == 2) {
                    if (getExtendedState() == JFrame.MAXIMIZED_BOTH) {
                        setExtendedState(JFrame.NORMAL);
                        btnMaximize.setIcon(Icons.getIcon("WINDOW_MAXIMIZE", 18, UIConstants.TEXT_SECONDARY));
                    } else {
                        setExtendedState(JFrame.MAXIMIZED_BOTH);
                        btnMaximize.setIcon(Icons.getIcon("WINDOW_RESTORE", 18, UIConstants.TEXT_SECONDARY));
                    }
                }
            }
        });

        return menuBar;
    }

    private JButton criarBotaoJanela(String iconName, java.awt.event.ActionListener action) {
        JButton btn = new JButton(Icons.getIcon(iconName, 18, UIConstants.TEXT_SECONDARY));
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addActionListener(action);

        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                if ("WINDOW_CLOSE".equals(iconName)) {
                    btn.setIcon(Icons.getIcon(iconName, 18, UIConstants.ACCENT_ERROR));
                } else {
                    btn.setIcon(Icons.getIcon(iconName, 18, UIConstants.TEXT_PRIMARY));
                }
            }

            public void mouseExited(MouseEvent e) {
                btn.setIcon(Icons.getIcon(iconName, 18, UIConstants.TEXT_SECONDARY));
            }
        });
        return btn;
    }

    private JPanel criarConteudoPrincipal() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 0));
        mainPanel.setOpaque(false);
        mainPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        // Lado Esquerdo: Formulário
        JPanel leftCard = wrapInRoundedPanel(criarCartaoFormulario(), true);

        // Lado Direito: Resultados
        JPanel rightCardContainer = new JPanel(new BorderLayout());
        rightCardContainer.setOpaque(true); // Opaco para mostrar background
        rightCardContainer.setBackground(UIConstants.BG_DARK); // Mesma cor do fundo
        rightCardContainer.setBorder(new EmptyBorder(0, 5, 0, 0)); // Gap reduzido
        rightCardContainer.add(criarCartaoResultados());

        // JSplitPane com divider selecionável
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftCard, rightCardContainer);
        split.setResizeWeight(0.5);
        split.setDividerSize(5); // 5px para ser selecionável
        split.setBorder(BorderFactory.createEmptyBorder()); // GARANTIR SEM BORDA
        split.setOpaque(false);
        split.setBackground(UIConstants.BG_DARK);

        // Pintar divider com cor do fundo e SEM BORDA
        split.setUI(new javax.swing.plaf.basic.BasicSplitPaneUI() {
            @Override
            public javax.swing.plaf.basic.BasicSplitPaneDivider createDefaultDivider() {
                return new javax.swing.plaf.basic.BasicSplitPaneDivider(this) {
                    @Override
                    public void setBorder(javax.swing.border.Border b) {
                        // Ignora bordas definidas pelo L&F
                    }

                    @Override
                    public void paint(Graphics g) {
                        g.setColor(UIConstants.BG_DARK);
                        g.fillRect(0, 0, getWidth(), getHeight());
                    }
                };
            }
        });

        // ScrollPane Global
        JScrollPane scrollGlobal = new JScrollPane(split);
        scrollGlobal.setBorder(null);
        scrollGlobal.setOpaque(false);
        scrollGlobal.getViewport().setOpaque(false);
        scrollGlobal.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollGlobal.getVerticalScrollBar().setUI(new CustomScrollBarUI());
        scrollGlobal.getVerticalScrollBar().setUnitIncrement(16);

        mainPanel.add(scrollGlobal, BorderLayout.CENTER);
        return mainPanel;
    }

    private JPanel criarCartaoFormulario() {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(UIConstants.BG_CARD);
        card.setBorder(new EmptyBorder(10, 10, 10, 15));

        JLabel sectionTitle = new JLabel("Nova Entrega");
        sectionTitle.setFont(new Font(UIConstants.FONT_FAMILY, Font.BOLD, 18));
        sectionTitle.setForeground(UIConstants.TEXT_PRIMARY);
        sectionTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        card.add(sectionTitle);
        card.add(Box.createVerticalStrut(15));

        // 1. Destinatário
        campoDestinatario = new ModernTextField("Nome do Destinatário", "USER");
        campoDestinatario.setAlignmentX(Component.LEFT_ALIGNMENT);
        campoDestinatario.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        card.add(criarLabel("Destinatário"));
        card.add(campoDestinatario);
        card.add(Box.createVerticalStrut(15));

        // 2. Endereço Label
        card.add(criarLabel("Endereço"));

        // Panel para CEP e Logradouro
        JPanel rowCepLograudoro = new JPanel();
        rowCepLograudoro.setLayout(new BoxLayout(rowCepLograudoro, BoxLayout.X_AXIS));
        rowCepLograudoro.setOpaque(false);
        rowCepLograudoro.setAlignmentX(Component.LEFT_ALIGNMENT);

        // CEP
        campoCep = new ModernTextField("CEP", "SEARCH");
        campoCep.setPreferredSize(new Dimension(120, 45));
        campoCep.setMaximumSize(new Dimension(120, 45));
        // Listener CEP...
        campoCep.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                buscarCep();
            }
        });

        // Logradouro
        campoLogradouro = new ModernTextField("Rua / Avenida", "MAP");
        campoLogradouro.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));

        rowCepLograudoro.add(campoCep);
        rowCepLograudoro.add(Box.createHorizontalStrut(10));
        rowCepLograudoro.add(campoLogradouro);

        card.add(rowCepLograudoro);
        card.add(Box.createVerticalStrut(10));

        // 3. Número e Bairro
        JPanel rowNrBairro = new JPanel();
        rowNrBairro.setLayout(new BoxLayout(rowNrBairro, BoxLayout.X_AXIS));
        rowNrBairro.setOpaque(false);
        rowNrBairro.setAlignmentX(Component.LEFT_ALIGNMENT);

        campoNumero = new ModernTextField("Nº", "TAG");
        campoNumero.setPreferredSize(new Dimension(80, 45));
        campoNumero.setMaximumSize(new Dimension(80, 45));

        campoBairro = new ModernTextField("Bairro", "MAP");
        campoBairro.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));

        rowNrBairro.add(campoNumero);
        rowNrBairro.add(Box.createHorizontalStrut(10));
        rowNrBairro.add(campoBairro);

        card.add(rowNrBairro);
        card.add(Box.createVerticalStrut(10));

        // 4. Cidade e UF
        JPanel rowCidUf = new JPanel();
        rowCidUf.setLayout(new BoxLayout(rowCidUf, BoxLayout.X_AXIS));
        rowCidUf.setOpaque(false);
        rowCidUf.setAlignmentX(Component.LEFT_ALIGNMENT);

        campoCidade = new ModernTextField("Cidade", "MAP");
        campoCidade.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45)); // Fixar altura

        comboUf = ModernComboBoxUI.createModernComboBox(UIConstants.ESTADOS_BRASIL);
        comboUf.setPreferredSize(new Dimension(100, 45)); // Aumentado de 80 para 100
        comboUf.setMaximumSize(new Dimension(100, 45));

        rowCidUf.add(campoCidade);
        rowCidUf.add(Box.createHorizontalStrut(10));
        rowCidUf.add(comboUf);

        card.add(rowCidUf);
        card.add(Box.createVerticalStrut(15));

        // 5. Peso e Frete
        JPanel rowPesoFrete = new JPanel();
        rowPesoFrete.setLayout(new BoxLayout(rowPesoFrete, BoxLayout.X_AXIS));
        rowPesoFrete.setOpaque(false);
        rowPesoFrete.setAlignmentX(Component.LEFT_ALIGNMENT);

        campoPeso = new ModernTextField("Peso (kg)", "BOX");
        campoPeso.setPreferredSize(new Dimension(100, 45));
        campoPeso.setMaximumSize(new Dimension(100, 45));

        comboTipoFrete = ModernComboBoxUI.createModernComboBox(new String[] { "EXPRESSO", "PADRAO", "ECONOMICO" });
        comboTipoFrete.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));

        rowPesoFrete.add(campoPeso);
        rowPesoFrete.add(Box.createHorizontalStrut(10));
        rowPesoFrete.add(comboTipoFrete);

        card.add(criarLabel("Detalhes da Carga"));
        card.add(rowPesoFrete);
        card.add(Box.createVerticalStrut(20));

        // Botões
        JPanel btnPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        btnPanel.setOpaque(false);
        btnPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 110));
        btnPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton btnLimpar = new ModernButton("Limpar", "TRASH", UIConstants.BG_BUTTON, this::limparCampos);
        JButton btnResumo = new ModernButton("Resumo", "DOC", UIConstants.ACCENT_INFO, this::gerarResumoPedido);
        JButton btnEtiqueta = new ModernButton("Etiqueta", "TAG", UIConstants.ACCENT_SECONDARY, this::gerarEtiqueta);
        JButton btnCalcular = new ModernButton("Calcular", "CALCULATOR", UIConstants.ACCENT_PRIMARY,
                this::calcularFrete);

        btnPanel.add(btnLimpar);
        btnPanel.add(btnResumo);
        btnPanel.add(btnEtiqueta);
        btnPanel.add(btnCalcular);

        card.add(btnPanel);
        card.add(Box.createVerticalStrut(15));

        // Painel de Valor do Frete (Display Grande) com border radius
        JPanel valorPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Desenha borda arredondada verde
                g2.setColor(UIConstants.ACCENT_SUCCESS);
                g2.setStroke(new BasicStroke(1.0f));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1,
                                UIConstants.BORDER_RADIUS, UIConstants.BORDER_RADIUS);

                g2.dispose();
            }
        };
        valorPanel.setOpaque(false);
        valorPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));
        valorPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        valorPanel.setBorder(new EmptyBorder(15, 20, 15, 20));

        JLabel labelTitulo = new JLabel("Valor do Frete");
        labelTitulo.setFont(new Font(UIConstants.FONT_FAMILY, Font.BOLD, 12));
        labelTitulo.setForeground(UIConstants.TEXT_SECONDARY);

        labelValorFrete = new JLabel("R$ 0,00");
        labelValorFrete.setFont(new Font(UIConstants.FONT_FAMILY, Font.BOLD, 32));
        labelValorFrete.setForeground(UIConstants.ACCENT_PRIMARY);

        JPanel valorContent = new JPanel();
        valorContent.setLayout(new BoxLayout(valorContent, BoxLayout.Y_AXIS));
        valorContent.setOpaque(false);
        valorContent.add(labelTitulo);
        valorContent.add(Box.createVerticalStrut(5));
        valorContent.add(labelValorFrete);

        valorPanel.add(valorContent, BorderLayout.CENTER);
        card.add(valorPanel);

        return card;
    }

    private JPanel criarSidebarVertical() {
        JPanel menu = new JPanel() {
            @Override
            protected void paintBorder(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                g2.setColor(UIConstants.BG_BORDER);
                g2.setStroke(new BasicStroke(1.0f)); // Padronizado para 1.0f

                // Desenha linha na direita
                g2.drawLine(getWidth() - 1, 0, getWidth() - 1, getHeight());

                g2.dispose();
            }
        };
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));
        menu.setBackground(UIConstants.BG_SIDEBAR);
        menu.setPreferredSize(new Dimension(45, 0));
        menu.setBorder(new EmptyBorder(5, 5, 5, 5));

        // Botão Home / Início
        JButton btnHome = criarBotaoLateral("HOME", "Início", e -> limparCampos());
        menu.add(btnHome);
        menu.add(Box.createVerticalStrut(10));

        // Botão Dashboard
        JButton btnDash = criarBotaoLateral("DASHBOARD", "Dashboard",
                e -> ToastNotification.mostrarInfo(this, "Dashboard em breve..."));
        menu.add(btnDash);
        menu.add(Box.createVerticalStrut(10));

        // Botão Documentação
        JButton btnDoc = criarBotaoLateral("DOC", "Documentação",
                e -> abrirDocumentacao());
        menu.add(btnDoc);
        menu.add(Box.createVerticalStrut(10));

        // Botão Github
        JButton btnGithub = criarBotaoLateral("GITHUB", "GitHub",
                e -> abrirLink("https://github.com/andrebecker84"));
        menu.add(btnGithub);
        menu.add(Box.createVerticalStrut(10));

        // Botão LinkedIn
        JButton btnLinkedin = criarBotaoLateral("LINKEDIN", "LinkedIn",
                e -> abrirLink("https://www.linkedin.com/in/becker84"));
        menu.add(btnLinkedin);

        menu.add(Box.createVerticalGlue()); // Empurra help para baixo

        // Botão Ajuda
        JButton btnHelp = criarBotaoLateral("HELP", "Ajuda",
                e -> ToastNotification.mostrarInfo(this, "Preencha o formulário para calcular fretes."));
        menu.add(btnHelp);

        return menu;
    }

    private JButton criarBotaoLateral(String iconName, String tooltip, ActionListener action) {
        JButton btn = new JButton(Icons.getIcon(iconName, 28, UIConstants.TEXT_SECONDARY)); // Tamanho 28 para sidebar
        btn.setToolTipText(tooltip);
        btn.setPreferredSize(new Dimension(50, 50));
        btn.setMaximumSize(new Dimension(50, 50));
        btn.setOpaque(false);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addActionListener(action);

        // Hover effect simples
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setIcon(Icons.getIcon(iconName, 28, UIConstants.ACCENT_PRIMARY));
            }

            public void mouseExited(MouseEvent e) {
                btn.setIcon(Icons.getIcon(iconName, 28, UIConstants.TEXT_SECONDARY));
            }
        });

        return btn;
    }

    private void buscarCep() {
        String rawCep = campoCep.getText();
        String cep = rawCep.replaceAll("[^0-9]", "");

        // Validação visual simples
        if (cep.length() != 8) {
            // Opcional: Feedback visual de erro, por enquanto apenas ignora
            return;
        }

        mostrarStatus("Buscando CEP...", UIConstants.TEXT_SECONDARY);

        new SwingWorker<Void, Void>() {
            @Override
            protected Void doInBackground() {
                try {
                    // Deprecated URL constructor fix recommendation: URI.create(s).toURL()
                    URL url = java.net.URI.create("https://viacep.com.br/ws/" + cep + "/json/").toURL();
                    HttpURLConnection con = (HttpURLConnection) url.openConnection();
                    con.setRequestMethod("GET");
                    con.setConnectTimeout(15000);
                    con.setReadTimeout(15000);

                    if (con.getResponseCode() == 200) {
                        BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream(), "UTF-8"));
                        String inputLine;
                        StringBuilder content = new StringBuilder();
                        while ((inputLine = in.readLine()) != null)
                            content.append(inputLine);
                        in.close();

                        String json = content.toString();
                        if (!json.contains("\"erro\": true")) {
                            preencherEndereco(
                                    extrairJson(json, "logradouro"),
                                    extrairJson(json, "localidade"),
                                    extrairJson(json, "uf"),
                                    extrairJson(json, "bairro"));
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return null;
            }
        }.execute();
    }

    private String extrairJson(String json, String key) {
        Pattern pattern = Pattern.compile("\"" + key + "\":\\s*\"([^\"]+)\"");
        Matcher matcher = pattern.matcher(json);
        return matcher.find() ? matcher.group(1) : "";
    }

    private void preencherEndereco(String logradouro, String cidade, String uf, String bairro) {
        SwingUtilities.invokeLater(() -> {
            // Preencher campos
            campoLogradouro.setText(logradouro);
            campoBairro.setText(bairro);
            campoCidade.setText(cidade);
            comboUf.setSelectedItem(uf);

            // Bloquear edição dos campos preenchidos automaticamente
            campoLogradouro.setEditable(false);
            campoBairro.setEditable(false);
            campoCidade.setEditable(false);
            comboUf.setEnabled(false);

            // Feedback visual
            ToastNotification.mostrarSucesso(this, "Endereço preenchido via CEP!");
            mostrarStatus("CEP encontrado: " + cidade + "/" + uf, UIConstants.ACCENT_SUCCESS);

            // Focar no próximo campo editável
            campoNumero.requestFocus();
        });
    }

    private JPanel criarCartaoResultados() {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(UIConstants.BG_OUTPUT);
        card.setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("Arquivos de Saída");
        title.setFont(new Font(UIConstants.FONT_MONO, Font.BOLD, 14));
        title.setForeground(UIConstants.TEXT_SECONDARY);
        title.setBorder(new EmptyBorder(0, 0, 10, 0));

        painelResultadosContainer = new JPanel();
        painelResultadosContainer.setLayout(new BoxLayout(painelResultadosContainer, BoxLayout.Y_AXIS));
        painelResultadosContainer.setBackground(UIConstants.BG_OUTPUT);
        painelResultadosContainer.setBorder(new EmptyBorder(10, 10, 10, 10));

        JScrollPane scroll = new JScrollPane(painelResultadosContainer);
        scroll.setBorder(null);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.getVerticalScrollBar().setUI(new CustomScrollBarUI());

        card.add(title, BorderLayout.NORTH);
        card.add(scroll, BorderLayout.CENTER);

        // TRUE para desenhar a borda arredondada no wrapper
        return wrapInRoundedPanel(card, true);
    }

    // Sobrecarga para compatibilidade

    private JPanel wrapInRoundedPanel(JPanel content, boolean addShadow) {
        JPanel wrapper = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Background Respeitando BorderRadius
                g2.setColor(content.getBackground());
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, UIConstants.BORDER_RADIUS,
                        UIConstants.BORDER_RADIUS);

                // Border Respeitando BorderRadius (se solicitado)
                if (addShadow) {
                    g2.setColor(UIConstants.BG_BORDER);
                    g2.setStroke(new BasicStroke(1f));
                    g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, UIConstants.BORDER_RADIUS,
                            UIConstants.BORDER_RADIUS);
                }

                g2.dispose();
            }
        };
        wrapper.setOpaque(false);
        // Margem esquerda no wrapper para separar do outro painel se necessario, ou
        // manter 0
        wrapper.setBorder(new EmptyBorder(0, 10, 0, 0));

        content.setOpaque(false);
        wrapper.add(content);
        return wrapper;
    }

    private void adicionarCardResultado(String titulo, String resumo, String detalhes, Color cor) {
        String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm"));
        ResultCard card = new ResultCard(titulo + " - " + time, resumo, detalhes, cor);

        // Adiciona no topo (hack: remove all, add new, add old components not efficient
        // for many, but fine here)
        // Better: add at index 0
        painelResultadosContainer.add(card, 0);
        painelResultadosContainer.revalidate();
        painelResultadosContainer.repaint();
    }

    private void clearResultCards() {
        painelResultadosContainer.removeAll();
        painelResultadosContainer.revalidate();
        painelResultadosContainer.repaint();
    }

    private JLabel criarLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font(UIConstants.FONT_FAMILY, Font.BOLD, 12));
        label.setForeground(UIConstants.TEXT_SECONDARY);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        label.setBorder(new EmptyBorder(0, 0, 5, 0));
        return label;
    }

    private JPanel criarBarraStatus() {
        JPanel statusBar = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Desenha fundo com cantos inferiores arredondados
                g2.setColor(UIConstants.BG_DARK);
                g2.fillRoundRect(0, -20, getWidth(), getHeight() + 20, 20, 20);

                // Desenha Resize Handle (três linhas diagonais no canto inferior direito)
                g2.setColor(UIConstants.TEXT_SECONDARY);
                g2.setStroke(new BasicStroke(2));
                int w = getWidth();
                int h = getHeight();
                g2.drawLine(w - 15, h - 5, w - 5, h - 15);
                g2.drawLine(w - 11, h - 5, w - 5, h - 11);

                g2.dispose();
            }
        };
        statusBar.setOpaque(false);
        statusBar.setBackground(UIConstants.BG_DARK);

        // Listener para redimensionar a janela
        MouseAdapter resizeAdapter = new MouseAdapter() {
            private Point startPos;
            private Dimension startSize;

            @Override
            public void mousePressed(MouseEvent e) {
                if (e.getX() > statusBar.getWidth() - 20 && e.getY() > statusBar.getHeight() - 20) {
                    startPos = e.getLocationOnScreen();
                    startSize = getSize();
                }
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                if (startPos != null) {
                    int dx = e.getLocationOnScreen().x - startPos.x;
                    int dy = e.getLocationOnScreen().y - startPos.y;
                    setSize(startSize.width + dx, startSize.height + dy);
                    revalidate();
                }
            }
        };
        statusBar.addMouseListener(resizeAdapter);
        statusBar.addMouseMotionListener(resizeAdapter);
        statusBar.setCursor(new Cursor(Cursor.SE_RESIZE_CURSOR));

        // Borda superior sutil + padding
        statusBar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, UIConstants.BG_BORDER),
                new EmptyBorder(10, 20, 10, 20)));

        statusPanelIndicator = new JPanel();
        statusPanelIndicator.setPreferredSize(new Dimension(10, 10));
        statusPanelIndicator.setBackground(UIConstants.TEXT_SECONDARY);

        JPanel dotPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(statusPanelIndicator.getBackground());
                g2.fillOval(0, 4, 8, 8);
            }
        };
        dotPanel.setOpaque(false);
        dotPanel.setPreferredSize(new Dimension(15, 16));

        statusLabel = new JLabel("Sistema pronto");
        statusLabel.setFont(new Font(UIConstants.FONT_FAMILY, Font.PLAIN, 12));
        statusLabel.setForeground(UIConstants.TEXT_SECONDARY);

        // Verde quando pronto
        statusPanelIndicator.setBackground(new Color(40, 200, 100));

        JPanel leftStatus = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        leftStatus.setOpaque(false);
        leftStatus.add(dotPanel);
        leftStatus.add(statusLabel);

        JLabel versionLabel = new JLabel("v2.1 Integrated UI");
        versionLabel.setFont(new Font(UIConstants.FONT_FAMILY, Font.PLAIN, 12));
        versionLabel.setForeground(new Color(80, 80, 90));

        statusBar.add(leftStatus, BorderLayout.WEST);
        statusBar.add(versionLabel, BorderLayout.EAST);

        return statusBar;
    }

    private void mostrarStatus(String msg, Color cor) {
        statusLabel.setText(msg);
        statusLabel.setForeground(cor);
        statusPanelIndicator.repaint();
    }

    // LÓGICA DE NEGÓCIO

    private void calcularFrete() {
        try {
            if (!validarCampos())
                return;

            Entrega entrega = criarEntregaDosCampos();
            CalculadoraFrete calculadora = obterCalculadora();

            EtiquetaService service = new EtiquetaService(calculadora);
            double valor = service.calcularValorFrete(entrega);

            labelValorFrete.setText(String.format("R$ %.2f", valor));

            // Adiciona card de previsão
            adicionarCardResultado("Cotação", "Frete Calculado",
                    String.format("Valor: R$ %.2f", valor),
                    UIConstants.ACCENT_PRIMARY);

            ToastNotification.mostrarSucesso(this, "Frete calculado com sucesso!");
            mostrarStatus("Cálculo concluído.", UIConstants.ACCENT_SUCCESS);

        } catch (Exception e) {
            handleException(e);
        }
    }

    private void gerarEtiqueta() {
        try {
            if (!validarCampos())
                return;

            Entrega entrega = criarEntregaDosCampos();
            CalculadoraFrete calculadora = obterCalculadora();
            EtiquetaService service = new EtiquetaService(calculadora);

            String etiqueta = service.gerarEtiqueta(entrega);
            double valor = service.calcularValorFrete(entrega);
            labelValorFrete.setText(String.format("R$ %.2f", valor));

            adicionarCardResultado("Etiqueta", "Pronta para impressão", etiqueta, UIConstants.ACCENT_SECONDARY);

            // Salvar arquivo
            salvarArquivo("etiqueta_" + System.currentTimeMillis() + ".txt", etiqueta);

            ToastNotification.mostrarInfo(this, "Etiqueta gerada e salva em 'target/'");
            mostrarStatus("Etiqueta gerada", UIConstants.ACCENT_INFO);

        } catch (Exception e) {
            handleException(e);
        }
    }

    private void gerarResumoPedido() {
        try {
            if (!validarCampos())
                return;

            Entrega entrega = criarEntregaDosCampos();
            CalculadoraFrete calculadora = obterCalculadora();
            EtiquetaService service = new EtiquetaService(calculadora);

            String resumo = service.gerarResumoPedido(entrega);

            adicionarCardResultado("Resumo", "Detalhes do Pedido", resumo, UIConstants.ACCENT_INFO);

            // Salvar arquivo
            salvarArquivo("resumo_" + System.currentTimeMillis() + ".txt", resumo);

            ToastNotification.mostrarInfo(this, "Resumo salvo em 'target/'");
            mostrarStatus("Resumo gerado", UIConstants.ACCENT_INFO);

        } catch (Exception e) {
            handleException(e);
        }
    }

    // Método auxiliar de validação visual
    private boolean validarCampos() {
        if (campoDestinatario.getText().trim().isEmpty() ||
                campoLogradouro.getText().trim().isEmpty() ||
                campoNumero.getText().trim().isEmpty() ||
                campoPeso.getText().trim().isEmpty()) {

            ToastNotification.mostrarErro(this, "Preencha todos os campos obrigatórios!");
            return false;
        }
        return true;
    }

    private void salvarArquivo(String nome, String conteudo) {
        try {
            File diretorio = new File("target");
            if (!diretorio.exists()) {
                diretorio.mkdirs();
            }
            File arquivo = new File(diretorio, nome);
            try (java.io.PrintWriter out = new java.io.PrintWriter(arquivo)) {
                out.println(conteudo);
            }
        } catch (IOException e) {
            ToastNotification.mostrarErro(this, "Erro ao salvar arquivo: " + e.getMessage());
        }
    }

    private void handleException(Exception e) {
        String msg = e.getMessage();
        labelValorFrete.setText("R$ 0,00");

        adicionarCardResultado("Erro na Operação", "Falha no processamento", "ERRO:\n" + msg, UIConstants.ACCENT_ERROR);

        ToastNotification.mostrarErro(this, msg);
        mostrarStatus("Erro: " + msg, UIConstants.ACCENT_ERROR);
    }

    private Entrega criarEntregaDosCampos() throws DadosInvalidosException {
        String destinatario = campoDestinatario.getText();

        // Construção do Endereço Completo
        String logradouro = campoLogradouro.getText();
        String numero = campoNumero.getText();
        String bairro = campoBairro.getText();
        String cidade = campoCidade.getText();
        Object ufObj = comboUf.getSelectedItem();
        String uf = ufObj != null ? ufObj.toString() : "";
        String cep = campoCep.getText();

        StringBuilder enderecoBuilder = new StringBuilder();
        if (!logradouro.isEmpty())
            enderecoBuilder.append(logradouro);
        if (!numero.isEmpty())
            enderecoBuilder.append(", ").append(numero);
        if (!bairro.isEmpty())
            enderecoBuilder.append(" - ").append(bairro);
        if (cidade != null && !cidade.isEmpty())
            enderecoBuilder.append(" - ").append(cidade);
        if (!uf.isEmpty())
            enderecoBuilder.append("/").append(uf);
        if (!cep.isEmpty())
            enderecoBuilder.append(" - CEP: ").append(cep);

        String enderecoCompleto = enderecoBuilder.toString();
        String tipoFrete = (String) comboTipoFrete.getSelectedItem();

        if (campoPeso.getText().isEmpty()) {
            throw new DadosInvalidosException("O peso é obrigatório.");
        }

        // Assume sempre kg agora
        double pesoEmKg = Double.parseDouble(campoPeso.getText().replace(",", "."));

        return new Entrega(destinatario, enderecoCompleto, pesoEmKg, tipoFrete);
    }

    private CalculadoraFrete obterCalculadora() {
        String tipoFrete = (String) comboTipoFrete.getSelectedItem();
        return factory.obter(tipoFrete);
    }

    private void limparCampos() {
        campoDestinatario.setText("");
        campoCep.setText("");
        campoLogradouro.setText("");
        campoNumero.setText("");
        campoBairro.setText("");
        campoCidade.setText("");
        campoPeso.setText("");

        // Reabilitar edição dos campos de endereço
        campoLogradouro.setEditable(true);
        campoBairro.setEditable(true);
        campoCidade.setEditable(true);
        comboUf.setEnabled(true);

        if (comboUf.getItemCount() > 0)
            comboUf.setSelectedIndex(0);

        comboTipoFrete.setSelectedIndex(0);

        clearResultCards();

        labelValorFrete.setText("R$ 0,00");
        mostrarStatus("Pronto para nova operação", UIConstants.TEXT_SECONDARY);
    }

    private void abrirLink(String url) {
        if (Desktop.isDesktopSupported()) {
            try {
                Desktop.getDesktop().browse(new java.net.URI(url));
            } catch (Exception e) {
                ToastNotification.mostrarErro(this, "Erro ao abrir link: " + e.getMessage());
            }
        }
    }

    private void abrirDocumentacao() {
        try {
            File docFile = new File("doc/EXECUTAR.md");
            if (docFile.exists()) {
                Desktop.getDesktop().open(docFile);
                ToastNotification.mostrarInfo(this, "Abrindo documentação...");
            } else {
                ToastNotification.mostrarErro(this, "Arquivo EXECUTAR.md não encontrado em doc/");
            }
        } catch (IOException ex) {
            ToastNotification.mostrarErro(this, "Erro ao abrir documentação: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                System.setProperty("sun.java2d.opengl", "true");
            } catch (Exception ignored) {
            }

            new SistemaLogisticaUI().setVisible(true);
        });
    }
}