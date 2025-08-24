package View;

import Business.*;
import root.SwingUtilitarios;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;


/*
 *   VIEW DO MENU DA DISCIPLINA
 */
public class DisciplinaAlunoView implements Observer{
    private Model model;
    private DisciplinaAlunoController controller;
    // Dados recebidos da view
    private JFrame systemFrame;
    private JPanel painelDoSistema;
    private String curso;
    private String disciplina;
    // Event poderá ser um plano de ensino ou botão
    private String event;
    private String codPlano;


    /*
     *   INICIALIZADOR DA VIEW
     */
    public void init(Model model, JFrame systemFrame, JPanel painelDoSistema, String curso, String disciplina) {
        if (model != null && systemFrame != null && painelDoSistema != null && curso != null && disciplina != null) {
            // Atribui model, frame, painel, curso e disciplina do sistema
            this.model = model;
            this.systemFrame = systemFrame;
            this.painelDoSistema = painelDoSistema;
            this.curso = curso;
            this.disciplina = disciplina;
            // Cria e inicializa o controlador da view
            controller = new DisciplinaAlunoController();
            controller.init(model, this);
            // Adiciona=se nos observadores do sistema
            model.attachObserver(this);
            // Chama a interface da DisciplnaView
            menuDisciplina();
        }
    }


    /*
     *   INTERFACE GRÁFICA DO MENU DA DISCIPLINA
     */
    public void menuDisciplina() {
        /*
         *   LIMPA O PAINEL
         */
        SwingUtilitarios.resetarPainel(painelDoSistema);


        /*
         *   CABEÇALHO
         */
        // Criando Painel
        JPanel cabecalho = SwingUtilitarios.criaPainelPersonalizado("FlowLayout.L", 1900, 75);
        // Botão Voltar
        JButton botaoVoltar = SwingUtilitarios.criaBotaoVoltar();
        // Implementa clique no botão
        botaoVoltar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controller.handleEvent("BotaoVoltarClicado");
            }
        });
        // Nome da disciplina
        JLabel msgLabel = SwingUtilitarios.criaTexto("Menu da Disciplina", 50);
        // Adicionando no painel cabecalho
        cabecalho.add(botaoVoltar);
        SwingUtilitarios.criaEspaco(cabecalho, 10, 0);
        cabecalho.add(msgLabel);


        /*
         *   SUBPAINEL
         */
        // Criação do Painel
        JPanel subpainel = SwingUtilitarios.criaPainelPersonalizado(
                "BoxLayout.X",
                1900,
                1000
        );


        /*
         *   PAINEL RESUMO DA DISCIPLINA
         */
        // Criação do painel
        JPanel resumoDisciplina = SwingUtilitarios.criaPainelPersonalizado(
                "BoxLayout.Y",
                950,
                1000
        );
        // Nome do curso
        JLabel cursoLabel = SwingUtilitarios.criaTextoNegrito(
                "Curso: ",
                20
        );
        JTextField cursoField = SwingUtilitarios.criaCampoTextoNaoEditavel(
                curso,
                20,
                700,
                55
        );
        // Nome da disciplina
        JLabel disciplinaLabel = SwingUtilitarios.criaTextoNegrito(
                "Disciplina:",
                20
        );
        JTextField discipinaField = SwingUtilitarios.criaCampoTextoNaoEditavel(
                disciplina,
                20,
                700,
                55
        );
        // Carater da disciplina
        JLabel caraterLabel = SwingUtilitarios.criaTextoNegrito(
                "Caráter:",
                20
        );
        JTextField caraterField = SwingUtilitarios.criaCampoTextoNaoEditavel(
                model.getDisciplinaCarater(curso, disciplina),
                20,
                700,
                55
        );
        // Codigo da disciplina
        JLabel codigoLabel = SwingUtilitarios.criaTextoNegrito(
                "Código:",
                20
        );
        JTextField codigoField = SwingUtilitarios.criaCampoTextoNaoEditavel(
                model.getDisciplinaCodigo(curso, disciplina),
                20,
                700,
                55
        );
        // Carga Horária da Disciplina
        JLabel cargaLabel = SwingUtilitarios.criaTextoNegrito(
                "Carga Horária:",
                20
        );
        JTextField cargaField = SwingUtilitarios.criaCampoTextoNaoEditavel(
                model.getDisciplinaCargaTotal(curso, disciplina) + "h",
                20,
                700,
                55
        );
        // Lista de Professores
        JLabel professoresLabel = SwingUtilitarios.criaTextoNegrito(
                "Professores:",
                20
        );
        JScrollPane listaProfessores = SwingUtilitarios.criaListaScrollPane(
                model.getDisciplinaProfessores(curso, disciplina),
                700,
                700
        );
        // Lista de Pre Requisitos
        JLabel preRequisitosLabel = SwingUtilitarios.criaTextoNegrito(
                "Pré Requisitos:",
                20
        );
        JScrollPane listaPreRequisitos = SwingUtilitarios.criaListaScrollPane(
                model.getDisciplinaPreRequisitos(curso, disciplina),
                700,
                700
        );
        // Adicionando ao subpainel Resumo da disciplina
        resumoDisciplina.add(cursoLabel);
        SwingUtilitarios.criaEspaco(resumoDisciplina, 0, 5);
        resumoDisciplina.add(cursoField);
        SwingUtilitarios.criaEspaco(resumoDisciplina, 0, 15);
        resumoDisciplina.add(disciplinaLabel);
        SwingUtilitarios.criaEspaco(resumoDisciplina, 0, 5);
        resumoDisciplina.add(discipinaField);
        SwingUtilitarios.criaEspaco(resumoDisciplina, 0, 15);
        resumoDisciplina.add(codigoLabel);
        SwingUtilitarios.criaEspaco(resumoDisciplina, 0, 5);
        resumoDisciplina.add(codigoField);
        SwingUtilitarios.criaEspaco(resumoDisciplina, 0, 15);
        resumoDisciplina.add(caraterLabel);
        SwingUtilitarios.criaEspaco(resumoDisciplina, 0, 5);
        resumoDisciplina.add(caraterField);
        SwingUtilitarios.criaEspaco(resumoDisciplina, 0, 15);
        resumoDisciplina.add(cargaLabel);
        SwingUtilitarios.criaEspaco(resumoDisciplina, 0, 5);
        resumoDisciplina.add(cargaField);
        SwingUtilitarios.criaEspaco(resumoDisciplina, 0, 15);
        resumoDisciplina.add(professoresLabel);
        SwingUtilitarios.criaEspaco(resumoDisciplina, 0, 5);
        resumoDisciplina.add(listaProfessores);
        SwingUtilitarios.criaEspaco(resumoDisciplina, 0, 15);
        resumoDisciplina.add(preRequisitosLabel);
        SwingUtilitarios.criaEspaco(resumoDisciplina, 0, 5);
        resumoDisciplina.add(listaPreRequisitos);


        /*
         *   PAINEL DOS PLANOS DE ENSINO
         */
        // Criação do painel
        JPanel planosDeEnsino = SwingUtilitarios.criaPainelPersonalizado(
                "BoxLayout.Y",
                950,
                700
        );
        planosDeEnsino.setBorder(BorderFactory.createEmptyBorder(0, 300, 0, 0));
        // LABEL "Planos de Ensino:"
        JLabel planosDeEnsinoLabel = SwingUtilitarios.criaTextoNegrito("Planos de Ensino Disponíveis", 30);
        // Lista de planos de ensino
        JList<String> listaPlanos = SwingUtilitarios.criaLista(model.getDisciplinaPlanosDeEnsino(curso, disciplina), 25);
        // Implementa duplo clique na lista
        listaPlanos.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int index = listaPlanos.locationToIndex(e.getPoint());
                    if (index >= 0) {
                        event = listaPlanos.getModel().getElementAt(index);
                        codPlano = event;
                        controller.handleEvent("AcessarPlano");
                    }
                }
            }
        });
        // Aplica um JScrollPane na lista
        JScrollPane scrollPlanos = SwingUtilitarios.aplicaScrollPaneLista(listaPlanos, 900, 700);
        // Adicionando no subpainel planos de ensino
        planosDeEnsino.add(planosDeEnsinoLabel);
        SwingUtilitarios.criaEspaco(planosDeEnsino, 0, 5);
        planosDeEnsino.add(scrollPlanos);


        /*
         *   ADICIONA SUBPAINEIS NO SUBPAINEL PRINCIPAL
         */
        subpainel.add(resumoDisciplina);
        SwingUtilitarios.criaEspaco(subpainel, 5, 0);
        subpainel.add(planosDeEnsino);


        /*
         *   ADICIONA SUBPAINEL PRINCIPAL NO PAINEL DO SISTEMA
         */
        painelDoSistema.add(cabecalho);
        SwingUtilitarios.criaEspaco(painelDoSistema, 0, 50);
        painelDoSistema.add(subpainel);
        SwingUtilitarios.criaEspaco(painelDoSistema, 0, 5);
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
     *   ENVIA CÓDIGO DO PLANO DE ENSINO PARA O CONTROLADOR
     */
    public String getCodPlano() {
        return codPlano;
    }


    /*
     *   ENVIA O FRAME PARA O CONTROLADOR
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


    /*
     *   ENVIA O CURSO ACESSADO PARA O CONTROLADOR
     */
    public String getCurso() {
        return curso;
    }


    /*
     *   ENVIA A DISCIPLINA ACESSADA PARA O CONTROLADOR
     */
    public String getDisciplina() {
        return disciplina;
    }
}

