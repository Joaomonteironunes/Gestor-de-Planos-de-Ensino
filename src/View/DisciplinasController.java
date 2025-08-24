package View;

import Business.*;


/*
 *   CONTROLADOR DA DISCIPLINASVIEW
 */
public class DisciplinasController implements Observer {
    private Model model;
    private DisciplinasView view;


    /*
     *   INICIALIZADOR DO CONTROLADOR
     */
    public void init(Model model, DisciplinasView view) {
        if (model != null && view != null) {
            this.model = model;
            this.view = view;
            model.attachObserver(this);
        }
    }


    /*
     *   TOMA DECISÕES COM BASE NO QUE RECEBER DA VIEW
     */
    public void handleEvent(String event) {
        // Recebe o curso acessado da View
        String curso = view.getCurso();
        // Tomada de decisão baseada em eventos
        if (event.equals("BotaoVoltarClicado")) {
            // Botão VOLTAR clicado
            if (model.getUsuarioAutenticadoLogin().equals("admin")) {
                // Se user é admin, volta pra tela de cursos do admin
                CursosAdminView view2 = new CursosAdminView();
                model.detachObserver(this);
                view2.init(model, view.getSystemFrame(), view.getPainelDoSistema(), "noMsg");
            } else {
                // Se user não é admin, volta pra tela de cursos do user comum
                CursosView view3 = new CursosView();
                model.detachObserver(this);
                view3.init(model, view.getSystemFrame(), view.getPainelDoSistema());
            }
        } else {
            // Verifica se o usuário é professor
            if (model.userIsProfessor(model.getUsuarioAutenticadoLogin())) {
                // Se usuário é professor, mostra a tela da disciplina do professor
                DisciplinaProfessorView view7 = new DisciplinaProfessorView();
                model.detachObserver(this);
                view7.init(model, view.getSystemFrame(), view.getPainelDoSistema(), curso, event, "noMsg");
            } else {
                // Se usuário é aluno, mostra a tela da disciplina do aluno
                DisciplinaAlunoView view7 = new DisciplinaAlunoView();
                model.detachObserver(this);
                view7.init(model, view.getSystemFrame(), view.getPainelDoSistema(), curso, event);
            }
        }
    }


    /*
     *   CHAMADO QUANDO OCORRE MUDANÇAS NA MODEL
     */
    public void update() {

    }
}
