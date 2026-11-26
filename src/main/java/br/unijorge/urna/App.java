package br.unijorge.urna;

import br.unijorge.urna.service.FirebaseService;
import br.unijorge.urna.service.RepositorioLocalFallback;
import br.unijorge.urna.service.RepositorioVotos;
import br.unijorge.urna.view.TelaUrnaFrame;
import javax.swing.*;
import java.util.Arrays;

public class App {
    public static void main(String[] args) {
        boolean offline = Arrays.asList(args).contains("--offline") ||
                System.getenv("GOOGLE_APPLICATION_CREDENTIALS") == null ||
                System.getenv("GOOGLE_APPLICATION_CREDENTIALS").isBlank();
        RepositorioVotos repositorio = offline ? new RepositorioLocalFallback() : new FirebaseService();
        SwingUtilities.invokeLater(() -> {
            try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
            catch (Exception ignored) { }
            new TelaUrnaFrame(repositorio).setVisible(true);
        });
    }
}
