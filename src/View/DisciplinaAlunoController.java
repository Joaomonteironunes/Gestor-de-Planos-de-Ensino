package View;

import Business.*;
import javax.swing.*;


/*
 *   CONTROLADOR DA DISCIPLINAALUNOVIEW
 */
public class DisciplinaAlunoController implements Observer {
    private Model model;
    private DisciplinaAlunoView view;


    /*
     *   INICIALIZADOR DO CONTROLADOR
     */
    public void init(Model model, DisciplinaAlunoView view) {
        if (model != null && view != null) {
           this.model = model;
           this.view = view;
           model.attachObserver(this);
        }
    }


    /*
     *   TOMA DECISÕES COM BASE NA VIEW
     */
    public void handleEvent(String event) {
        // Dados recebidos da view
        String planoDeEnsino = view.getCodPlano();
        String curso = view.getCurso();
        String disciplina = view.getDisciplina();

        // Tomada de decisão baseada em eventos
        switch (event) {
            // Botão "VOLTAR" clicado
            case "BotaoVoltarClicado":
                // Instancia uma nova tela de disciplinas
                if (model.getUsuarioAutenticadoLogin().equals("admin")) {
                    DisciplinasAdminView view6 = new DisciplinasAdminView();
                    model.detachObserver(this);
                    view6.init(model, view.getSystemFrame(), view.getPainelDoSistema(), curso, "noMsg");

                } else {
                    DisciplinasView view6 = new DisciplinasView();
                    model.detachObserver(this);
                    view6.init(model, view.getSystemFrame(), view.getPainelDoSistema(), curso);
                }
                break;

            // Plano de ensino clicado
            case "AcessarPlano":
                // Instancia uma nova tela de plano de ensino
                PlanoDeEnsinoView view12 = new PlanoDeEnsinoView();
                model.detachObserver(this);
                view12.init(model, view.getSystemFrame(), view.getPainelDoSistema(), curso, disciplina, planoDeEnsino);
                break;
        }
    }


    /*
     *   CHAMADO QUANDO OCORRER MUDANÇAS NA MODEL
     */
    public void update() {

    }
}
