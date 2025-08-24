package View;

import Business.*;
import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.nio.channels.ScatteringByteChannel;
import java.util.LinkedHashMap;

import root.SwingUtilitarios;
import root.SwingUtilitarios.*;

public class PlanoDeEnsinoView implements Observer{
    private Model model;
    private PlanoDeEnsinoController controller;
    // Dados recebidos do controller
    private JFrame systemFrame;
    private JPanel painelDoSistema;

    private String codigoPlano;
    private String curso;
    private String disciplina;

    // Inicialização da view
    public void init(Model model, JFrame systemFrame, JPanel painelDoSistema, String curso, String disciplina, String codigoPlano) {
        if (model != null && systemFrame != null && painelDoSistema != null && curso != null && disciplina != null && codigoPlano != null) {
            this.model = model;
            this.systemFrame = systemFrame;
            this.painelDoSistema = painelDoSistema;
            this.codigoPlano = codigoPlano;
            this.curso = curso;
            this.disciplina = disciplina;
            controller = new PlanoDeEnsinoController();
            controller.init(model, this);
            model.attachObserver(this);
            telaPlanoDeEnsino();
        }
    }


    // Tela do plano de ensino
    public void telaPlanoDeEnsino() {
       // Resetando painel
        SwingUtilitarios.resetarPainel(painelDoSistema);

        //==================//
        // PAINEL PRINCIPAL //
        //==================//
        JPanel painelPrincipal = SwingUtilitarios.criaPainelPersonalizado("BoxLayout.Y", 800, 2500);
        painelPrincipal.setBackground(Color.WHITE);

        //=======================//
        //  BOTAO VOLTAR PAINEL  //
        //=======================//
        JPanel botaoVoltarPainel = SwingUtilitarios.criaPainelPersonalizado(
                "FlowLayout.L",
                1900,
                40
        );
        JButton botaoVoltar = SwingUtilitarios.criaBotaoVoltar();
        botaoVoltar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controller.handleEvent("BotaoVoltarClicado");
            }
        });
        botaoVoltarPainel.add(botaoVoltar);


        //==================//
        // PAINEL CABEÇALHO //
        //==================//
        JPanel cabecalho = SwingUtilitarios.criaPainelPersonalizado("BoxLayout.Y", 600, 300);
        cabecalho.setBackground(Color.WHITE);
        JLabel logoDaUniversidade = SwingUtilitarios.criaImagem("src\\media\\ufclogo.png", 300, 200);
        JLabel mensagemInformativa = SwingUtilitarios.criaTextoNegrito("PLANO DE ENSINO DA DISCIPLINA", 20);
        cabecalho.add(logoDaUniversidade);
        SwingUtilitarios.criaEspaco(cabecalho, 0, 40);
        cabecalho.add(mensagemInformativa);


        //==================================//
        // PAINEIS DAS INFORMAÇÕES DO PLANO //
        //==================================//



        // ANO/SEMESTRE (RÓTULO E CAMPO)
        JPanel anoSemestrePainelRotulo = SwingUtilitarios.criaPainelPersonalizado("BoxLayout.Y", 200, 40);
        anoSemestrePainelRotulo.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        anoSemestrePainelRotulo.setBackground(Color.LIGHT_GRAY);
        JLabel anoSemestreRotulo = SwingUtilitarios.criaTexto("Ano/Semestre", 18);
        // Espaço antes da label
        anoSemestrePainelRotulo.add(Box.createVerticalGlue());
        // Adiciona a label
        anoSemestrePainelRotulo.add(anoSemestreRotulo);
        // Espaço depois da label
        anoSemestrePainelRotulo.add(Box.createVerticalGlue());

        JPanel anoSemestrePainel = SwingUtilitarios.criaPainelPersonalizado("BoxLayout.Y", 200, 40);
        anoSemestrePainel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        JLabel anoSemestre = SwingUtilitarios.criaTextoNegrito(model.getDisciplinaPlanoAnoSemestre(
                                                                curso, disciplina, codigoPlano), 15);
        // Espaço antes da label
        anoSemestrePainel.add(Box.createVerticalGlue());
        // Adiciona a label
        anoSemestrePainel.add(anoSemestre);
        // Espaço depois da label
        anoSemestrePainel.add(Box.createVerticalGlue());




        // IDENTIFICAÇÃO DA DISCIPLINA (RÓTULO + CAMPOS)
        JPanel identificacaoRotuloPainel = SwingUtilitarios.criaPainelPersonalizado("FlowLayout.L", 750, 30);
        identificacaoRotuloPainel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        identificacaoRotuloPainel.setBackground(Color.LIGHT_GRAY);
        JLabel identificacaoRotulo = SwingUtilitarios.criaTexto("1. Identificação", 15);
        // Espaço antes da label
        identificacaoRotuloPainel.add(Box.createVerticalGlue());
        // Adiciona a label
        identificacaoRotuloPainel.add(identificacaoRotulo);
        // Espaço depois da label
        identificacaoRotuloPainel.add(Box.createVerticalGlue());




        // UNIDADE
        JPanel unidadePainel = SwingUtilitarios.criaPainelPersonalizado("FlowLayout.L", 750, 30);
        unidadePainel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        unidadePainel.setBackground(Color.WHITE);
        JLabel unidade = SwingUtilitarios.criaTexto("1.1. Unidade: " + model.getDisciplinaUnidade(
                                                    curso, disciplina), 15);
        // Espaço antes da label
        unidadePainel.add(Box.createVerticalGlue());
        // Adiciona a label
        unidadePainel.add(unidade);
        // Espaço depois da label
        unidadePainel.add(Box.createVerticalGlue());




        // CURSO
        JPanel cursoPanel = SwingUtilitarios.criaPainelPersonalizado("FlowLayout.L", 750, 30);
        cursoPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        cursoPanel.setBackground(Color.WHITE);
        JLabel cursoLabel = SwingUtilitarios.criaTexto("1.2. Curso: " + curso, 15);
        // Espaço antes da label
        cursoPanel.add(Box.createVerticalGlue());
        // Adiciona a label
        cursoPanel.add(cursoLabel);
        // Espaço depois da label
        cursoPanel.add(Box.createVerticalGlue());




        // ESTRUTURA CURRICULAR
        JPanel estruturaCurricularPanel = SwingUtilitarios.criaPainelPersonalizado("FlowLayout.L", 750, 30);
        estruturaCurricularPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        estruturaCurricularPanel.setBackground(Color.WHITE);
        JLabel estruturaCurricular = SwingUtilitarios.criaTexto("1.3. Estrutura Curricular (ano-período): " +
                                                                model.getDisciplinaEstruturaCurricular(curso, disciplina),
                                                                15);
        // Espaço antes da label
        estruturaCurricularPanel.add(Box.createVerticalGlue());
        // Adiciona a label
        estruturaCurricularPanel.add(estruturaCurricular);
        // Espaço depois da label
        estruturaCurricularPanel.add(Box.createVerticalGlue());




        // NOME DA DISCIPLINA
        JPanel disciplinaPanel = SwingUtilitarios.criaPainelPersonalizado("FlowLayout.L", 750, 30);
        disciplinaPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        disciplinaPanel.setBackground(Color.WHITE);
        JLabel disciplinaLabel = SwingUtilitarios.criaTexto("1.4. Nome da Disciplina: " +
                        model.getDisciplinaNome(curso, disciplina),
                15);
        // Espaço antes da label
        disciplinaPanel.add(Box.createVerticalGlue());
        // Adiciona a label
        disciplinaPanel.add(disciplinaLabel);
        // Espaço depois da label
        disciplinaPanel.add(Box.createVerticalGlue());




        // CODIGO DA DISCIPLINA
        JPanel disciplinaCodigoPanel = SwingUtilitarios.criaPainelPersonalizado("FlowLayout.L", 750, 30);
        disciplinaCodigoPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        disciplinaCodigoPanel.setBackground(Color.WHITE);
        JLabel codigoDisciplina = SwingUtilitarios.criaTexto("1.5. Código da Disciplina: " +
                        model.getDisciplinaCodigo(curso, disciplina),
                15);
        // Espaço antes da label
        disciplinaCodigoPanel.add(Box.createVerticalGlue());
        // Adiciona a label
        disciplinaCodigoPanel.add(codigoDisciplina);
        // Espaço depois da label
        disciplinaCodigoPanel.add(Box.createVerticalGlue());




        // CARATER DA DISCIPLINA
        JPanel caraterPanel = SwingUtilitarios.criaPainelPersonalizado("FlowLayout.L", 750, 30);
        caraterPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        caraterPanel.setBackground(Color.WHITE);
        String carater = "";
        if (model.getDisciplinaCarater(curso, disciplina).equals("Obrigatória")) {
            carater = carater + "(X) Obrigatória  ( ) Optativa";
        } else {
            carater = carater + "( ) Obrigatória  (X) Optativa";
        }
        JLabel caraterLabel = SwingUtilitarios.criaTexto("1.6. Caráter da Disciplina: " + carater, 15);
        // Espaço antes da label
        caraterPanel.add(Box.createVerticalGlue());
        // Adiciona a label
        caraterPanel.add(caraterLabel);
        // Espaço depois da label
        caraterPanel.add(Box.createVerticalGlue());




        // REGIME DE OFERTA
        JPanel regimePanel = SwingUtilitarios.criaPainelPersonalizado("FlowLayout.L", 750, 30);
        regimePanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        regimePanel.setBackground(Color.WHITE);
        String regime = "";
        if (model.getDisciplinaRegimeDeOferta(curso, disciplina).equals("Semestral")) {
            regime = regime + "(X) Semestral  ( ) Anual  ( ) Modular";
        } else if (model.getDisciplinaRegimeDeOferta(curso, disciplina).equals("Anual")) {
            carater = carater + "( ) Semestral  (X) Anual  ( ) Modular";
        } else {
            carater = carater + "( ) Semestral  ( ) Anual  (X) Modular";
        }
        JLabel regimeLabel = SwingUtilitarios.criaTexto("1.7. Regime de Oferta da Disciplina: " + regime, 15);
        // Espaço antes da label
        regimePanel.add(Box.createVerticalGlue());
        // Adiciona a label
        regimePanel.add(regimeLabel);
        // Espaço depois da label
        regimePanel.add(Box.createVerticalGlue());




        // CARGAS HORÁRIAS
        JPanel cargasPainel = SwingUtilitarios.criaPainelPersonalizado("BoxLayout.X", 750, 90);
        cargasPainel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        cargasPainel.setBackground(Color.WHITE);


        JPanel cargaTotalPainel = SwingUtilitarios.criaPainelPersonalizado("BoxLayout.Y", 210, 90);
        cargaTotalPainel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        cargaTotalPainel.setBackground(Color.WHITE);
        JLabel cargaTotalRotulo = SwingUtilitarios.criaTexto("1.8. Carga Horária (CH) Total:", 15);
        JLabel cargaTotal = SwingUtilitarios.criaTexto(model.getDisciplinaCargaTotal(curso, disciplina) + "h",
                                                        15);
        // Espaço antes da label
        cargaTotalPainel.add(Box.createVerticalGlue());
        // Adiciona a label
        cargaTotalPainel.add(cargaTotalRotulo);
        // Adiciona a label
        cargaTotalPainel.add(cargaTotal);
        // Espaço depois da label
        cargaTotalPainel.add(Box.createVerticalGlue());


        JPanel cargaTeoricaPainel = SwingUtilitarios.criaPainelPersonalizado("BoxLayout.Y", 135, 90);
        cargaTeoricaPainel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        cargaTeoricaPainel.setBackground(Color.WHITE);
        JLabel cargaTeoricaRotulo = SwingUtilitarios.criaTexto("C.H. Teórica:", 15);
        String carga = "";
        if (model.getDisciplinaCargaTeorica(curso, disciplina) > 0) {
            carga = model.getDisciplinaCargaTeorica(curso, disciplina) + "h";
        } else {
            carga = "---";
        }
        JLabel cargaTeorica = SwingUtilitarios.criaTexto(carga, 15);
        // Espaço antes da label
        cargaTeoricaPainel.add(Box.createVerticalGlue());
        // Adiciona a label
        cargaTeoricaPainel.add(cargaTeoricaRotulo);
        // Adiciona a label
        cargaTeoricaPainel.add(cargaTeorica);
        // Espaço depois da label
        cargaTeoricaPainel.add(Box.createVerticalGlue());


        JPanel cargaPraticaPainel = SwingUtilitarios.criaPainelPersonalizado("BoxLayout.Y", 135, 90);
        cargaPraticaPainel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        cargaPraticaPainel.setBackground(Color.WHITE);
        JLabel cargaPraticaRotulo = SwingUtilitarios.criaTexto("C.H. Prática:", 15);
        if (model.getDisciplinaCargaPratica(curso, disciplina) > 0) {
            carga = model.getDisciplinaCargaPratica(curso, disciplina) + "h";
        } else {
            carga = "---";
        }
        JLabel cargaPratica = SwingUtilitarios.criaTexto(carga, 15);
        // Espaço antes da label
        cargaPraticaPainel.add(Box.createVerticalGlue());
        // Adiciona a label
        cargaPraticaPainel.add(cargaPraticaRotulo);
        // Adiciona a label
        cargaPraticaPainel.add(cargaPratica);
        // Espaço depois da label
        cargaPraticaPainel.add(Box.createVerticalGlue());


        JPanel cargaEaDPainel = SwingUtilitarios.criaPainelPersonalizado("BoxLayout.Y", 135, 90);
        cargaEaDPainel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        cargaEaDPainel.setBackground(Color.WHITE);
        JLabel cargaEadRotulo = SwingUtilitarios.criaTexto("C.H. EaD:", 15);
        if (model.getDisciplinaCargaEad(curso, disciplina) > 0) {
            carga = model.getDisciplinaCargaEad(curso, disciplina) + "h";
        } else {
            carga = "---";
        }
        JLabel cargaEad = SwingUtilitarios.criaTexto(carga, 15);
        // Espaço antes da label
        cargaEaDPainel.add(Box.createVerticalGlue());
        // Adiciona a label
        cargaEaDPainel.add(cargaEadRotulo);
        // Adiciona a label
        cargaEaDPainel.add(cargaEad);
        // Espaço depois da label
        cargaEaDPainel.add(Box.createVerticalGlue());


        JPanel cargaExtensaoPainel = SwingUtilitarios.criaPainelPersonalizado("BoxLayout.Y", 135, 90);
        cargaExtensaoPainel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        cargaExtensaoPainel.setBackground(Color.WHITE);
        JLabel cargaExtensaoRotulo = SwingUtilitarios.criaTexto("C.H. Extensão:", 15);
        if (model.getDisciplinaCargaExtensao(curso, disciplina) > 0) {
            carga = model.getDisciplinaCargaExtensao(curso, disciplina) + "h";
        } else {
            carga = "---";
        }
        JLabel cargaExtensao = SwingUtilitarios.criaTexto(carga, 15);
        // Espaço antes da label
        cargaExtensaoPainel.add(Box.createVerticalGlue());
        // Adiciona a label
        cargaExtensaoPainel.add(cargaExtensaoRotulo);
        // Adiciona a cargaExtensaoRotulo
        cargaExtensaoPainel.add(cargaExtensao);
        // Espaço depois da label
        cargaExtensaoPainel.add(Box.createVerticalGlue());

        cargasPainel.add(cargaTotalPainel);
        cargasPainel.add(cargaTeoricaPainel);
        cargasPainel.add(cargaPraticaPainel);
        cargasPainel.add(cargaEaDPainel);
        cargasPainel.add(cargaExtensaoPainel);




        // PRÉ REQUISITOS
        JPanel preRequisitosPanel = SwingUtilitarios.criaPainelPersonalizado("FlowLayout.L", 750, 30);
        preRequisitosPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        preRequisitosPanel.setBackground(Color.WHITE);
        String preReq = "";
        if (model.getDisciplinaCodigoPreRequisitos(curso, disciplina) == null) {
            preReq = preReq + "---";
        } else {
            preReq = preReq + model.getDisciplinaCodigoPreRequisitos(curso, disciplina);
        }
        JLabel preRequisitos = SwingUtilitarios.criaTexto("1.9. Pré-requisitos (quando houver): " + preReq,
                15);
        // Espaço antes da label
        preRequisitosPanel.add(Box.createVerticalGlue());
        // Adiciona a label
        preRequisitosPanel.add(preRequisitos);
        // Espaço depois da label
        preRequisitosPanel.add(Box.createVerticalGlue());




        // PRÉ REQUISITOS
        JPanel coRequisitosPainel = SwingUtilitarios.criaPainelPersonalizado("FlowLayout.L", 750, 30);
        coRequisitosPainel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        coRequisitosPainel.setBackground(Color.WHITE);
        String coReq = "";
        if (model.getDisciplinaCodigoCoRequisitos(curso, disciplina) == null) {
            coReq = coReq + "---";
        } else {
            coReq = coReq + model.getDisciplinaCodigoCoRequisitos(curso, disciplina);
        }
        JLabel coRequisitos = SwingUtilitarios.criaTexto("1.10. Co-requisitos (quando houver): " + coReq,
                15);
        // Espaço antes da label
        coRequisitosPainel.add(Box.createVerticalGlue());
        // Adiciona a label
        coRequisitosPainel.add(coRequisitos);
        // Espaço depois da label
        coRequisitosPainel.add(Box.createVerticalGlue());




        // EQUIVALÊNCIAS
        JPanel equivalenciasPainel = SwingUtilitarios.criaPainelPersonalizado("FlowLayout.L", 750, 30);
        equivalenciasPainel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        equivalenciasPainel.setBackground(Color.WHITE);
        String equiv = "";
        if (model.getDisciplinaEquivalencias(curso, disciplina) == null) {
            equiv = equiv + "---";
        } else {
            equiv = equiv + model.getDisciplinaEquivalencias(curso, disciplina);
        }
        JLabel equivalencias = SwingUtilitarios.criaTexto("1.11. Equivalências (quando houver): " + equiv,
                15);
        // Espaço antes da label
        equivalenciasPainel.add(Box.createVerticalGlue());
        // Adiciona a label
        equivalenciasPainel.add(equivalencias);
        // Espaço depois da label
        equivalenciasPainel.add(Box.createVerticalGlue());




        // PROFESSOR
        JPanel professorPainel = SwingUtilitarios.criaPainelPersonalizado("FlowLayout.L", 750, 30);
        professorPainel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        professorPainel.setBackground(Color.WHITE);
        JLabel professor = SwingUtilitarios.criaTexto("1.12. Professor: " + model.getDisciplinaPlanoProfessor(
                curso, disciplina, codigoPlano), 15);
        // Espaço antes da label
        professorPainel.add(Box.createVerticalGlue());
        // Adiciona a label
        professorPainel.add(professor);
        // Espaço depois da label
        professorPainel.add(Box.createVerticalGlue());




        // JUSTIFICATIVA ROTULO + JUSTIFICATIVA
        JPanel justificativaRotuloPanel = SwingUtilitarios.criaPainelPersonalizado("FlowLayout.L", 750, 30);
        justificativaRotuloPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        justificativaRotuloPanel.setBackground(Color.LIGHT_GRAY);
        JLabel justificativaRotulo = SwingUtilitarios.criaTexto("2. Justificativa", 15);
        // Espaço antes da label
        justificativaRotuloPanel.add(Box.createVerticalGlue());
        // Adiciona a label
        justificativaRotuloPanel.add(justificativaRotulo);
        // Espaço depois da label
        justificativaRotuloPanel.add(Box.createVerticalGlue());

        JPanel justificativaPainel = SwingUtilitarios.criaPainelPersonalizado("FlowLayout.L", 750, 150);
        JTextArea justificativa = SwingUtilitarios.criaAreaTextoNoSize(model.getDisciplinaJustificativa(curso, disciplina),
                                    15);
        JScrollPane scrollJustificativa = SwingUtilitarios.aplicaScrollPane(justificativa, 750, 150);




        // EMENTA ROTULO + EMENTA
        JPanel ementaRotuloPainel = SwingUtilitarios.criaPainelPersonalizado("FlowLayout.L", 750, 30);
        ementaRotuloPainel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        ementaRotuloPainel.setBackground(Color.LIGHT_GRAY);
        JLabel ementaRotulo = SwingUtilitarios.criaTexto("3. Ementa", 15);
        // Espaço antes da label
        ementaRotuloPainel.add(Box.createVerticalGlue());
        // Adiciona a label
        ementaRotuloPainel.add(ementaRotulo);
        // Espaço depois da label
        ementaRotuloPainel.add(Box.createVerticalGlue());

        JPanel ementaPainel = SwingUtilitarios.criaPainelPersonalizado("FlowLayout.L", 750, 150);
        JTextArea ementa = SwingUtilitarios.criaAreaTextoNoSize(model.getDisciplinaEmenta(curso, disciplina),
                15);
        JScrollPane scrollEmenta = SwingUtilitarios.aplicaScrollPane(ementa, 750, 150);




        // OBJETIVOS ROTULO + OBJETIVOS
        JPanel objetivosRotuloPainel = SwingUtilitarios.criaPainelPersonalizado("FlowLayout.L", 750, 30);
        objetivosRotuloPainel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        objetivosRotuloPainel.setBackground(Color.LIGHT_GRAY);
        JLabel objetivosRotulo = SwingUtilitarios.criaTexto("3. Objetivos - Gerais e Específicos", 15);
        // Espaço antes da label
        objetivosRotuloPainel.add(Box.createVerticalGlue());
        // Adiciona a label
        objetivosRotuloPainel.add(objetivosRotulo);
        // Espaço depois da label
        objetivosRotuloPainel.add(Box.createVerticalGlue());

        JPanel objetivosPainel = SwingUtilitarios.criaPainelPersonalizado("FlowLayout.L", 750, 150);
        JTextArea objetivos = SwingUtilitarios.criaAreaTextoNoSize(model.getDisciplinaObjetivos(curso, disciplina),
                15);
        JScrollPane scrollObjetivos = SwingUtilitarios.aplicaScrollPane(objetivos, 750, 150);




        // CALENDARIO DE ATIVIDADES ROTULO + CALENDARIO
        JPanel calendarioAtvRotuloPainel = SwingUtilitarios.criaPainelPersonalizado("FlowLayout.L", 750, 30);
        calendarioAtvRotuloPainel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        calendarioAtvRotuloPainel.setBackground(Color.LIGHT_GRAY);
        JLabel calendarioAtvRotulo = SwingUtilitarios.criaTexto("4. Calendário de Atividades", 15);
        // Espaço antes da label
        calendarioAtvRotuloPainel.add(Box.createVerticalGlue());
        // Adiciona a label
        calendarioAtvRotuloPainel.add(calendarioAtvRotulo);
        // Espaço depois da label
        calendarioAtvRotuloPainel.add(Box.createVerticalGlue());

        JPanel calendarioPanel = SwingUtilitarios.criaPainelPersonalizado("BoxLayout.Y", 750, 300);
        JScrollPane scrollCalendarioAtv = SwingUtilitarios.gerarTabelaScrollNoEdit(model.getDisciplinaPlanoCalendarioAtv(
                                                                                    curso, disciplina, codigoPlano),
                                                                                    750, 500);
        calendarioPanel.add(scrollCalendarioAtv);
        scrollCalendarioAtv.setAlignmentY(Component.CENTER_ALIGNMENT);
        scrollCalendarioAtv.setAlignmentX(Component.LEFT_ALIGNMENT);




        // METODOLOGIA DE ENSINO ROTULO + METODOLOGIA DE ENSINO
        JPanel metodologiaRotuloPainel = SwingUtilitarios.criaPainelPersonalizado("FlowLayout.L", 750, 30);
        metodologiaRotuloPainel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        metodologiaRotuloPainel.setBackground(Color.LIGHT_GRAY);
        JLabel metodologiaRotulo = SwingUtilitarios.criaTexto("5. Metodologia de Ensino", 15);
        // Espaço antes da label
        metodologiaRotuloPainel.add(Box.createVerticalGlue());
        // Adiciona a label
        metodologiaRotuloPainel.add(metodologiaRotulo);
        // Espaço depois da label
        metodologiaRotuloPainel.add(Box.createVerticalGlue());

        JPanel metodologiaPainel = SwingUtilitarios.criaPainelPersonalizado("FlowLayout.L", 750, 150);
        JTextArea metodologia = SwingUtilitarios.criaAreaTextoNoSize(model.getDisciplinaPlanoMetodologiaDeEnsino(
                                                                    curso, disciplina, codigoPlano),
                                                                    15);
        JScrollPane scrollMetodologia = SwingUtilitarios.aplicaScrollPane(metodologia, 750, 150);




        // ATIVIDADES DISCENTE ROTULO + ATIVIDADES DISCENTE
        JPanel atividadesDiscenteRotuloPainel = SwingUtilitarios.criaPainelPersonalizado("FlowLayout.L", 750, 30);
        atividadesDiscenteRotuloPainel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        atividadesDiscenteRotuloPainel.setBackground(Color.LIGHT_GRAY);
        JLabel atividadesDiscenteRotulo = SwingUtilitarios.criaTexto("6. Metodologia de Ensino", 15);
        // Espaço antes da label
        atividadesDiscenteRotuloPainel.add(Box.createVerticalGlue());
        // Adiciona a label
        atividadesDiscenteRotuloPainel.add(atividadesDiscenteRotulo);
        // Espaço depois da label
        atividadesDiscenteRotuloPainel.add(Box.createVerticalGlue());

        JPanel atividadesDiscentePainel = SwingUtilitarios.criaPainelPersonalizado("FlowLayout.L", 750, 150);
        JTextArea atividadesDiscente = SwingUtilitarios.criaAreaTextoNoSize(model.getDisciplinaPlanoAtividadeDiscente(
                        curso, disciplina, codigoPlano),
                15);
        JScrollPane scrollAtividadesDiscente = SwingUtilitarios.aplicaScrollPane(atividadesDiscente, 750, 150);




        // SISTEMA DE AV ROTULO + SISTEMA DE AV
        JPanel sistemaAvRotuloPainel = SwingUtilitarios.criaPainelPersonalizado("FlowLayout.L", 750, 30);
        sistemaAvRotuloPainel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        sistemaAvRotuloPainel.setBackground(Color.LIGHT_GRAY);
        JLabel sistemaAvRotulo = SwingUtilitarios.criaTexto("7. Sistema de Avaliação", 15);
        // Espaço antes da label
        sistemaAvRotuloPainel.add(Box.createVerticalGlue());
        // Adiciona a label
        sistemaAvRotuloPainel.add(sistemaAvRotulo);
        // Espaço depois da label
        sistemaAvRotuloPainel.add(Box.createVerticalGlue());

        JPanel sistemaAvPainel = SwingUtilitarios.criaPainelPersonalizado("FlowLayout.L", 750, 150);
        JTextArea sistemaAv = SwingUtilitarios.criaAreaTextoNoSize(model.getDisciplinaPlanoSistemaAv(
                        curso, disciplina, codigoPlano),
                15);
        JScrollPane scrollSistemaAv = SwingUtilitarios.aplicaScrollPane(sistemaAv, 750, 150);




        // BIBLIOGRAFIA BÁSICA E COMPLEMENTAR ROTULO + BIBLIOGRAFIA BÁSICA E COMPLEMENTA
        JPanel bibliografiaRotuloPainel = SwingUtilitarios.criaPainelPersonalizado("FlowLayout.L", 750, 30);
        bibliografiaRotuloPainel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        bibliografiaRotuloPainel.setBackground(Color.LIGHT_GRAY);
        JLabel bibliografiaRotulo = SwingUtilitarios.criaTexto("8. Bibliografia Básica e Complementar", 15);
        // Espaço antes da label
        bibliografiaRotuloPainel.add(Box.createVerticalGlue());
        // Adiciona a label
        bibliografiaRotuloPainel.add(bibliografiaRotulo);
        // Espaço depois da label
        bibliografiaRotuloPainel.add(Box.createVerticalGlue());

        JPanel bibliografiaPainel = SwingUtilitarios.criaPainelPersonalizado("FlowLayout.L", 750, 150);
        JTextArea bibliografia = SwingUtilitarios.criaAreaTextoNoSize(model.getDisciplinaBibliografia(
                        curso, disciplina),
                        15);
        JScrollPane scrollBibliografia = SwingUtilitarios.aplicaScrollPane(bibliografia, 750, 150);



        //================================//
        //  TUDO VAI NO PAINEL PRINCIPAL  //
        //================================//
        painelPrincipal.add(cabecalho);
        SwingUtilitarios.criaEspaco(painelPrincipal, 0, 5);
        painelPrincipal.add(anoSemestrePainelRotulo);
        painelPrincipal.add(anoSemestrePainel);
        SwingUtilitarios.criaEspaco(painelPrincipal, 0, 25);
        painelPrincipal.add(identificacaoRotuloPainel);
        painelPrincipal.add(unidadePainel);
        painelPrincipal.add(cursoPanel);
        painelPrincipal.add(estruturaCurricularPanel);
        painelPrincipal.add(disciplinaPanel);
        painelPrincipal.add(disciplinaCodigoPanel);
        painelPrincipal.add(caraterPanel);
        painelPrincipal.add(regimePanel);
        painelPrincipal.add(cargasPainel);
        painelPrincipal.add(preRequisitosPanel);
        painelPrincipal.add(coRequisitosPainel);
        painelPrincipal.add(equivalenciasPainel);
        painelPrincipal.add(professorPainel);
        painelPrincipal.add(justificativaRotuloPanel);
        painelPrincipal.add(scrollJustificativa);
        painelPrincipal.add(ementaRotuloPainel);
        painelPrincipal.add(scrollEmenta);
        painelPrincipal.add(objetivosRotuloPainel);
        painelPrincipal.add(scrollObjetivos);
        painelPrincipal.add(calendarioAtvRotuloPainel);
        painelPrincipal.add(calendarioPanel);
        painelPrincipal.add(metodologiaRotuloPainel);
        painelPrincipal.add(scrollMetodologia);
        painelPrincipal.add(atividadesDiscenteRotuloPainel);
        painelPrincipal.add(scrollAtividadesDiscente);
        painelPrincipal.add(sistemaAvRotuloPainel);
        painelPrincipal.add(scrollSistemaAv);
        painelPrincipal.add(bibliografiaRotuloPainel);
        painelPrincipal.add(scrollBibliografia);




        //==========//
        //  SCROLL  //
        //==========//
        JScrollPane scrollPainelPrincipal = SwingUtilitarios.paneToScrollPane(painelPrincipal, 850, 650);

        // Adicionando painel principal no painel do sistema
        painelDoSistema.add(botaoVoltarPainel);
        SwingUtilitarios.criaEspaco(painelDoSistema, 0, 5);
        painelDoSistema.add(scrollPainelPrincipal);
        painelDoSistema.revalidate();
        painelDoSistema.repaint();
        painelDoSistema.setVisible(true);
    }


    /*
     *   Enviar dados da view para o controlador
     */
    public String getCurso() {
        return curso;
    }
    public String getDisciplina() {
        return disciplina;
    }
    public JFrame getSystemFrame() {
        return systemFrame;
    }
    public JPanel getPainelDoSistema() {
        return painelDoSistema;
    }


    /*
     *   Chamado quando ocorre mudança na MODEL (Opcional)
     */
    public void update() {

    }
}
