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
 *   VIEW DO MENU DE CURSOS (ADMIN)
 */
public class CursosAdminView implements Observer{
    private Model model;
    private CursosAdminController controller;
    // Dados que serão passados para o controller
    private JPanel painelDoSistema;
    private JFrame systemFrame;
    // Event poderá ser nome de curso/botão clicado
    private String event;
    private String novoCurso;
    private String mensagem;


    /*
     *   INICIALIZADOR DA VIEW
     */
    public void init(Model model, JFrame systemFrame, JPanel painelDoSistema, String mensagem) {
        if (model != null && systemFrame != null && painelDoSistema != null && mensagem != null) {
            // Atribui model, frame e painel do sistema
            this.model = model;
            this.systemFrame = systemFrame;
            this.painelDoSistema = painelDoSistema;
            this.mensagem = mensagem;
            // Cria e inicializa o controlador da view
            controller = new CursosAdminController();
            controller.init(model, this);
            // Adiciona-se nos observadores do sistema
            model.attachObserver(this);
            // Chama a interface da CursosView
            menuCursos();
        }
    }


    /*
     *   INTERFACE GRÁFICA DO MENU DE CURSOS
     */
    public void menuCursos() {
        /*
         *   MENSAGEM DE ALERTA
         */
        if (mensagem.equals("Error")) {
            JOptionPane.showMessageDialog(systemFrame, "Não foi possível realizar a operação!");
        } else if (mensagem.equals("OK")) {
            JOptionPane.showMessageDialog(systemFrame, "Operação realizada com sucesso!");
        }


        /*
         *   LIMPA O PAINEL DO FRAME E CRIA BORDAS
         */
        SwingUtilitarios.resetarPainel(painelDoSistema);
        painelDoSistema.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));


        /*
         *   MENSAGEM DE BOAS VINDAS
         */
        JLabel mensagem = SwingUtilitarios.criaTextoNegrito(
                "Bem vindo " + model.getUsuarioAutenticadoNome() + "!",
                50
        );


        /*
         *   MENSAGEM "CURSOS:"
         */
        JLabel cursosMsg = SwingUtilitarios.criaTextoNegrito("Cursos:", 45);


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
         *   BOTÃO SAIR
         */
        // Cria painel do botão
        JPanel botaoPanel = SwingUtilitarios.criaPainelPersonalizado("BoxLayout.X", 350, 50);
        // Cria botão SAIR
        JButton botaoSair = SwingUtilitarios.criaBotao("SAIR", 15);
        // Implementa clique no botão
        botaoSair.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controller.handleEvent("Sair");
            }
        });
        // Cria botão ADICIONAR CURSO
        JButton botaoAdicionarCurso = SwingUtilitarios.criaBotao("ADICIONAR CURSO", 15);
        botaoAdicionarCurso.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                novoCurso = JOptionPane.showInputDialog(
                        null, "Digite o nome do novo curso:");
                controller.handleEvent("BotaoAdicionarCursoClicado");
            }
        });
        // Adiciona botão no painel
        botaoPanel.add(Box.createHorizontalGlue());
        botaoPanel.add(botaoSair);
        SwingUtilitarios.criaEspaco(botaoPanel, 10, 0);
        botaoPanel.add(botaoAdicionarCurso);
        botaoPanel.add(Box.createHorizontalGlue());


        /*
         *   ADICIONA COMPONENTES NO PAINEL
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
        model.detachObserver(this);
    }


    /*
     *   CHAMADO QUANDO OCORRE MUDANÇAS NA MODEL
     */
    public void update() {

    }


    /*
     *   ENVIA O NOME DO NOVO CURSO PARA O CONTROLADOR
     */
    public String getNovoCurso() {
        return novoCurso;
    }


    /*
     *   ENVIA O FRAME DO SISTEMA PARA O CONTROLADOR
     */
    public JFrame getSystemFrame() {
        return systemFrame;
    }


    /*
     *   ENVIA O PAINEL DO SISTEMA PARA O CONTROLADOR
     */
    public JPanel getPainelDoSistema() {
        return painelDoSistema;
    }
}
