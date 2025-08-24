package View;

import Business.*;
import root.SwingUtilitarios;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;


/*
 *    VIEW do MENU CURSOS
 */
public class CursosView implements Observer{
    private Model model;
    private CursosController controller;
    // Dados que serão passados para o controller
    private JPanel painelDoSistema;
    private JFrame systemFrame;
    // Event poderá ser nome de curso/botão clicado
    private String event;


    /*
     *    Inicializador da VIEW
     */
    public void init(Model model, JFrame systemFrame, JPanel painelDoSistema) {
        if (model != null && systemFrame != null && painelDoSistema != null) {
            // Atribui model, frame e painel do sistema
            this.model = model;
            this.systemFrame = systemFrame;
            this.painelDoSistema = painelDoSistema;
            // Cria e inicializa o controlador da view
            controller = new CursosController();
            controller.init(model, this);
            // Adiciona-se nos observadores do sistema
            model.attachObserver(this);
            // Chama a interface da CursosView
            menuCursos();
        }
    }


    /*
     *    Interface da VIEW
     */
    public void menuCursos() {
        /*
         *    Limpa o PAINEL do sistema e cria BORDAS
         */
        SwingUtilitarios.resetarPainel(painelDoSistema);
        painelDoSistema.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));


        /*
         *   Mensagem de BOAS VINDAS ao Usuário
         */
        JLabel mensagem = SwingUtilitarios.criaTextoNegrito(
                "Bem vindo " + model.getUsuarioAutenticadoNome() + "!",
                50
        );


        /*
         *    Mensagem "CURSOS:"
         */
        JLabel cursosMsg = SwingUtilitarios.criaTextoNegrito("Cursos:", 30);


        /*
         *   LISTA DE CURSOS
         */
        // Cria a lista
        JList<String> listaCursos = SwingUtilitarios.criaListaKeySet(model.getUniversidade().getCursos().keySet());
        // Implementa o clique dupla na lista
        listaCursos.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int index = listaCursos.locationToIndex(e.getPoint());
                    if (index >= 0) {
                        event = (String) listaCursos.getModel().getElementAt(index);
                        controller.handleEvent(event);
                    }
                }
            }
        });
        // Transforma a lista em um scrollPanel
        JScrollPane scrollPaneCursos = SwingUtilitarios.aplicaScrollPaneLista(listaCursos, 400, 500);


        /*
         *    BOTÃO SAIR
         */
        // Cria painel do botão
        JPanel botaoPanel = SwingUtilitarios.criaPainelPersonalizado("BoxLayout.X", 100, 50);
        // Cria botão
        JButton botaoSair = SwingUtilitarios.criaBotao("SAIR", 15);
        // Implementa clique no botão
        botaoSair.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controller.handleEvent("Sair");
            }
        });
        // Adiciona botão no painel
        botaoPanel.add(botaoSair);


        /*
         *    Adiciona componentes no PAINEL
         */
        painelDoSistema.add(mensagem);
        painelDoSistema.add(Box.createRigidArea(new Dimension(0, 70)));
        painelDoSistema.add(cursosMsg);
        painelDoSistema.add(Box.createRigidArea(new Dimension(0, 25)));
        painelDoSistema.add(scrollPaneCursos);
        painelDoSistema.add(Box.createRigidArea(new Dimension(0, 15)));
        painelDoSistema.add(botaoPanel);
        painelDoSistema.revalidate();
        painelDoSistema.repaint();
        painelDoSistema.setVisible(true);
    }


    /*
     *   Chamado quando ocorre mudanças na MODEL
     */
    public void update() {

    }


    /*
     *   Envia o FRAME para o CONTROLADOR
     */
    public JFrame getSystemFrame() {
        return systemFrame;
    }


    /*
     *   Envia o PAINEL do sistema para o CONTROLADOR
     */
    public JPanel getPainelDoSistema() {
        return painelDoSistema;
    }
}
