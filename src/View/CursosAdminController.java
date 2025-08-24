package View;

import Business.*;
import javax.swing.*;

/*
 *   CONTROLADOR DA VIEW DE CURSOS (ADMIN)
 */
public class CursosAdminController implements Observer{
    private Model model;
    private CursosAdminView view;


    /*
     *   INICIALIZADOR DO CONTROLADOR
     */
    public void init(Model model, CursosAdminView view) {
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
        // Tomada de decisão baseada em eventos
        switch (event) {
            // Botão SAIR clicado
            case "Sair":
                model.deslogarUsuario();

                // Inicializa tela incial (MainView)
                MainView view1 = new MainView();
                model.detachObserver(this);
                view1.init(model, view.getSystemFrame(), view.getPainelDoSistema(), "noMsg");
                break;

            // Botão ADICIONAR CURSO clicado
            case "BotaoAdicionarCursoClicado":

                String novoCurso = view.getNovoCurso();
                try {
                    model.registrarCurso(novoCurso);

                    CursosAdminView view2 = new CursosAdminView();
                    model.detachObserver(this);
                    view2.init(model, view.getSystemFrame(), view.getPainelDoSistema(), "noMsg");
                }
                catch (CursoInvalidoException e){
                    CursosAdminView view2 = new CursosAdminView();
                    model.detachObserver(this);
                    view2.init(model, view.getSystemFrame(), view.getPainelDoSistema(), "Error");
                }
                break;

            // Curso clicado
            default:
                // Inicializa tela de Disciplinas do curso
                DisciplinasAdminView view6 = new DisciplinasAdminView();
                model.detachObserver(this);
                view6.init(model, view.getSystemFrame(), view.getPainelDoSistema(), event, "noMsg");
                break;
        }
    }


    /*
     *   CHAMADO QUANDO OCORRE MUDANÇA NA MODEL
     */
    public void update() {

    }
}
