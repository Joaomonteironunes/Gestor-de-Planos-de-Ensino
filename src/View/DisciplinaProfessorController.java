package View;

import Business.*;
import javax.swing.*;


/*
 *   CONTROLADOR DA VIEW DO MENU DA DISCIPLINA (PROFESSOR)
 */
public class DisciplinaProfessorController implements Observer {
    private Model model;
    private DisciplinaProfessorView view;


    /*
     *   INICIALIZADOR DO CONTROLADOR
     */
    public void init(Model model, DisciplinaProfessorView view) {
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
        String curso = view.getCurso();
        String disciplina = view.getDisciplina();
        String codigoPlano = view.getCodigoPlano();

        // Tomada de decisão baseada em eventos
        switch (event) {
            // Botão "VOLTAR"
            case "BotaoVoltarClicado":
                // Instancia uma nova tela de disciplinas
                DisciplinasView view6 = new DisciplinasView();
                model.detachObserver(this);
                view6.init(model, view.getSystemFrame(), view.getPainelDoSistema(), curso);
                break;
            // Botão "ADICIONAR PLANO"
            case "AdicionarPlanoDeEnsino":
                // Instancia uma nova tela de criar plano
                NovoPlanoDeEnsinoView view8 = new NovoPlanoDeEnsinoView();
                model.detachObserver(this);
                view8.init(model, view.getSystemFrame(), view.getPainelDoSistema(), curso, disciplina);
                break;
            // Botão "EDITAR PLANO"
            case "EditarPlanoBotaoClicado":
                // Verifica se o plano pertence ao professor que está logado
                if (model.planoPertenceProfessor(codigoPlano, curso, disciplina)) {
                    // Instancia uma nova tela de edição de plano
                    EditarPlanoDeEnsinoView view9 = new EditarPlanoDeEnsinoView();
                    model.detachObserver(this);
                    view9.init(model, view.getSystemFrame(), view.getPainelDoSistema(), curso, disciplina, codigoPlano);
                    break;
                } else {
                    // Instancia uma nova tela da disciplina
                    DisciplinaProfessorView view10 = new DisciplinaProfessorView();
                    model.detachObserver(this);
                    view10.init(model, view.getSystemFrame(), view.getPainelDoSistema(), curso, disciplina, "Error");
                }
                break;
            // Botão "REMOVER PLANO"
            case "RemoverPlano":
                // Verifica se o plano pertence ao professor que está logado
                if (model.planoPertenceProfessor(codigoPlano, curso, disciplina)) {
                    // Remove o plano da base de dados
                    model.removerPlanoDeEnsino(curso, disciplina, codigoPlano);
                    // Caso não sobre nenhum plano de ensino do professor
                    // Nesta disciplina, remove ele da disciplina
                    model.removerProfessorDisciplina(curso, disciplina);
                    // Instancia uma nova tela de disciplina
                    DisciplinaProfessorView view11 = new DisciplinaProfessorView();
                    model.detachObserver(this);
                    view11.init(model, view.getSystemFrame(), view.getPainelDoSistema(), curso, disciplina, "OK");
                } else {
                    // Instancia uma nova tela de disciplina
                    DisciplinaProfessorView view11 = new DisciplinaProfessorView();
                    model.detachObserver(this);
                    view11.init(model, view.getSystemFrame(), view.getPainelDoSistema(), curso, disciplina, "Error");
                }
                break;
            // Plano de ensino clicado
            case "AcessarPlano":
                // Instancia uma nova tela de plano de ensino
                PlanoDeEnsinoView view12 = new PlanoDeEnsinoView();
                model.detachObserver(this);
                view12.init(model, view.getSystemFrame(), view.getPainelDoSistema(), curso, disciplina, codigoPlano);
                break;
        }
    }


    /*
     *   CHAMADO QUANDO OCORRE MUDANÇA NA MODEL
     */
    public void update() {

    }
}
