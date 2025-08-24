package View;

import Business.*;
import javax.swing.*;


/*
 *    CONTROLADOR DA VIEW DE CURSOS
 */
public class CursosController implements Observer{
    private Model model;
    private CursosView view;


    /*
     *    Inicializador do CONTROLADOR
     */
    public void init(Model model, CursosView view) {
        if (model != null && view != null) {
            this.model = model;
            this.view = view;
            model.attachObserver(this);
        }
    }


    /*
     *    Toma decisão baseado no que vier da VIEW
     */
    public void handleEvent(String event) {
        // Tomada de decisão baseada em eventos
        if (event.equals("Sair")) {
            // Botão SAIR clicado
            model.deslogarUsuario();
            // Inicializa tela incial (MainView)
            MainView view1 = new MainView();
            model.detachObserver(this);
            view1.init(model, view.getSystemFrame(), view.getPainelDoSistema(), "noMsg");

        } else {
            // Inicializa tela de Disciplinas do curso
            DisciplinasView view6 = new DisciplinasView();
            model.detachObserver(this);
            view6.init(model, view.getSystemFrame(), view.getPainelDoSistema(), event);
        }
    }


    /*
     *    Chamado quando ocorre mudanças na MODEL
     */
    public void update() {

    }
}
