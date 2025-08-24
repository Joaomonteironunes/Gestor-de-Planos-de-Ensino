package View;

import Business.*;
import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;

public class PlanoDeEnsinoController implements Observer {
    private Model model;
    private PlanoDeEnsinoView view;


    // Inicialização do controller
    public void init(Model model, PlanoDeEnsinoView view) {
        if (model != null && view != null) {
            this.model = model;
            this.view = view;
            model.attachObserver(this);
        }
    }


    // Decide o que fazer com base no que foi passado na view
    public void handleEvent(String event) {
        String curso = view.getCurso();
        String disciplina = view.getDisciplina();

        if (event.equals("BotaoVoltarClicado")) {
            if (model.userIsProfessor(model.getUsuarioAutenticadoLogin())) {
                DisciplinaProfessorView view6 = new DisciplinaProfessorView();
                model.detachObserver(this);
                view6.init(model, view.getSystemFrame(), view.getPainelDoSistema(), curso, disciplina, "noMsg");
            } else {
                DisciplinaAlunoView view5 = new DisciplinaAlunoView();
                model.detachObserver(this);
                view5.init(model, view.getSystemFrame(), view.getPainelDoSistema(), curso, disciplina);
            }
        }
    }


    // update
    public void update() {

    }
}
