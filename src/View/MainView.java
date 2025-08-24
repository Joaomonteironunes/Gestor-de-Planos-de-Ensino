package View;

import Business.*;
import root.SwingUtilitarios;
import javax.swing.*;
import java.awt.event.*;


/*
 *   VIEW da Tela Inicial
 */
public class MainView implements Observer{
    private Model model;
    private MainController controller;
    private String mensagem;
    // Dados que serão enviados para o controlador da view
    private JFrame systemFrame;
    private JPanel painelDoSistema;
    private JTextField loginField;
    private JPasswordField senhaField;


    /*
     *   Inicializador da VIEW
     */
    public void init(Model model, JFrame systemFrame, JPanel painelDoSistema, String mensagem) {
        if(model != null && systemFrame != null && painelDoSistema != null && mensagem != null) {
            // Atribui a model, frame e painel do sistema
            this.model = model;
            this.systemFrame = systemFrame;
            this.painelDoSistema = painelDoSistema;
            this.mensagem = mensagem;

            // Cria e inicializa o controlador da view
            controller = new MainController();
            controller.init(model, this);

            // Adiciona-se aos observadores do sistema
            model.attachObserver(this);

            // Chama a interface da MainView
            menuPrincipal();
        }
    }


    /*
     *   Interface Gráfica da VIEW
     */
    public void menuPrincipal() {
        /*
         *   MOSTRA AVISO NA TELA
         */
        if (mensagem.equals("Error")) {
            JOptionPane.showMessageDialog(systemFrame, "Não foi possível realizar a operação!");
        } else if (mensagem.equals("OK")){
            JOptionPane.showMessageDialog(systemFrame, "Operação realizada com êxito!");
        } else if (mensagem.equals("InvalidUserOrPass")) {
            JOptionPane.showMessageDialog(systemFrame, "Login e/ou Senha incorretos, tente novamente!");
        }


        /*
         *   Configuração do FRAME do sistema
         */
        SwingUtilitarios.configurarFrame(systemFrame, "GESTOR DE PLANOS DE ENSINO", 1920, 1080);
        SwingUtilitarios.iconePersonalizadoNoFrame(systemFrame, "src\\media\\sistemaicon.png");


        /*
         *   Limpa PAINEL do sistema e cria Bordar
         */
        SwingUtilitarios.resetarPainel(painelDoSistema);
        painelDoSistema.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));


        /*
         *   Nome/Logo da Universidade
         */
        JLabel universidadeLogo = SwingUtilitarios.criaImagem(
                "src\\media\\ufclogo.png",
                400, 235
        );
        JLabel universidadeNome = SwingUtilitarios.criaTextoNegrito(model.getUniversidadeNome(), 45);


        /*
         *   MENSAGEM de boas vindas
         */
        JLabel mensagem = SwingUtilitarios.criaTextoNegrito("Bem vindo ao gestor de Planos de Ensino!!", 20);


        /*
         *   PAINEL LOGIN
         */
        //Painel para o campo login
        JPanel painelLogin = SwingUtilitarios.criaPainelPersonalizado("BoxLayout.Y", 300, 70);
        // Label "LOGIN" com fonte negrito
        JLabel loginLabel = SwingUtilitarios.criaTextoNegrito("LOGIN", 18);
        SwingUtilitarios.configurarTamanho(loginLabel, 75, 30);
        // Campo para digitar login
        loginField = SwingUtilitarios.criaCampoTexto("", 18, 175, 30);
        // Adiciona os componentes no painel
        painelLogin.add(loginLabel);
        painelLogin.add(loginField);


        /*
         *   PAINEL SENHA
         */
        // Painel para o campo de senha
        JPanel painelSenha = SwingUtilitarios.criaPainelPersonalizado("BoxLayout.Y", 300, 70);
        // Label "SENHA" com fonte negrito
        JLabel senhaLabel = SwingUtilitarios.criaTextoNegrito("SENHA", 18);
        SwingUtilitarios.configurarTamanho(senhaLabel, 75, 30);
        // Campo para digitar a senha
        senhaField = SwingUtilitarios.criaCampoSenha("", 18, 175, 30);
        // Adiciona componentes no painel
        painelSenha.add(senhaLabel);
        painelSenha.add(senhaField);


        /*
         *   BOTÕES LOGIN / REGISTRAR
         */
        // Botões: Login e Registrar
        JPanel botoesPainel = SwingUtilitarios.criaPainelPersonalizado("BoxLayout.X", 500, 70);
        // Espaço à esquerda
        SwingUtilitarios.criaEspaco(botoesPainel, 100, 0);
        // Botão Login
        JButton loginBotao = SwingUtilitarios.criaBotao("LOGIN", 15);
        SwingUtilitarios.configurarTamanho(loginBotao, 150, 30);
        // Implementa o clique do botão
        loginBotao.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controller.handleEvent("Login");
            }
        });
        // Botão Registrar
        JButton registrarBotao = SwingUtilitarios.criaBotao("REGISTRAR", 15);
        SwingUtilitarios.configurarTamanho(registrarBotao, 150, 30);
        // Implementa o clique do botão
        registrarBotao.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Chama o controlador para tomada de decisão
                controller.handleEvent("Registrar");
            }
        });
        // Adiciona os botões ao painel com espaçamento entre eles
        botoesPainel.add(loginBotao);
        SwingUtilitarios.criaEspaco(botoesPainel, 15, 0);
        botoesPainel.add(registrarBotao);


        /*
         *    Adiciona SUBPAINÉIS / COMPONENTES no PAINEL do Sistema
         */
        //painelDoSistema.add(new JLabel("Logado: " +model.getUsuarioAutenticadoLogin()));
        SwingUtilitarios.criaEspaco(painelDoSistema, 0, 100);
        painelDoSistema.add(universidadeLogo);
        SwingUtilitarios.criaEspaco(painelDoSistema, 0, 50);
        painelDoSistema.add(mensagem);
        SwingUtilitarios.criaEspaco(painelDoSistema, 0, 40);
        painelDoSistema.add(painelLogin);
        SwingUtilitarios.criaEspaco(painelDoSistema, 0, 10);
        painelDoSistema.add(painelSenha);
        SwingUtilitarios.criaEspaco(painelDoSistema, 0, 15);
        painelDoSistema.add(botoesPainel);


        /*
         *    VARREDURA / RECONSTRUÇÃO do PAINEL do Sistema
         */
        painelDoSistema.revalidate();
        painelDoSistema.repaint();
        painelDoSistema.setVisible(true);


        /*
         *   CONFIGURA FRAME DO SISTEMA
         */
        systemFrame.setContentPane(painelDoSistema);
        systemFrame.setVisible(true);
    }


    /*
     *   Chamado quando ocorre mudança na MODEL
     */
    public void update() {

    }


    /*
     *   Envia FRAME para o controlador
     */
    public JFrame getSystemFrame() {
        return systemFrame;
    }


    /*
     *   Envia PAINEL do sistema para o controlador
     */
    public JPanel getPainelDoSistema() {
        return painelDoSistema;
    }


    /*
     *    Envia LOGIN para o controlador
     */
    public String getLoginField() {
        return loginField.getText();
    }


    /*
     *    Envia SENHA para o controlador
     */
    public String getSenhaField() {
        return new String(senhaField.getPassword());
    }
}
