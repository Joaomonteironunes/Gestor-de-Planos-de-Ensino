package View;

import Business.*;
import javax.swing.*;
import java.util.LinkedHashMap;


/*
 *   CONTROLADOR DA VIEW DE NOVO PLANO DE ENSINO
 */
public class NovoPlanoDeEnsinoController implements Observer {
    private Model model;
    private NovoPlanoDeEnsinoView view;


    /*
     *    INICIALIZADOR DO CONTROLADOR
     */
    public void init(Model model, NovoPlanoDeEnsinoView view) {
        if (model != null && view != null) {
           this.model = model;
           this.view = view;
           model.attachObserver(this);
        }
    }


    /*
     *   DECIDE O QUE FAZER COM BASE NA VIEW
     */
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
                    model.codigoValido(codigo, curso, disciplina);
                    model.registrarPlanoDeEnsino(curso, disciplina,
                            anoSemestre, codigo, professor, metodologiaEnsino,
                            atividadeDiscente, sistemaAv, calendarioAtv);
                    model.adicionarProfessorDisciplina(curso, disciplina, professor);
                    DisciplinaProfessorView view8 = new DisciplinaProfessorView();
                    model.detachObserver(this);
                    view8.init(model, view.getSystemFrame(), view.getPainelDoSistema(), curso, disciplina, "OK");
                } catch (CodigoInvalidoException | PlanoInvalidoException e ) {
                    DisciplinaProfessorView view8 = new DisciplinaProfessorView();
                    model.detachObserver(this);
                    view8.init(model, view.getSystemFrame(), view.getPainelDoSistema(), curso, disciplina, "Error");
                }
                break;
        }
    }


    /*
     *   CHAMADO QUANDO OCORRE MUDANÇA NA MODEL
     */
    public void update() {

    }
}
