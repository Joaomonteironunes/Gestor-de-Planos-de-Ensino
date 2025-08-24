package View;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Objects;

import Business.*;
import root.SwingUtilitarios;


/*
 *  VIEW DO MENU DE NOVA DISCIPLINA
 */
public class NovaDisciplinaView implements Observer {
    private Model model;
    private NovaDisciplinaController controller;
    // SERÃO ENVIADOS PARA O CONTROLLER
    private JFrame systemFrame;
    private JPanel painelDoSistema;
    private JTextField unidadeField;
    private String curso; // já vem do controlador
    private JTextField estruturaCurricularField;
    private JTextField nomeField;
    private JTextField codigoField;
    private String carater;
    private String regime;
    private JTextField cargaTeorica;
    private JTextField cargaPratica;
    private JTextField cargaEaD;
    private JTextField cargaExtensao;

    // BOTÕES DO CARÁTER
    private ButtonGroup caraterGroup;
    private JRadioButton obrigatoriaBotao;
    private JRadioButton optativaBotao;

    // BOTÕES DO REGIME
    private ButtonGroup regimeGroup;
    private JRadioButton semestralBotao;
    private JRadioButton anualBotao;
    private JRadioButton modularBotao;

    private JList<String> preRequisitos;
    private JList<String> coRequisitos;
    private JList<String> equivalencias;

    private JTextArea justificativa;
    private JTextArea ementa;
    private JTextArea objetivos;
    private JTextArea bibliografia;


    /*
     *   INICIALIZADOR DA VIEW
     */
    public void init(Model model, JFrame systemFrame, JPanel painelDoSistema, String curso) {
        if (model != null && systemFrame != null && painelDoSistema != null && curso != null) {
            this.model = model;
            this.systemFrame = systemFrame;
            this.painelDoSistema = painelDoSistema;
            this.curso = curso;
            this.controller = new NovaDisciplinaController();
            controller.init(model, this);
            model.attachObserver(this);
            menuNovaDisciplina();
        }
    }


    /*
     *  INTERFACE GRÁFICA DO MENU DE NOVA DISCIPLINA
     */
    public void menuNovaDisciplina() {
        /*
         *   RESETA O PAINEL
         */
        SwingUtilitarios.resetarPainel(painelDoSistema);


        /*
         *   CABEÇALHO
         */
        JPanel cabecalho = SwingUtilitarios.criaPainelPersonalizado("FlowLayout.L", 1900, 50);
        // Botão Voltar
        JButton botaoVoltar = SwingUtilitarios.criaBotaoVoltar();
        botaoVoltar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controller.handleEvent("BotaoVoltarClicado");
            }
        });
        // Mensagem "Nova disciplina"
        JLabel mensagemInformativa = SwingUtilitarios.criaTextoNegrito("NOVA DISCIPLINA", 30);
        // Adicionando componentes no cabeçalho
        cabecalho.add(botaoVoltar);
        SwingUtilitarios.criaEspaco(cabecalho, 15, 0);
        cabecalho.add(mensagemInformativa);


        /*
         *   PAINEL DE COMPONENTES DA DISCIPLINA
         */
        JPanel componentesDisciplina = SwingUtilitarios.criaPainelPersonalizado("BoxLayout.X", 1900, 600);


        /*
         *   PAINEL DO BOTÃO DE REGISTRAR DISCIPLINA
         */
        JPanel botaoCadastrarDisciplinaPanel = SwingUtilitarios.criaPainelPersonalizado("FlowLayout.R", 1840, 50);


        /*
         * GRADE 1
         */
        JPanel grade1 = SwingUtilitarios.criaPainelPersonalizado("BoxLayout.X", 900, 600);
        // Subgrade 1.1
        JPanel subgrade11 = SwingUtilitarios.criaPainelPersonalizado("BoxLayout.Y", 450, 600);
        // Subgrade 1.2
        JPanel subgrade12 = SwingUtilitarios.criaPainelPersonalizado("BoxLayout.Y", 450, 600);



        // SUBGRADE 1.1
        JLabel nomeRotulo = SwingUtilitarios.criaTextoNegrito("Nome:", 15);
        nomeField = SwingUtilitarios.criaCampoTexto("", 20, 400, 30);
        JLabel unidadeRotulo = SwingUtilitarios.criaTextoNegrito("Unidade:", 15);
        unidadeField = SwingUtilitarios.criaCampoTexto("", 20, 300, 30);
        JLabel estruturaCurricularRotulo = SwingUtilitarios.criaTextoNegrito("Estrutura Curricular:", 15);
        estruturaCurricularField = SwingUtilitarios.criaCampoNumericoComPonto(100, 30, 15, "");
        JLabel codigoRotulo = SwingUtilitarios.criaTextoNegrito("Código:", 15);
        codigoField = SwingUtilitarios.criaCampoTexto("", 20, 250, 30);
        JLabel cargaTeoricaRotulo = SwingUtilitarios.criaTextoNegrito("Carga Teórica:", 15);
        cargaTeorica = SwingUtilitarios.criaCampoNumerico(30, 20, "");
        JLabel cargaPraticaRotulo = SwingUtilitarios.criaTextoNegrito("Carga Prática:", 15);
        cargaPratica = SwingUtilitarios.criaCampoNumerico(30, 20, "");
        JLabel cargaEadRotulo = SwingUtilitarios.criaTextoNegrito("Carga EaD:", 15);
        cargaEaD = SwingUtilitarios.criaCampoNumerico(30, 20, "");
        JLabel cargaExtensaoRotulo = SwingUtilitarios.criaTextoNegrito("Carga Extensão:", 15);
        cargaExtensao = SwingUtilitarios.criaCampoNumerico(30, 20, "");

        subgrade11.add(nomeRotulo);
        SwingUtilitarios.criaEspaco(subgrade11, 0, 5);
        subgrade11.add(nomeField);
        SwingUtilitarios.criaEspaco(subgrade11, 0, 15);
        subgrade11.add(unidadeRotulo);
        SwingUtilitarios.criaEspaco(subgrade11, 0, 5);
        subgrade11.add(unidadeField);
        SwingUtilitarios.criaEspaco(subgrade11, 0, 15);
        subgrade11.add(estruturaCurricularRotulo);
        SwingUtilitarios.criaEspaco(subgrade11, 0, 5);
        subgrade11.add(estruturaCurricularField);
        SwingUtilitarios.criaEspaco(subgrade11, 0, 15);
        subgrade11.add(codigoRotulo);
        SwingUtilitarios.criaEspaco(subgrade11, 0, 5);
        subgrade11.add(codigoField);
        SwingUtilitarios.criaEspaco(subgrade11, 0, 15);
        subgrade11.add(cargaTeoricaRotulo);
        SwingUtilitarios.criaEspaco(subgrade11, 0, 5);
        subgrade11.add(cargaTeorica);
        SwingUtilitarios.criaEspaco(subgrade11, 0, 15);
        subgrade11.add(cargaPraticaRotulo);
        SwingUtilitarios.criaEspaco(subgrade11, 0, 5);
        subgrade11.add(cargaPratica);
        SwingUtilitarios.criaEspaco(subgrade11, 0, 15);
        subgrade11.add(cargaEadRotulo);
        SwingUtilitarios.criaEspaco(subgrade11, 0, 5);
        subgrade11.add(cargaEaD);
        SwingUtilitarios.criaEspaco(subgrade11, 0, 15);
        subgrade11.add(cargaExtensaoRotulo);
        SwingUtilitarios.criaEspaco(subgrade11, 0, 5);
        subgrade11.add(cargaExtensao);
        subgrade11.add(Box.createVerticalGlue());


        // SUBGRADE 1.2
        JLabel caraterRotulo = SwingUtilitarios.criaTextoNegrito("Caráter da Disciplina:", 15);
        caraterGroup = new ButtonGroup();
        obrigatoriaBotao = SwingUtilitarios.criaBotaoRedondo("Obrigatória", 15);
        optativaBotao = SwingUtilitarios.criaBotaoRedondo("Optativa", 15);
        caraterGroup.add(obrigatoriaBotao);
        caraterGroup.add(optativaBotao);

        JLabel regimeRotulo = SwingUtilitarios.criaTextoNegrito("Regime da Disciplina:", 15);
        regimeGroup = new ButtonGroup();
        semestralBotao = SwingUtilitarios.criaBotaoRedondo("Semestral", 15);
        anualBotao = SwingUtilitarios.criaBotaoRedondo("Anual", 15);
        modularBotao = SwingUtilitarios.criaBotaoRedondo("Modular", 15);
        regimeGroup.add(semestralBotao);
        regimeGroup.add(anualBotao);
        regimeGroup.add(modularBotao);

        JLabel preRequisitosRotulo = SwingUtilitarios.criaTextoNegrito("Pré Requisitos:", 15);
        preRequisitos = SwingUtilitarios.criaListaSelecaoMultipla(
                new ArrayList<String>(model.getUniversidade().getCursos().get(curso).getListDisciplinas()), 15);
        JScrollPane scrollPreReq = SwingUtilitarios.aplicaScrollPane(preRequisitos, 300, 100);

        JLabel coRequisitosRotulo = SwingUtilitarios.criaTextoNegrito("Co Requisitos:", 15);
        coRequisitos = SwingUtilitarios.criaListaSelecaoMultipla(
                new ArrayList<String>(model.getUniversidade().getCursos().get(curso).getListDisciplinas()), 15);
        JScrollPane scrollCoReq = SwingUtilitarios.aplicaScrollPane(coRequisitos, 300, 100);

        JLabel equivalenciasRotulo = SwingUtilitarios.criaTextoNegrito("Equivalâncias:", 15);
        equivalencias = SwingUtilitarios.criaListaSelecaoMultipla(
                new ArrayList<String>(model.getUniversidade().getCursos().get(curso).getListDisciplinas()), 15);
        JScrollPane scrollEquivalencias = SwingUtilitarios.aplicaScrollPane(equivalencias, 300, 100);

        subgrade12.add(Box.createVerticalGlue());
        subgrade12.add(caraterRotulo);
        subgrade12.add(obrigatoriaBotao);
        subgrade12.add(optativaBotao);
        SwingUtilitarios.criaEspaco(subgrade12, 0 , 15);
        subgrade12.add(regimeRotulo);
        subgrade12.add(semestralBotao);
        subgrade12.add(anualBotao);
        subgrade12.add(modularBotao);
        SwingUtilitarios.criaEspaco(subgrade12, 0 , 15);
        subgrade12.add(preRequisitosRotulo);
        subgrade12.add(scrollPreReq);
        SwingUtilitarios.criaEspaco(subgrade12, 0 , 15);
        subgrade12.add(coRequisitosRotulo);
        subgrade12.add(scrollCoReq);
        SwingUtilitarios.criaEspaco(subgrade12, 0 , 15);
        subgrade12.add(equivalenciasRotulo);
        subgrade12.add(scrollEquivalencias);
        subgrade12.add(Box.createVerticalGlue());

        // ADICIONANDO GRADE11 E GRADE12 NA GRADE 1
        grade1.add(subgrade11);
        SwingUtilitarios.criaEspaco(grade1, 10, 0);
        grade1.add(subgrade12);




        // GRADE 2
        JPanel grade2 = SwingUtilitarios.criaPainelPersonalizado("BoxLayout.X", 900, 600);

        // SUBGRADE 2.1
        JPanel subgrade21 = SwingUtilitarios.criaPainelPersonalizado("BoxLayout.Y", 450, 600);

        JLabel justificativaRotulo = SwingUtilitarios.criaTextoNegrito("Justificativa:", 25);
        justificativa = SwingUtilitarios.criaAreaTextoNoSizeEditable("", 15);
        JScrollPane scrollJustificativa = SwingUtilitarios.aplicaScrollPane(justificativa, 400, 200);

        JLabel ementaRotulo = SwingUtilitarios.criaTextoNegrito("Ementa:", 25);
        ementa = SwingUtilitarios.criaAreaTextoNoSizeEditable("", 15);
        JScrollPane scrollEmenta = SwingUtilitarios.aplicaScrollPane(ementa, 400, 200);

        // ADICIONANDO NA SUBGRADE 2.1
        subgrade21.add(Box.createVerticalGlue());
        subgrade21.add(justificativaRotulo);
        subgrade21.add(scrollJustificativa);
        SwingUtilitarios.criaEspaco(subgrade21, 0, 15);
        subgrade21.add(ementaRotulo);
        subgrade21.add(scrollEmenta);
        subgrade21.add(Box.createVerticalGlue());


        // SUBGRADE 2.2
        JPanel subgrade22 = SwingUtilitarios.criaPainelPersonalizado("BoxLayout.Y", 450, 600);

        JLabel objetivosRotulo = SwingUtilitarios.criaTextoNegrito("Objetivos:", 25);
        objetivos = SwingUtilitarios.criaAreaTextoNoSizeEditable("", 15);
        JScrollPane scrollObjetivos = SwingUtilitarios.aplicaScrollPane(objetivos, 400, 200);

        JLabel bibliografiaRotulo = SwingUtilitarios.criaTextoNegrito("Bibliografia:", 25);
        bibliografia = SwingUtilitarios.criaAreaTextoNoSizeEditable("", 15);
        JScrollPane scrollBibliografia = SwingUtilitarios.aplicaScrollPane(bibliografia, 400, 200);

        // ADICIONANDO NA SUBGRADE 2.2
        subgrade22.add(Box.createVerticalGlue());
        subgrade22.add(objetivosRotulo);
        subgrade22.add(scrollObjetivos);
        SwingUtilitarios.criaEspaco(subgrade22, 0, 15);
        subgrade22.add(bibliografiaRotulo);
        subgrade22.add(scrollBibliografia);
        subgrade22.add(Box.createVerticalGlue());


        // ADICIONANDO GRADE 2.1 E GRADE 2.2 NA GRADE 2
        grade2.add(subgrade21);
        grade2.add(subgrade22);



        // ADICIONANDO GRADE 1 E GRADE 2 NO PAINEL DOS COMPONENTES DO SISTEMA
        componentesDisciplina.add(Box.createHorizontalGlue());
        componentesDisciplina.add(grade1);
        SwingUtilitarios.criaEspaco(componentesDisciplina, 20, 0);
        componentesDisciplina.add(grade2);
        componentesDisciplina.add(Box.createHorizontalGlue());

        JButton botaoRegistrarDisciplina = SwingUtilitarios.criaBotao("CADASTRAR DISCIPLINA", 15);
        botaoCadastrarDisciplinaPanel.add(botaoRegistrarDisciplina);
        botaoRegistrarDisciplina.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (todosCamposPreenchidos()) {
                    controller.handleEvent("BotaoRegistrarDisciplinaClicado");
                } else {
                    JOptionPane.showMessageDialog(systemFrame, "Todos os campos devem estar preenchidos!" +
                                                    "\nExceção:\n> Pré Requisitos\n> Co Requisitos\n> Equivalências");
                }
            }
        });


        /*
         *   ADICIONANDO COMPONENTES NO PAINEL DO SISTEMA
         */
        painelDoSistema.add(cabecalho);
        //SwingUtilitarios.criaEspaco(painelDoSistema, 0, 15);
        painelDoSistema.add(Box.createVerticalGlue());
        painelDoSistema.add(componentesDisciplina);
        SwingUtilitarios.criaEspaco(painelDoSistema, 0, 15);
        painelDoSistema.add(botaoCadastrarDisciplinaPanel);
        painelDoSistema.add(Box.createVerticalGlue());
        painelDoSistema.revalidate();
        painelDoSistema.repaint();
        painelDoSistema.setVisible(true);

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


    /*
     *   ENVIA O CURSO ACESSADO PARA O CONTROLADOR
     */
    public String getCurso() {
        return curso;
    }


    /*
     *   VERIFICA SE TODOS OS CAMPOS ESTÃO PREENCHIDOS
     */
    public boolean todosCamposPreenchidos() {
        return !nomeField.getText().isEmpty() &&
                !unidadeField.getText().isEmpty() &&
                !estruturaCurricularField.getText().isEmpty() &&
                !codigoField.getText().isEmpty() &&
                !cargaTeorica.getText().isEmpty() &&
                !cargaPratica.getText().isEmpty() &&
                !cargaEaD.getText().isEmpty() &&
                !cargaExtensao.getText().isEmpty() &&
                regimeGroup.getSelection() != null &&
                caraterGroup.getSelection() != null &&
                !justificativa.getText().isEmpty() &&
                !ementa.getText().isEmpty() &&
                !objetivos.getText().isEmpty() &&
                !bibliografia.getText().isEmpty();
    }


    /*
     *   ENVIA PARA O CONTROLADOR OS CAMPOS DA NOVA DISCIPLINA
     */
    public String getNome() {
        return nomeField.getText();
    }
    public String getUnidade() {
        return unidadeField.getText();
    }
    public String getEstruturaCurricular() {
        return estruturaCurricularField.getText();
    }
    public String getCodigo() {
        return codigoField.getText();
    }
    public int getCargaPratica() {
        return Integer.parseInt(cargaPratica.getText());
    }
    public int getCargaEaD() {
        return Integer.parseInt(cargaEaD.getText());
    }
    public int getCargaExtensao() {
        return Integer.parseInt(cargaExtensao.getText());
    }
    public int getCargaTeorica() {
        return Integer.parseInt(cargaTeorica.getText());
    }
    public String getCarater() {
        if (Objects.equals(SwingUtilitarios.getTextoSelecionado(caraterGroup), "Obrigatória")) {
            return "Obrigatória";
        } else {
            return "Optativa";
        }
    }
    public String getRegime() {
        if (Objects.equals(SwingUtilitarios.getTextoSelecionado(regimeGroup), "Semestral")) {
            return "Semestral";
        } else if (Objects.equals(SwingUtilitarios.getTextoSelecionado(regimeGroup), "Anual")) {
            return "Anual";
        } else {
            return "Modular";
        }
    }
    public ArrayList<String> getPreRequisitos() {
        return new ArrayList<String>(preRequisitos.getSelectedValuesList());
    }
    public ArrayList<String> getCoRequisitos() {
        return new ArrayList<String>(coRequisitos.getSelectedValuesList());
    }
    public ArrayList<String> getEquivalencias() {
        return new ArrayList<String>(equivalencias.getSelectedValuesList());
    }
    public String getJustificativa() {
        return justificativa.getText();
    }
    public String getEmenta() {
        return ementa.getText();
    }
    public String getObjetivos() {
        return objetivos.getText();
    }
    public String getBibliografia() {
        return bibliografia.getText();
    }


    /*
     *   CHAMADO QUANDO OCORRE MUDANÇAS NA MODEL
     */
    public void update() {

    }
}
