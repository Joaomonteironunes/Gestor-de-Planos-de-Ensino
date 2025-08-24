package View;

import Business.*;
import javax.swing.*;


/*
 *   CONTROLADOR DA VIEW DE REGISTRO DE USUÁRIO
 */
public class RegistroController implements Observer {
    private Model model;
    private RegistroView view;


    /*
     *   INICIALIZADOR DO CONTROLADOR
     */
    public void init(Model model, RegistroView view) {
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
        switch (event) {
            case "RegisterButtomClicked":
                // Armazena os dados passados nos campos do menu registrar na view
                String nome = view.getNome();
                String login = view.getLogin();
                String matricula = view.getMatricula();
                String senha = view.getSenha();
                boolean isProfessor = view.getIsProfessor();

                try {
                    model.setUsuario(nome, matricula, login, senha, isProfessor);

                    MainView view3 = new MainView();
                    model.detachObserver(this);
                    view3.init(model, view.getSystemFrame(), view.getPainelDoSistema(), "OK");
                }
                catch (RegistroInvalidoException e) {
                    MainView view4 = new MainView();
                    model.detachObserver(this);
                    view4.init(model, view.getSystemFrame(), view.getPainelDoSistema(), "Error");
                }
                break;

            case "BackButtomClicked":
                MainView view1 = new MainView();
                model.detachObserver(this);
                view1.init(model, view.getSystemFrame(), view.getPainelDoSistema(), "noMsg");
        }
    }


    /*
     *   CHAMADO QUANDO OCORRE MUDANÇA NA MODEL (SE NECESSÁRIO)
     */
    public void update() {

    }
}
