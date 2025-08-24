package root;

import java.util.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.*;
import java.awt.*;


// Classe com métodos para facilitar a construção da interface gráfica
// Tornar o código mais legível

public class SwingUtilitarios {

    // Cria um texto
    public static JLabel criaTexto(String texto, int tamFonte) {
        JLabel novaLabel = new JLabel(texto);
        novaLabel.setFont(new Font("Arial", Font.PLAIN, tamFonte));
        novaLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        novaLabel.setAlignmentY(Component.CENTER_ALIGNMENT);

        return novaLabel;
    }

    // Cria um texto
    public static JLabel criaTextoColorido(String texto, int tamFonte, String cor) {
        JLabel novaLabel = new JLabel(texto);
        novaLabel.setFont(new Font("Arial", Font.PLAIN, tamFonte));
        switch (cor) {
            case "red":
                novaLabel.setForeground(Color.RED);
                break;

            case "green":
                novaLabel.setForeground(Color.GREEN);
                break;

            default:
                novaLabel.setForeground(Color.BLACK);
        }
        return novaLabel;
    }

    // Aplica scrollPane em um componente SWING
    public static JScrollPane aplicaScrollPane(JComponent componente, int largura, int altura) {
        JScrollPane novoScroll = new JScrollPane(componente);
        novoScroll.setPreferredSize(new Dimension(largura, altura));
        novoScroll.setMaximumSize(new Dimension(largura, altura));
        novoScroll.setMinimumSize(new Dimension(largura, altura));

        return novoScroll;
    }

    // Cria area de texto sem tamanho definido editável
    public static JTextArea criaAreaTextoNoSizeEditable(String texto, int tamFonte) {
        JTextArea novaAreaTexto = new JTextArea(texto);
        novaAreaTexto.setFont(new Font("Arial", Font.PLAIN, tamFonte));
        novaAreaTexto.setEditable(true);
        novaAreaTexto.setLineWrap(true);
        novaAreaTexto.setWrapStyleWord(true);

        return novaAreaTexto;
    }

    // Pega o texto do botão que foi selecionado no grupo de botões
    public static String getTextoSelecionado(ButtonGroup grupo) {
        ButtonModel selecionado = grupo.getSelection();
        if (selecionado == null) return null;

        for (Enumeration<AbstractButton> botoes = grupo.getElements(); botoes.hasMoreElements();) {
            AbstractButton botao = botoes.nextElement();
            if (botao.getModel() == selecionado) {
                return botao.getText();
            }
        }
        return null;
    }


    // Cria area de texto sem tamanho definido não editável
    public static JTextArea criaAreaTextoNoSize(String texto, int tamFonte) {
        JTextArea novaAreaTexto = new JTextArea(texto);
        novaAreaTexto.setFont(new Font("Arial", Font.PLAIN, tamFonte));
        novaAreaTexto.setEditable(false);
        novaAreaTexto.setLineWrap(true);         // Ativa a quebra de linha
        novaAreaTexto.setWrapStyleWord(true);

        return novaAreaTexto;
    }

    // Cria um texto negrito
    public static JLabel criaTextoNegrito(String texto, int tamFonte) {
        JLabel novaLabel = new JLabel(texto);
        novaLabel.setFont(new Font("Arial", Font.BOLD, tamFonte));
        novaLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        return novaLabel;
    }

    // Cria um campo de texto não editável
    public static JTextField criaCampoTextoNaoEditavel(String texto, int tamFonte, int largura, int altura) {
        JTextField novoCampoTexto = new JTextField(texto);
        novoCampoTexto.setFont(new Font("Arial", Font.PLAIN, tamFonte));
        novoCampoTexto.setPreferredSize(new Dimension(largura, altura));
        novoCampoTexto.setMaximumSize(new Dimension(largura, altura));
        novoCampoTexto.setEditable(false);
        novoCampoTexto.setHorizontalAlignment(JTextField.CENTER);
        novoCampoTexto.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        novoCampoTexto.setBackground(Color.WHITE);

        return novoCampoTexto;
    }

    // Carrega uma tabela dos dados do sistema
    public static DefaultTableModel carregarTabeladoCalendario(LinkedHashMap<String, String> calendarioAtv) {
        String[] colunas = {"Data", "Atividade"};
        DefaultTableModel novoModelo = new DefaultTableModel(colunas, 0);
        for(Map.Entry<String, String> entry : calendarioAtv.entrySet()) {
            String data = entry.getKey();
            String atividade = entry.getValue();

            Object[] linha = {data, atividade};
            novoModelo.addRow(linha);
        }

        return novoModelo;
    }

    // Cria um campo de texto
    public static JTextField criaCampoTexto(String texto, int tamFonte, int largura, int altura) {
        JTextField novoCampoTexto = new JTextField(texto);
        novoCampoTexto.setFont(new Font("Arial", Font.PLAIN, tamFonte));
        novoCampoTexto.setPreferredSize(new Dimension(largura, altura));
        novoCampoTexto.setMaximumSize(new Dimension(largura, altura));
        novoCampoTexto.setAlignmentX(Component.CENTER_ALIGNMENT);

        return novoCampoTexto;
    }

    // Cria tabela preenchida a partir de um defaulttablemodel com dados
    public static JTable criaTabelaApartirDoModelTable(DefaultTableModel tabelaModel) {
        JTable calendarioAtvField = new JTable(tabelaModel);
        calendarioAtvField.getColumnModel().getColumn(0).setPreferredWidth(90);
        calendarioAtvField.getColumnModel().getColumn(0).setMaxWidth(90);
        calendarioAtvField.getColumnModel().getColumn(0).setMinWidth(90);
        calendarioAtvField.setRowHeight(25);
        calendarioAtvField.setFont(new Font("Arial", Font.PLAIN, 15));
        calendarioAtvField.setAlignmentX(Component.CENTER_ALIGNMENT);

        return calendarioAtvField;
    }

    // Cria um área de texto
    public static JTextArea criaAreaTexto(String texto, int tamFonte, int largura, int altura) {
        JTextArea novaAreaTexto = new JTextArea(texto);
        novaAreaTexto.setFont(new Font("Arial", Font.PLAIN, tamFonte));
        novaAreaTexto.setPreferredSize(new Dimension(largura, altura));
        novaAreaTexto.setMaximumSize(new Dimension(largura, altura));
        novaAreaTexto.setLineWrap(true);
        novaAreaTexto.setWrapStyleWord(true);
        novaAreaTexto.setAlignmentX(Component.CENTER_ALIGNMENT);

        return novaAreaTexto;
    }

    // Coloca a área de texto num scroll panel
    public static JScrollPane transformarTextAreaPScrollPanel(JTextArea novaAreaTexto, int largura, int altura) {
        JScrollPane scrollPane = new JScrollPane(novaAreaTexto);
        scrollPane.setMaximumSize(new Dimension(largura, altura));
        scrollPane.setPreferredSize(new Dimension(largura, altura));
        scrollPane.setAlignmentX(Component.CENTER_ALIGNMENT);

        return scrollPane;
    }

    // Cria um botão de voltar
    public static JButton criaBotaoVoltar() {
        JButton novoBotaoVoltar = new JButton("<");
        novoBotaoVoltar.setFont(new Font("Arial", Font.BOLD, 15));
        return novoBotaoVoltar;
    }

    // Cria um botão
    public static JButton criaBotao(String botao, int tamFonte) {
        JButton novoBotao = new JButton(botao);
        novoBotao.setAlignmentX(Component.CENTER_ALIGNMENT);
        novoBotao.setFont(new Font("Arial", Font.PLAIN, tamFonte));

        return novoBotao;
    }

    // Cria um botão redondo selecionavel
    public static JRadioButton criaBotaoRedondo(String botao, int tamFonte) {
        JRadioButton novoBotao = new JRadioButton(botao);
        novoBotao.setAlignmentX(Component.CENTER_ALIGNMENT);
        novoBotao.setFont(new Font("Arial", Font.PLAIN, tamFonte));

        return novoBotao;
    }

    // Adiciona um espaçamento no Painel
    public static void criaEspaco(JPanel painel, int largura, int altura) {
        painel.add(Box.createRigidArea(new Dimension(largura, altura)));
    }

    // Cria um painel personalizado
    public static JPanel criaPainelPersonalizado(String layout, int largura, int altura) {
        JPanel novoPainel = new JPanel();
        switch (layout) {
            case "BoxLayout.Y":
                novoPainel.setLayout(new BoxLayout(novoPainel,  BoxLayout.Y_AXIS));
                novoPainel.setAlignmentX(Component.CENTER_ALIGNMENT);
                break;
            case "BoxLayout.X":
                novoPainel.setLayout(new BoxLayout(novoPainel,  BoxLayout.X_AXIS));
                novoPainel.setAlignmentX(Component.CENTER_ALIGNMENT);
                break;
            case "FlowLayout.L":
                novoPainel.setLayout(new FlowLayout(FlowLayout.LEFT));
                break;
            case "FlowLayout.R":
                novoPainel.setLayout(new FlowLayout(FlowLayout.RIGHT));
        }
        novoPainel.setPreferredSize(new Dimension(largura, altura));
        novoPainel.setMaximumSize(new Dimension(largura, altura));

        return novoPainel;
    }

    // Reseta o painel do sistema
    public static void resetarPainel(JPanel painel) {
        painel.removeAll();
        painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));
    }

    // Cria campo numérico
    public static JTextField criaCampoNumerico(int largura, int altura, String textoPadrao) {
        JTextField campo = new JTextField();

        campo.setPreferredSize(new Dimension(largura, altura));
        campo.setMaximumSize(new Dimension(largura, altura));
        campo.setMinimumSize(new Dimension(largura, altura));
        campo.setFont(new Font("Arial", Font.PLAIN, 15));

        if (textoPadrao != null) {
            campo.setText(textoPadrao);
        }

        ((AbstractDocument) campo.getDocument()).setDocumentFilter(new DocumentFilter() {
            @Override
            public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException {
                String novoTexto = new StringBuilder(campo.getText()).insert(offset, string).toString();
                if (novoTexto.matches("\\d*")) { // só dígitos
                    super.insertString(fb, offset, string, attr);
                }
            }

            @Override
            public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
                StringBuilder sb = new StringBuilder(campo.getText());
                sb.replace(offset, offset + length, text);
                String novoTexto = sb.toString();
                if (novoTexto.matches("\\d*")) { // só dígitos
                    super.replace(fb, offset, length, text, attrs);
                }
            }
        });

        return campo;
    }

    // Cria uma lista
    public static JScrollPane criaListaScrollPane(ArrayList<String> listaExterna, int largura, int altura) {
        DefaultListModel<String> lista = new DefaultListModel<String>();
        for(String s : listaExterna) {
            lista.addElement(s);
        }
        JList<String> novaLista = new JList<String>(lista);
        novaLista.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        novaLista.setFont(new Font("Arial", Font.PLAIN, 20));
        novaLista.setAlignmentX(Component.CENTER_ALIGNMENT);
        novaLista.setVisibleRowCount(5);
        JScrollPane scrollPaneNovaLista = new JScrollPane(novaLista);
        scrollPaneNovaLista.setPreferredSize(new Dimension(largura, altura));
        scrollPaneNovaLista.setMaximumSize(new Dimension(largura, altura));
        scrollPaneNovaLista.setAlignmentX(Component.CENTER_ALIGNMENT);

        return scrollPaneNovaLista;
    }

    // Cria uma lista
    public static JList<String> criaLista(ArrayList<String> listaExterna, int tamFonte) {
        DefaultListModel<String> lista = new DefaultListModel<String>();
        for(String s : listaExterna) {
            lista.addElement(s);
        }
        JList<String> novaLista = new JList<String>(lista);
        novaLista.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        novaLista.setFont(new Font("Arial", Font.PLAIN, tamFonte));
        novaLista.setVisibleRowCount(5);
        novaLista.setAlignmentX(Component.CENTER_ALIGNMENT);

        return novaLista;
    }

    // Cria uma lista selecao multipla
    public static JList<String> criaListaSelecaoMultipla(ArrayList<String> listaExterna, int tamFonte) {
        DefaultListModel<String> lista = new DefaultListModel<String>();
        for(String s : listaExterna) {
            lista.addElement(s);
        }
        JList<String> novaLista = new JList<String>(lista);
        novaLista.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        novaLista.setFont(new Font("Arial", Font.PLAIN, tamFonte));
        novaLista.setVisibleRowCount(5);
        novaLista.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        novaLista.setAlignmentX(Component.CENTER_ALIGNMENT);

        return novaLista;
    }

    // Cria uma lista a partir de keySet()
    public static JList<String> criaListaKeySet(Set<String> keySet) {
        DefaultListModel<String> lista = new DefaultListModel<String>();
        for (String key : keySet) {
            lista.addElement(key);
        }
        JList<String> novaLista = new JList<>(lista);
        novaLista.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        novaLista.setFont(new Font("Arial", Font.PLAIN, 20));
        novaLista.setAlignmentX(Component.CENTER_ALIGNMENT); // aq
        novaLista.setVisibleRowCount(5);

        return novaLista;
    }

    // Aplica scrollPane em uma lista
    public static JScrollPane aplicaScrollPaneLista(JList<String> lista, int largura, int altura) {
        JScrollPane novoScrollPane = new JScrollPane(lista);
        novoScrollPane.setPreferredSize(new Dimension(largura, altura));
        novoScrollPane.setMaximumSize(new Dimension(largura, altura));


        return novoScrollPane;
    }

    // Cria um campo com imagem
    public static JLabel criaImagem(String caminho, int largura, int altura) {
        ImageIcon originalImage = new ImageIcon(caminho);
        Image redimensionadaImage = originalImage.getImage().getScaledInstance(largura, altura, Image.SCALE_SMOOTH);
        ImageIcon icon = new ImageIcon(redimensionadaImage);
        JLabel imagem = new JLabel(icon);
        imagem.setAlignmentX(Component.CENTER_ALIGNMENT);

        return imagem;
    }

    // Aplica um scrollPane em um painel
    public static JScrollPane paneToScrollPane(JPanel painel, int largura, int altura) {
        JScrollPane novoScroll = new JScrollPane(painel);
        novoScroll.setPreferredSize(new Dimension(largura, altura));
        novoScroll.setMaximumSize(new Dimension(largura, altura));
        novoScroll.setMinimumSize(new Dimension(largura, altura));
        novoScroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        return novoScroll;
    }

    // Cria uma tabela com duas colunas para o calendario de atividades e aplica scroll
    public static JScrollPane gerarTabelaScroll(LinkedHashMap<String, String> dados, int largura, int altura) {
        String[] colunas = {"Data", "Atividade"};
        DefaultTableModel tabelaModelo = new DefaultTableModel(colunas, 0);

        for (String data : dados.keySet()) {
            tabelaModelo.addRow(new Object[]{data, dados.get(data)});
        }

        JTable tabelaLista = new JTable(tabelaModelo);
        tabelaLista.setRowHeight(25);
        tabelaLista.setFont(new Font("Arial", Font.PLAIN, 15));
        tabelaLista.getColumnModel().getColumn(0).setPreferredWidth(50);
        tabelaLista.getColumnModel().getColumn(1).setPreferredWidth(600);

        JScrollPane novoScroll = new JScrollPane(tabelaLista);
        novoScroll.setPreferredSize(new Dimension(largura, altura));
        novoScroll.setMaximumSize(new Dimension(largura, altura));
        novoScroll.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        return novoScroll;
    }

    // Cria uma tabela com duas colunas para o calendario de atividades
    public static JTable gerarTabela(LinkedHashMap<String, String> dados, int largura, int altura) {
        String[] colunas = {"Data", "Atividade"};
        DefaultTableModel tabelaModelo = new DefaultTableModel(colunas, 0);

        for (String data : dados.keySet()) {
            tabelaModelo.addRow(new Object[]{data, dados.get(data)});
        }

        JTable tabelaLista = new JTable(tabelaModelo);
        tabelaLista.setRowHeight(25);
        tabelaLista.setFont(new Font("Arial", Font.PLAIN, 15));
        tabelaLista.getColumnModel().getColumn(0).setPreferredWidth(50);
        tabelaLista.getColumnModel().getColumn(1).setPreferredWidth(600);

        return tabelaLista;
    }

    // Cria um modelo para a tabela
    public static DefaultTableModel criaModeloTabela(String coluna1, String coluna2) {
        String[] colunas = {coluna1, coluna2};

        return new DefaultTableModel(colunas, 0);
    }

    // Cria uma tabela vazia
    public static JTable criaTabelaEditavelVazia(DefaultTableModel modeloTabela, int largura, int altura) {
        JTable tabela = new JTable(modeloTabela);
        tabela.setFillsViewportHeight(true);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.getTableHeader().setReorderingAllowed(false);
        tabela.setRowHeight(22);
        tabela.setFont(new Font("Arial", Font.PLAIN, 13));
        tabela.getColumnModel().getColumn(0).setPreferredWidth(50);
        tabela.getColumnModel().getColumn(1).setPreferredWidth(300);

        // Campo de texto com filtro
        JTextField campo = new JTextField();
        ((AbstractDocument) campo.getDocument()).setDocumentFilter(new DocumentFilter() {
            @Override
            public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException {
                if (string.matches("[0-9/]*")) {
                    super.insertString(fb, offset, string, attr);
                }
            }

            @Override
            public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
                if (text.matches("[0-9/]*")) {
                    super.replace(fb, offset, length, text, attrs);
                }
            }
        });

        tabela.getColumnModel().getColumn(0).setCellEditor(new DefaultCellEditor(campo));

        return tabela;
    }


    // Cria uma tabela com duas colunas para o calendario de atividades (não editável)
    public static JScrollPane gerarTabelaScrollNoEdit(LinkedHashMap<String, String> dados, int largura, int altura) {
        String[] colunas = {"Data", "Atividade"};
        DefaultTableModel tabelaModelo = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (String data : dados.keySet()) {
            tabelaModelo.addRow(new Object[]{data, dados.get(data)});
        }

        JTable tabelaLista = new JTable(tabelaModelo);
        tabelaLista.setRowHeight(25);
        tabelaLista.setFont(new Font("Arial", Font.PLAIN, 15));
        tabelaLista.getColumnModel().getColumn(0).setPreferredWidth(50);
        tabelaLista.getColumnModel().getColumn(1).setPreferredWidth(600);


        JScrollPane novoScroll = new JScrollPane(tabelaLista);
        novoScroll.setPreferredSize(new Dimension(largura, altura));
        novoScroll.setMaximumSize(new Dimension(largura, altura));
        novoScroll.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        return novoScroll;
    }

    // Cria campo numérico com ponto
    public static JTextField criaCampoNumericoComPonto(int largura, int altura, int tamFonte, String textoPadrao) {
        JTextField campo = new JTextField(textoPadrao);
        campo.setPreferredSize(new java.awt.Dimension(largura, altura));
        campo.setMaximumSize(new java.awt.Dimension(largura, altura));
        campo.setMinimumSize(new java.awt.Dimension(largura, altura));
        campo.setFont(new Font("Arial", Font.PLAIN, tamFonte));

        ((javax.swing.text.AbstractDocument) campo.getDocument()).setDocumentFilter(new javax.swing.text.DocumentFilter() {
            @Override
            public void insertString(FilterBypass fb, int offset, String string, javax.swing.text.AttributeSet attr)
                    throws javax.swing.text.BadLocationException {
                String atual = fb.getDocument().getText(0, fb.getDocument().getLength());
                if ((atual + string).matches("\\d*(\\.\\d*)?")) {
                    super.insertString(fb, offset, string, attr);
                }
            }

            @Override
            public void replace(FilterBypass fb, int offset, int length, String text, javax.swing.text.AttributeSet attrs)
                    throws javax.swing.text.BadLocationException {
                String atual = fb.getDocument().getText(0, fb.getDocument().getLength());
                String novoTexto = atual.substring(0, offset) + text + atual.substring(offset + length);
                if (novoTexto.matches("\\d*(\\.\\d*)?")) {
                    super.replace(fb, offset, length, text, attrs);
                }
            }
        });

        return campo;
    }


    // Cria campo de senha
    public static JPasswordField criaCampoSenha(String texto, int tamFonte, int largura, int altura) {
        JPasswordField novoCampoSenha = new JPasswordField(texto);
        novoCampoSenha.setFont(new Font("Arial", Font.PLAIN, tamFonte));
        novoCampoSenha.setPreferredSize(new Dimension(largura, altura));
        novoCampoSenha.setMaximumSize(new Dimension(largura, altura));
        novoCampoSenha.setAlignmentX(Component.CENTER_ALIGNMENT);

        return novoCampoSenha;
    }

    // Configura o size de um componente
    public static void configurarTamanho(JComponent componente, int largura, int altura) {
        componente.setPreferredSize(new Dimension(largura, altura));
        componente.setMaximumSize(new Dimension(largura, altura));
        componente.setMinimumSize(new Dimension(largura, altura));
    }

    // Configura um frame
    public static void configurarFrame(JFrame frame, String titulo, int largura, int altura) {
        frame.setTitle(titulo);
        frame.setSize(largura, altura);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
    }

    // Adiciona icone personalizado ao frame
    public static void iconePersonalizadoNoFrame(JFrame frame, String caminhoImg) {
        ImageIcon icone = new ImageIcon(caminhoImg);

        frame.setIconImage(icone.getImage());
    }


}
