package View;

import Business.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.LinkedHashMap;
import root.SwingUtilitarios;


public class EditarPlanoDeEnsinoView implements Observer{
    private Model model;
    private EditarPlanoDeEnsinoController controller;
    // Dados que serão enviados para o controller
    private JFrame systemFrame;
    private JPanel painelDoSistema;

    // Recebe no init
    private String codigoPlano;

    // Passados na view
    private JTextField anoSemestreField;
    private JTextArea atividadesDiscenteField;
    private JTextArea metodologiaField;
    private JTable calendarioAtvField;
    private JTextArea sistemaAvalicaoField;

    private String curso;
    private String disciplina;

    private DefaultTableModel modeloTabela;


    // Inicializar a view
    public void init(Model model, JFrame systemFrame, JPanel painelDoSistema, String curso, String disciplina, String codigoPlano) {
        if (model != null && systemFrame != null && painelDoSistema != null && curso != null && disciplina != null && codigoPlano != null) {
            this.model = model;
            this.systemFrame = systemFrame;
            this.painelDoSistema = painelDoSistema;
            this.curso = curso;
            this.disciplina = disciplina;
            this.codigoPlano = codigoPlano;
            controller = new EditarPlanoDeEnsinoController();
            controller.init(model, this);
            model.attachObserver(this);
            menuNovoPlanoDeEnsino();
        }
    }


    // Menu de cadastro de novo plano de Ensino
    public void menuNovoPlanoDeEnsino() {
        // Limpando a tela
        SwingUtilitarios.resetarPainel(painelDoSistema);



        //==================//
        // PAINEL PRINCIPAL //
        //==================//
        JPanel painelPrincipal = SwingUtilitarios.criaPainelPersonalizado(
                "BoxLayout.X",
                1900,
                900
        );




        //=============//
        //  CABEÇALHO  //
        //=============//
        JPanel cabecalho = SwingUtilitarios.criaPainelPersonalizado(
                "FlowLayout.L",
                1900,
                60
        );
        JButton botaoVoltar = SwingUtilitarios.criaBotaoVoltar();
        botaoVoltar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controller.handleEvent("BotaoVoltarClicado");
            }
        });
        JLabel mensagemInformativa = SwingUtilitarios.criaTextoNegrito(
                "EDITAR PLANO DE ENSINO",
                40);
        cabecalho.add(botaoVoltar);
        SwingUtilitarios.criaEspaco(cabecalho, 15, 0);
        cabecalho.add(mensagemInformativa);



        //======================//
        //  SUBPAINEL ESQUERDO  //
        //======================//
        JPanel subpainelEsquerdo = SwingUtilitarios.criaPainelPersonalizado(
                "BoxLayout.Y",
                900, 900
        );

        // CÓDIGO DO PLANO ROTULO + CODIGO DO PLANO
        JLabel codigoRotulo = SwingUtilitarios.criaTextoNegrito("CODIGO PLANO DE ENSINO", 15);
        JTextField codigoField = SwingUtilitarios.criaCampoTextoNaoEditavel(
                model.getDisciplinaPlanoCodigo(curso, disciplina, codigoPlano),
                15, 150, 30);

        // METODOLOGIA DE ENSINO RÓTULO + METODOLOGIA DE ENSINO
        JLabel metodologiaRotulo = SwingUtilitarios.criaTextoNegrito("METODOLOGIA DE ENSINO", 15);
        metodologiaField = SwingUtilitarios.criaAreaTextoNoSizeEditable(
                model.getDisciplinaPlanoMetodologiaDeEnsino(curso, disciplina, codigoPlano),
                15);
        JScrollPane scrollMetodologia = SwingUtilitarios.aplicaScrollPane(metodologiaField, 500, 150);

        // SISTEMA DE AVALIAÇÃO RÓTULO + SISTEMA DE AVALIAÇÃO
        JLabel sistemaAvRotulo = SwingUtilitarios.criaTextoNegrito("SISTEMA DE AVALIAÇÃO", 15);
        sistemaAvalicaoField = SwingUtilitarios.criaAreaTextoNoSizeEditable(
                model.getDisciplinaPlanoSistemaAv(curso, disciplina, codigoPlano)
                , 15);
        JScrollPane scrollSistemaAv = SwingUtilitarios.aplicaScrollPane(sistemaAvalicaoField, 500, 150);

        // ATIVIDADES DISCENTE ROTULO + ATIVIDADES DISCENTE
        JLabel atividadesDiscenteRotulo = SwingUtilitarios.criaTextoNegrito("ATIVIDADES DO DISCENTE", 15);
        atividadesDiscenteField = SwingUtilitarios.criaAreaTextoNoSizeEditable(
                model.getDisciplinaPlanoAtividadeDiscente(curso, disciplina, codigoPlano),
                15);
        JScrollPane scrollAtivDiscente = SwingUtilitarios.aplicaScrollPane(atividadesDiscenteField, 500, 150);


        // ADICIONANDO AO SUBPAINEL
        SwingUtilitarios.criaEspaco(subpainelEsquerdo, 0, 5);
        subpainelEsquerdo.add(codigoRotulo);
        SwingUtilitarios.criaEspaco(subpainelEsquerdo, 0, 3);
        subpainelEsquerdo.add(codigoField);
        SwingUtilitarios.criaEspaco(subpainelEsquerdo, 0, 15);
        subpainelEsquerdo.add(metodologiaRotulo);
        SwingUtilitarios.criaEspaco(subpainelEsquerdo, 0, 3);
        subpainelEsquerdo.add(scrollMetodologia);
        SwingUtilitarios.criaEspaco(subpainelEsquerdo, 0, 15);
        subpainelEsquerdo.add(sistemaAvRotulo);
        SwingUtilitarios.criaEspaco(subpainelEsquerdo, 0, 3);
        subpainelEsquerdo.add(scrollSistemaAv);
        SwingUtilitarios.criaEspaco(subpainelEsquerdo, 0, 15);
        subpainelEsquerdo.add(atividadesDiscenteRotulo);
        SwingUtilitarios.criaEspaco(subpainelEsquerdo, 0, 3);
        subpainelEsquerdo.add(scrollAtivDiscente);



        //=====================//
        //  SUBPAINEL DIREITO  //
        //=====================//
        JPanel subpainelDireito = SwingUtilitarios.criaPainelPersonalizado(
                "BoxLayout.Y",
                900, 900);

        JPanel subpainelDireito1 = SwingUtilitarios.criaPainelPersonalizado(
                "BoxLayout.Y",
                900, 700);
        JPanel subpainelDireito2 = SwingUtilitarios.criaPainelPersonalizado(
                "BoxLayout.Y",
                900, 200);

        subpainelDireito.add(subpainelDireito1);
        subpainelDireito.add(subpainelDireito2);

        //=======================//
        //  SUBPAINEL DIREITO 1  //
        //=======================//
        JLabel anoSemestreRotulo = SwingUtilitarios.criaTextoNegrito("ANO/SEMESTRE", 15);
        anoSemestreField = SwingUtilitarios.criaCampoNumericoComPonto(150, 30, 15,
                model.getDisciplinaPlanoAnoSemestre(curso, disciplina, codigoPlano));

        JLabel calendarioRotulo = SwingUtilitarios.criaTextoNegrito("CALENDÁRIO DE ATIVIDADES", 15);
        DefaultTableModel modeloTabela = SwingUtilitarios.carregarTabeladoCalendario(model.getDisciplinaPlanoCalendarioAtv(
                                                                                            curso, disciplina, codigoPlano));
        calendarioAtvField = SwingUtilitarios.criaTabelaApartirDoModelTable(modeloTabela);
        JButton botaoAddData = SwingUtilitarios.criaBotao("+", 15);
        botaoAddData.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                modeloTabela.addRow(new Object[]{"", ""});

            }
        });
        JScrollPane scrollCalendario = SwingUtilitarios.aplicaScrollPane(calendarioAtvField, 600, 400);

        // ADICIONANDO AO SUBPAINEL DIREITO 1
        SwingUtilitarios.criaEspaco(subpainelDireito1, 0, 5);
        subpainelDireito1.add(anoSemestreRotulo);
        SwingUtilitarios.criaEspaco(subpainelDireito1, 0, 3);
        subpainelDireito1.add(anoSemestreField);
        SwingUtilitarios.criaEspaco(subpainelDireito1, 0, 15);
        subpainelDireito1.add(calendarioRotulo);
        SwingUtilitarios.criaEspaco(subpainelDireito1, 0, 3);
        subpainelDireito1.add(scrollCalendario);
        SwingUtilitarios.criaEspaco(subpainelDireito1, 0, 3);
        subpainelDireito1.add(botaoAddData);



        //=======================//
        //  SUBPAINEL DIREITO 2  //
        //=======================//

        // BOTÃO REGISTRAR PLANO
        JButton botaoRegistrar = SwingUtilitarios.criaBotao("REGISTRAR PLANO", 15);
        botaoRegistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!codigoField.getText().isEmpty() &&
                        !sistemaAvalicaoField.getText().isEmpty() &&
                        !atividadesDiscenteField.getText().isEmpty() &&
                        !metodologiaField.getText().isEmpty() &&
                        calendarioAtvField.getRowCount() > 0 &&
                        !anoSemestreField.getText().isEmpty()
                ) {
                    controller.handleEvent("BotaoRegistrarClicado");
                } else {
                    JOptionPane.showMessageDialog(systemFrame, "Todos os campos devem ser preenchidos!");
                }
            }
        });
        subpainelDireito2.add(botaoRegistrar);

        //=======================================//
        //  TUDO VAI DENTRO DO PAINEL PRINCIPAL  //
        //=======================================//
        painelPrincipal.add(subpainelEsquerdo);
        SwingUtilitarios.criaEspaco(painelPrincipal, 10, 0);
        painelPrincipal.add(subpainelDireito);




        // Revalidando painel e tornando visível
        painelDoSistema.add(cabecalho);
        SwingUtilitarios.criaEspaco(painelDoSistema, 0, 25);
        painelDoSistema.add(painelPrincipal);
        painelDoSistema.revalidate();
        painelDoSistema.repaint();
        painelDoSistema.setVisible(true);

    }

    // update
    public void update() {

    }

    // Métodos para pegar os campos de cadastro do plano e lançar para o controller fazer o registro
    public String getCurso() {
        return curso;
    }
    public String getDisciplina() {
        return disciplina;
    }
    public String getAnoSemestre() {
        return anoSemestreField.getText();
    }
    public String getCodigo() {
        return codigoPlano;
    }
    public String getAtividadesDiscente() {
        return atividadesDiscenteField.getText();
    }
    public String getMetodologiaEnsino() {
        return metodologiaField.getText();
    }
    public String getSistemaAv() {
        return sistemaAvalicaoField.getText();
    }
    public LinkedHashMap<String, String> getCalendarioAtvField() {
        LinkedHashMap<String, String> calendarioAtv = new LinkedHashMap<String, String>();

        int numColunas = calendarioAtvField.getRowCount();

        for(int i = 0 ; i < numColunas ; i++) {
            Object dataObj = calendarioAtvField.getValueAt(i, 0); // pega data
            Object atividadeObj = calendarioAtvField.getValueAt(i, 1); // pega atividade

            String data;
            if (dataObj != null) {
                data = dataObj.toString().trim();
            } else {
                data = "";
            }
            String atividade;
            if (atividadeObj != null) {
                atividade = atividadeObj.toString().trim();
            } else {
                atividade = "";
            }

            if (!data.isEmpty()) {
                calendarioAtv.put(data, atividade);
            }
        }
        return calendarioAtv;
    }

    public JFrame getSystemFrame() {
        return systemFrame;
    }

    public JPanel getPainelDoSistema() {
        return painelDoSistema;
    }
}
