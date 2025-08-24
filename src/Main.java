import View.*;
import Business.*;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        Model model = Model.getInstancia();
        model.setUniversidade(new Universidade("Universidade Federal do Ceará"));

        /*
         * Para testes
         */
        BaseDeDados.carregarDados(model);
        /*
         * Para testes
         */

        /*
         * Usar aparência do sistema
         */
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        /*
         * Usar aparência do sistema
         */

        MainView view1 = new MainView();
        view1.init(model, new JFrame(), new JPanel(), "noMsg");
    }
}