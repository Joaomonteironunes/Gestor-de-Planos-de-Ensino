package View;

import Business.*;
import root.SwingUtilitarios;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


/*
 *   VIEW DO MENU DE REGISTRO DE USUARIO
 */
public class RegistroView implements Observer {
    private Model model;
    private RegistroController controller;
    // Dados que serão enviados para o controller
    private JFrame systemFrame;
    private JPanel painelDoSistema;
    private JTextField nomeField;
    private JTextField loginField;
    private JTextField matriculaField;
    private JPasswordField senhaField;
    private JCheckBox isProfessorCheckBox;


   /*
    *   INICIALIZADOR DA VIEW
    */
    public void init(Model model, JFrame systemFrame, JPanel painelDoSistema) {
        if (model != null && systemFrame != null && painelDoSistema != null) {
           this.model = model;
           this.systemFrame = systemFrame;
           this.painelDoSistema = painelDoSistema;
           controller = new RegistroController();
           controller.init(model, this);
           model.attachObserver(this);
           menuRegistro();
        }
    }


    /*
     *   INTERFACE GRÁFICA DO MENU DE REGISTRO
     */
    public void menuRegistro() {
        /*
         *  LIMPA O PAINEL DO SISTEMA
         */
        painelDoSistema.removeAll();
        painelDoSistema.setLayout(new BoxLayout(painelDoSistema, BoxLayout.Y_AXIS));
        painelDoSistema.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30)); // top, left, bottom, right
        painelDoSistema.setAlignmentX(Component.CENTER_ALIGNMENT);


        /*
         *   LOGO/NOME DA UNIVERSIDADE
         */
        ImageIcon originalIcon = new ImageIcon("src\\media\\ufclogo.png");
        Image imagemRedimensionada = originalIcon.getImage().getScaledInstance(400, 235, Image.SCALE_SMOOTH);
        ImageIcon iconRedimensionado = new ImageIcon (imagemRedimensionada);
        JLabel universidade = new JLabel(iconRedimensionado);
        universidade.setAlignmentX(Component.CENTER_ALIGNMENT);



        /*
         *   MENSAGEM "REGISTRO"
         */
        JLabel registroLabel = new JLabel("Menu de Registro:");
        registroLabel.setFont(new Font("Arial", Font.BOLD, 25));
        registroLabel.setAlignmentX(Component.CENTER_ALIGNMENT);



        /*
         *   CAMPO "NOME"
         */
        JPanel nomePanel = new JPanel();
        nomePanel.setLayout(new BoxLayout(nomePanel, BoxLayout.X_AXIS));
        nomePanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel nomeLabel = new JLabel("Nome:        ");
        nomeLabel.setFont(new Font("Arial", Font.BOLD, 18));
        nomeField = new JTextField();
        nomeField.setFont(new Font("Arial", Font.PLAIN, 15));
        nomeField.setPreferredSize(new Dimension(300, 30));
        nomeField.setMaximumSize(new Dimension(300, 30));
        nomeField.setFont(new Font("Arial", Font.PLAIN, 15));
        nomePanel.add(nomeLabel);
        nomePanel.add(Box.createRigidArea(new Dimension(10, 0)));
        nomePanel.add(nomeField);



        /*
         *   CAMPO "MATRÍCULA"
         */
        JPanel matriculaPanel = new JPanel();
        matriculaPanel.setLayout(new BoxLayout(matriculaPanel, BoxLayout.X_AXIS));
        matriculaPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel matriculaLabel = new JLabel("Matrícula:  ");
        matriculaLabel.setFont(new Font("Arial", Font.BOLD, 18));
        matriculaField = SwingUtilitarios.criaCampoNumerico(301, 30, "");
        matriculaPanel.add(matriculaLabel);
        matriculaPanel.add(Box.createRigidArea(new Dimension(10, 0)));
        matriculaPanel.add(matriculaField);



        /*
         *   CAMPO "LOGIN"
         */
        JPanel loginPanel = new JPanel();
        loginPanel.setLayout(new BoxLayout(loginPanel, BoxLayout.X_AXIS));
        loginPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel loginLabel = new JLabel("Login:        ");
        loginLabel.setFont(new Font("Arial", Font.BOLD, 18));
        loginField = new JTextField();
        loginField.setFont(new Font("Arial", Font.PLAIN, 15));
        loginField.setPreferredSize(new Dimension(300, 30));
        loginField.setMaximumSize(new Dimension(300, 30));
        loginPanel.add(loginLabel);
        loginPanel.add(Box.createRigidArea(new Dimension(10, 0)));
        loginPanel.add(loginField);



        /*
         *   CAMPO "SENHA"
         */
        JPanel senhaPanel = new JPanel();
        senhaPanel.setLayout(new BoxLayout(senhaPanel, BoxLayout.X_AXIS));
        senhaPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel senhaLabel = new JLabel("Senha:       ");
        senhaLabel.setFont(new Font("Arial", Font.BOLD, 18));
        senhaField = new JPasswordField();
        senhaField.setFont(new Font("Arial", Font.PLAIN, 15));
        senhaField.setPreferredSize(new Dimension(300, 30));
        senhaField.setMaximumSize(new Dimension(300, 30));
        senhaPanel.add(senhaLabel);
        senhaPanel.add(Box.createRigidArea(new Dimension(10, 0)));
        senhaPanel.add(senhaField);



        /*
         *   CHECKBOX "PROFESSOR?"
         */
        JPanel checkBoxPanel = new JPanel();
        checkBoxPanel.setLayout(new BoxLayout(checkBoxPanel, BoxLayout.X_AXIS));
        checkBoxPanel.setPreferredSize(new Dimension(200, 30));
        checkBoxPanel.setMaximumSize(new Dimension(200, 30));
        checkBoxPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        // CheckBox professor (sim / não)
        isProfessorCheckBox = new JCheckBox("Professor");
        isProfessorCheckBox.setFont(new Font("Arial", Font.BOLD, 13));
        isProfessorCheckBox.setAlignmentX(Component.CENTER_ALIGNMENT);
        checkBoxPanel.add(isProfessorCheckBox);



        /*
         *   PAINEL BOTÕES
         */
        JPanel botaoPanel = new JPanel();
        botaoPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));
        botaoPanel.setBorder(BorderFactory.createEmptyBorder(0,0, 0, 395));
        // Botão registrar
        JButton botaoRegistrar = new JButton("Registrar");
        botaoRegistrar.setFont(new Font("Arial", Font.PLAIN, 15));
        botaoRegistrar.addActionListener(new ActionListener() { // EVENTO DE CLICAR NO BOTÃO
            @Override
            public void actionPerformed(ActionEvent e) {
                controller.handleEvent("RegisterButtomClicked");
            }
        });
        // Painel botao voltar
        JPanel botaoVoltarPanel = new JPanel();
        botaoVoltarPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        botaoVoltarPanel.setBorder(BorderFactory.createEmptyBorder(0,5, 0, 0));
        // Botão voltar para tela inicial
        JButton botaoVoltar = new JButton("<");
        botaoVoltar.setFont(new Font("Arial", Font.BOLD, 15));
        botaoVoltar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controller.handleEvent("BackButtomClicked");
            }
        });
        // Botões adicionados ao painel de botões
        botaoPanel.add(botaoRegistrar);
        botaoVoltarPanel.add(botaoVoltar);


        /*
         *   ADICIONA COMPONENTES NO PAINEL DO SISTEMA
         */
        painelDoSistema.add(botaoVoltarPanel);
        painelDoSistema.add(Box.createRigidArea(new Dimension(0, 15)));
        painelDoSistema.add(universidade);
        painelDoSistema.add(Box.createRigidArea(new Dimension(0, 40)));
        painelDoSistema.add(registroLabel);
        painelDoSistema.add(Box.createRigidArea(new Dimension(0, 25)));
        painelDoSistema.add(nomePanel);
        painelDoSistema.add(Box.createRigidArea(new Dimension(0, 10)));
        painelDoSistema.add(matriculaPanel);
        painelDoSistema.add(Box.createRigidArea(new Dimension(0, 10)));
        painelDoSistema.add(loginPanel);
        painelDoSistema.add(Box.createRigidArea(new Dimension(0, 10)));
        painelDoSistema.add(senhaPanel);
        painelDoSistema.add(Box.createRigidArea(new Dimension(0, 10)));
        painelDoSistema.add(checkBoxPanel);
        painelDoSistema.add(Box.createRigidArea(new Dimension(0, 1)));
        painelDoSistema.add(botaoPanel);


        /*
         *   REVALIDA E REPINTA O PAINEL DO SISTEMA
         */
        painelDoSistema.revalidate();
        painelDoSistema.repaint();
        painelDoSistema.setVisible(true);
    }


    /*
     *   ENVIA DADOS PARA O CONTROLADOR
     */
    public String getNome() {
        return nomeField.getText();
    }
    public String getMatricula() {
        return matriculaField.getText();
    }
    public String getLogin() {
        return loginField.getText();
    }
    public String getSenha() {
        return new String(senhaField.getPassword());
    }
    public boolean getIsProfessor() {
        return isProfessorCheckBox.isSelected();
    }
    public JFrame getSystemFrame() {
        return systemFrame;
    }
    public JPanel getPainelDoSistema() {
        return painelDoSistema;
    }


    /*
     *   CHAMADO QUANDO OCORRE MUDANÇA NA MODEL
     */
    public void update() {

    }
}
