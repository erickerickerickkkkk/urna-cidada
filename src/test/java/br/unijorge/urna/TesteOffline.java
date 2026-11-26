package br.unijorge.urna;

import br.unijorge.urna.model.*;
import br.unijorge.urna.service.*;
import br.unijorge.urna.view.*;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public class TesteOffline {
    static TelaUrnaFrame tela;
    static RepositorioLocalFallback repo = new RepositorioLocalFallback();
    static void exigir(boolean ok, String mensagem) {
        if (!ok) throw new AssertionError(mensagem);
    }
    static JButton buscar(Container c, String texto) {
        for (Component item : c.getComponents()) {
            if (item instanceof JButton b && texto.equals(b.getText())) return b;
            if (item instanceof Container sub) {
                JButton b = buscar(sub, texto);
                if (b != null) return b;
            }
        }
        return null;
    }
    static void clicar(String texto) throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            JButton b = buscar(tela, texto);
            exigir(b != null, "Botão não encontrado: " + texto);
            b.doClick(0);
        });
    }
    static void digitar(String numero) throws Exception {
        for (char c : numero.toCharArray()) clicar(String.valueOf(c));
    }
    static void aguardarRegistros(int n) throws Exception {
        long fim = System.currentTimeMillis() + 4000;
        while (repo.listarTodosVotos().size() < n && System.currentTimeMillis() < fim)
            Thread.sleep(20);
        Thread.sleep(120);
        exigir(repo.listarTodosVotos().size() == n, "Quantidade de registros: " + n);
    }
    static String lerTexto(Container c) {
        for (Component item : c.getComponents()) {
            if (item instanceof JTextArea a) return a.getText();
            if (item instanceof Container sub) {
                String t = lerTexto(sub);
                if (t != null) return t;
            }
        }
        return null;
    }
    public static void main(String[] args) throws Exception {
        try {
            exigir(BancoCandidatos.buscarDeputado("1010").getQuantidadeDigitos() == 4, "Deputado");
            exigir(BancoCandidatos.buscarPresidente("10").getQuantidadeDigitos() == 2, "Presidente");
            SwingUtilities.invokeAndWait(() -> { tela = new TelaUrnaFrame(repo); tela.setVisible(true); });
            digitar("9999"); clicar("CORRIGE"); digitar("1010"); clicar("CONFIRMA"); aguardarRegistros(1);
            digitar("10"); clicar("CONFIRMA"); aguardarRegistros(2);
            Thread.sleep(3600);
            clicar("BRANCO"); clicar("CONFIRMA"); aguardarRegistros(3);
            digitar("99"); clicar("CONFIRMA"); aguardarRegistros(4);
            List<Voto> votos = repo.listarTodosVotos();
            exigir(votos.get(0).getTipoVoto() == TipoVoto.VALIDO, "Deputado válido");
            exigir(votos.get(1).getTipoVoto() == TipoVoto.VALIDO, "Presidente válido");
            exigir(votos.get(2).getTipoVoto() == TipoVoto.BRANCO, "Branco");
            exigir(votos.get(3).getTipoVoto() == TipoVoto.NULO, "Nulo");
            repo.registrarVoto(votos.get(0));
            exigir(repo.listarTodosVotos().size() == 4, "ID duplicado");
            Voto v = votos.get(0);
            Voto copia = new Voto(v.getId(), v.getCargo(), v.getNumeroDigitado(), v.getNomeCandidato(),
                    v.getPartido(), v.getTipoVoto(), v.getDataHora());
            exigir(v.getDataHora().equals(copia.getDataHora()), "Data original");
            AtomicReference<String> boletim = new AtomicReference<>();
            SwingUtilities.invokeAndWait(() -> {
                TelaApuracaoDialog d = new TelaApuracaoDialog(tela, votos, repo.getModoOperacao());
                boletim.set(lerTexto(d)); d.dispose();
            });
            exigir(boletim.get().contains("Total de registros computados: 4"), "Boletim total");
            exigir(boletim.get().contains("1010 - Profa. Helena Luz"), "Boletim candidato");
            System.out.println("OK: correção, voto válido, branco, nulo, reinício, ID único, data e boletim.");
        } finally {
            if (tela != null) SwingUtilities.invokeAndWait(() -> tela.dispose());
        }
        System.exit(0);
    }
}
