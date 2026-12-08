package app;

import javax.swing.SwingUtilities;
import view.TelaCadastroAluno;

/**
 * Ponto de entrada da aplicação.
 */
public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TelaCadastroAluno tela = new TelaCadastroAluno();
            tela.setVisible(true);
        });
    }
}
