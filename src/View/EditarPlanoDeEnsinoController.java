package View;

import Business.*;
import javax.swing.*;
import java.util.LinkedHashMap;

public class EditarPlanoDeEnsinoController implements Observer {
    private Model model;
    private EditarPlanoDeEnsinoView view;


    // Inicializa o controller
    public void init(Model model, EditarPlanoDeEnsinoView view) {
        if (model != null && view != null) {
            this.model = model;
            this.view = view;
            model.attachObserver(this);
        }
    }


    // Decide o que fazer com o que receber da view
    public void handleEvent(String event) {
        // Armazenando dados passados na view
        String codigo = view.getCodigo();
        String disciplina = view.getDisciplina();
        String curso = view.getCurso();
        String anoSemestre = view.getAnoSemestre();
        String professor = model.getUsuarioAutenticadoNome();
        String atividadeDiscente = view.getAtividadesDiscente();
        String metodologiaEnsino = view.getMetodologiaEnsino();
        String sistemaAv = view.getSistemaAv();
        LinkedHashMap<String, String> calendarioAtv = view.getCalendarioAtvField();


        switch (event) {
            case "BotaoVoltarClicado":
                DisciplinaProfessorView view7 = new DisciplinaProfessorView();
                model.detachObserver(this);
                view7.init(model, view.getSystemFrame(), view.getPainelDoSistema(), curso, disciplina, "noMsg");
                break;

            case "BotaoRegistrarClicado":
                try {
                    model.editarPlanoDeEnsino(curso, disciplina, anoSemestre, codigo, metodologiaEnsino,
                            atividadeDiscente, sistemaAv, calendarioAtv);

                    model.adicionarProfessorDisciplina(curso, disciplina, professor);
                    DisciplinaProfessorView view8 = new DisciplinaProfessorView();
                    model.detachObserver(this);
                    view8.init(model, view.getSystemFrame(), view.getPainelDoSistema(), curso, disciplina, "OK");
                }
                catch (CodigoInvalidoException | PlanoInvalidoException e){
                     DisciplinaProfessorView view9 = new DisciplinaProfessorView();
                     model.detachObserver(this);
                     view9.init(model, view.getSystemFrame(), view.getPainelDoSistema(), curso, disciplina, "Error");
                }
                break;
        }
    }


    /*
     *   Chamado quando ocorre mudança na MODEL (Opcional)
     */
    public void update() {

    }
}
