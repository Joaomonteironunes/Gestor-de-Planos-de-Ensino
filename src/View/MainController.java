package View;

import Business.*;
import javax.swing.*;


/*
 *    Controlador da MAINVIEW
 */
public class MainController implements Observer {
    private Model model;
    private MainView view;


    /*
     *    Inicializador do CONTROLADOR
     */
    public void init(Model model, MainView view) {
        if (model != null && view != null) {
            this.model = model;
            this.view = view;
            model.attachObserver(this);
        }
    }


    /*
     *    Decidirá o que fazer com base na VIEW
     */
    public void handleEvent(String event) {
        // Tomada de decisão baseada em evento
        switch (event) {
            // Botão Login clicado
            case "Login":
                // Pega os dados passados nos campos de login
                String login = view.getLoginField();
                String senha = view.getSenhaField();
                // Manda o model autenticar o usuario
                try {
                    boolean usuarioAutenticado = model.autenticarUsuario(login, senha);

                    // se chegar aqui, autenticou mesmo, então escolhe a próxima view
                    if (usuarioAutenticado) {
                        if (login.equals("admin")) {
                            CursosAdminView view1 = new CursosAdminView();
                            model.detachObserver(this);
                            view1.init(model, view.getSystemFrame(), view.getPainelDoSistema(), "noMsg");
                        } else {
                            CursosView view2 = new CursosView();
                            model.detachObserver(this);
                            view2.init(model, view.getSystemFrame(), view.getPainelDoSistema());
                        }
                    }

                } catch (LoginInvalidoException e) {
                    // volta para a main view com mensagem de alerta
                    MainView view3 = new MainView();
                    model.detachObserver(this);
                    view3.init(model, view.getSystemFrame(), view.getPainelDoSistema(), "InvalidUserOrPass");
                }
                break;
            // Botão Registrar Clicado
            case "Registrar":
                // Inicializa a tela de registro
                RegistroView view5 = new RegistroView();
                model.detachObserver(this);
                view5.init(model, view.getSystemFrame(), view.getPainelDoSistema());
        }
    }


    /*
     *    Chamado quando ocorre mudanças na MODEL
     */
    public void update(){
        model.logarUsuario(view.getLoginField());
    }
}
