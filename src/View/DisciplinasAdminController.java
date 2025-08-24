package View;

import Business.*;
import javax.swing.*;

/*
 *   CONTROLADOR DA VIEW DO MENU DAS DISCIPLINAS (ADMIN)
 */
public class DisciplinasAdminController implements Observer {
    private Model model;
    private DisciplinasAdminView view;


    /*
     *   INICIALIZADOR DO CONTROLADOR
     */
    public void init(Model model, DisciplinasAdminView view) {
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
        // Recebe o curso acessado da view
        String curso = view.getCurso();
        // Tomada de decisão baseada em eventos
        switch (event) {
            // Botão VOLTAR clicado
            case "BotaoVoltarClicado":
                CursosAdminView view2 = new CursosAdminView();
                model.detachObserver(this);
                view2.init(model, view.getSystemFrame(), view.getPainelDoSistema(), "noMsg");
                break;
            // Botão ADICIONAR DISCIPLINA Clicado
            case "BotaoAdicionarNovaDisciplina":
                NovaDisciplinaView view3 = new NovaDisciplinaView();
                model.detachObserver(this);
                view3.init(model, view.getSystemFrame(), view.getPainelDoSistema(), curso);
                break;
            // Disciplina Clicada
            default:
                DisciplinaAlunoView view7 = new DisciplinaAlunoView();
                model.detachObserver(this);
                view7.init(model, view.getSystemFrame(), view.getPainelDoSistema(), curso, event);
                break;
        }
    }


    /*
     *   CHAMADO QUANDO OCORRE MUDANÇA NA MODEL
     */
    public void update() {

    }
}
