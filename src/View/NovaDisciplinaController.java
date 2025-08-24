package View;

import Business.*;

import java.util.ArrayList;

/*
 *   CONTROLADOR DA VIEW DO MENU DE NOVA DISCIPLINA
 */
public class NovaDisciplinaController implements Observer {
    private Model model;
    private NovaDisciplinaView view;


    /*
     *   INICIALIZADOR DO CONTROLADOR
     */
    public void init(Model model, NovaDisciplinaView view) {
        if (model != null && view != null) {
            this.model = model;
            this.view = view;
            model.attachObserver(this);
        }
    }


    /*
     *   TOMA DECISÃO COM BASE NA VIEW
     */
    public void handleEvent(String event) {
        // Recebe o curso acessado da View
        String curso = view.getCurso();

        switch (event) {
            case "BotaoVoltarClicado":
                DisciplinasAdminView view2 = new DisciplinasAdminView();
                model.detachObserver(this);
                view2.init(model, view.getSystemFrame(), view.getPainelDoSistema(), curso, "noMsg");
                break;

            case "BotaoRegistrarDisciplinaClicado":
                String unidade = view.getUnidade();
                String estruturaC = view.getEstruturaCurricular();
                String disciplina = view.getNome();
                String codigo = view.getCodigo();
                String carater = view.getCarater();
                String regime = view.getRegime();
                int cargaTeorica = view.getCargaTeorica();
                int cargaPratica = view.getCargaPratica();
                int cargaEaD = view.getCargaEaD();
                int cargaExtensao = view.getCargaExtensao();
                String justificativa = view.getJustificativa();
                String ementa = view.getEmenta();
                String objetivos = view.getObjetivos();
                String bibliografia = view.getBibliografia();
                ArrayList<String> preRequisitos = view.getPreRequisitos();
                ArrayList<String> coRequisitos = view.getCoRequisitos();
                ArrayList<String> equivalencias = view.getEquivalencias();

                if (model.disciplinaNaoExiste(curso, disciplina, codigo)) {
                    if (model.adicionarDisciplina(
                            curso, unidade, estruturaC, disciplina, codigo, carater,
                            regime, cargaTeorica, cargaPratica, cargaEaD, cargaExtensao,
                            justificativa, ementa, objetivos, bibliografia,
                            preRequisitos, coRequisitos, equivalencias)) {
                        DisciplinasAdminView view3 = new DisciplinasAdminView();
                        model.detachObserver(this);
                        view3.init(model, view.getSystemFrame(), view.getPainelDoSistema(), curso, "OK");
                    } else {
                        DisciplinasAdminView view3 = new DisciplinasAdminView();
                        model.detachObserver(this);
                        view3.init(model, view.getSystemFrame(), view.getPainelDoSistema(), curso, "Error");
                    }
                } else {
                    DisciplinasAdminView view3 = new DisciplinasAdminView();
                    model.detachObserver(this);
                    view3.init(model, view.getSystemFrame(), view.getPainelDoSistema(), curso, "Error");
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
