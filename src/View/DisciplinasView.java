package View;

import Business.*;
import root.SwingUtilitarios;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;


/*
 *    VIEW DO MENU DISCIPLINAS
 */
public class DisciplinasView implements Observer {
    private Model model;
    private DisciplinasController controller;
    // Dados que serão enviados para o controller
    private JFrame systemFrame;
    private JPanel painelDoSistema;
    private String curso;



    /*
     *    INICIALIZADOR DA VIEW
     */
    public void init(Model model, JFrame systemFrame, JPanel painelDoSistema, String nomeCurso) {
        if (model != null && systemFrame != null && painelDoSistema != null && nomeCurso != null) {
            // Atribui model, frame e painel do sistema e Nome do curso
            this.model = model;
            this.systemFrame = systemFrame;
            this.painelDoSistema = painelDoSistema;
            this.curso = nomeCurso;

            // Cria e inicializa o controlador da view
            controller = new DisciplinasController();
            controller.init(model, this);

            // Adiciona-se nos observadores do sistema
            model.attachObserver(this);

            // Chama a interface da DisciplinasView
            menuDisciplinas();
        }
    }



    /*
     *    INTERFACE GRÁFICA DA VIEW
     */
    public void menuDisciplinas() {
        /*
         *    LIMPA O PAINEL DO SISTEMA E CRIA BORDAS
         */
        SwingUtilitarios.resetarPainel(painelDoSistema);
        painelDoSistema.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));


        /*
         *   NOME DO CURSO
         */
        JLabel cursoNome = SwingUtilitarios.criaTextoNegrito(curso, 50);


        /*
         *   MENSAGEM "DISCIPLINAS:"
         */
        JLabel msgDisciplinas = SwingUtilitarios.criaTextoNegrito("Disciplinas:", 35);


        /*
         *   LISTA DE DISCIPLINAS
         */
        // Lista
        JList<String> listaDisciplinas = SwingUtilitarios.criaLista(
                model.getUniversidade().getCursos().get(curso).getListDisciplinas(),
                20
        );
        //Implementa o duplo clique na lista
        listaDisciplinas.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int index = listaDisciplinas.locationToIndex(e.getPoint());
                    if (index >= 0) {
                        String event = listaDisciplinas.getModel().getElementAt(index);
                        controller.handleEvent(event);
                    }
                }
            }
        });
        // Transforma a lista em um scrollPanel
        JScrollPane scrollPaneDisciplinas = SwingUtilitarios.aplicaScrollPaneLista(listaDisciplinas, 400, 500);


        /*
         *   BOTÃO VOLTAR
         */
        // Cria o painel do botão
        JPanel botaoPanel = SwingUtilitarios.criaPainelPersonalizado("FlowLayout.L", 1900, 50);
        // Cria o botão Voltar
        JButton botaoVoltar = SwingUtilitarios.criaBotaoVoltar();
        // Implementa o clique no botão
        botaoVoltar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controller.handleEvent("BotaoVoltarClicado");
            }
        });
        // Adiciona o botão no painel
        botaoPanel.add(botaoVoltar);


        /*
         *   ADICIONA COMPONENTES NO PAINEL DO SISTEMA
         */
        painelDoSistema.add(botaoPanel);
        SwingUtilitarios.criaEspaco(painelDoSistema, 0, 10);
        painelDoSistema.add(cursoNome);
        SwingUtilitarios.criaEspaco(painelDoSistema, 0, 20);
        painelDoSistema.add(msgDisciplinas);
        SwingUtilitarios.criaEspaco(painelDoSistema, 0, 10);
        painelDoSistema.add(scrollPaneDisciplinas);
        painelDoSistema.revalidate();
        painelDoSistema.repaint();
        painelDoSistema.setVisible(true);
    }


    /*
     *   CHAMADO QUANDO OCORRE MUDANÇAS NA MODEL
     */
    public void update() {

    }


    /*
     *   ENVIA O FRAME PARA O CONTROLADOR DA VIEW
     */
    public JFrame getSystemFrame() {
        return systemFrame;
    }


    /*
     *   ENVIA O PAINEL DO SISTEMA PARA O CONTROLADOR DA VIEW
     */
    public JPanel getPainelDoSistema() {
        return painelDoSistema;
    }


    /*
     *   ENVIA O CURSO ACESSADO PARA O CONTROLADOR DA VIEW
     */
    public String getCurso() {
        return curso;
    }
}
