package app;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
//import view.TelaProjeto;
 import view.TelaTarefa;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {

            @Override
            public void run() {

                try {
                    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                } catch (Exception e) {
                    System.out.println("Não foi possível carregar o visual moderno do sistema.");
                }

               // new TelaProjeto();
                new TelaTarefa();


            }

        });

    }
}