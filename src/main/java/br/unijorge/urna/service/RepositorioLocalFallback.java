package br.unijorge.urna.service;
import br.unijorge.urna.model.Voto;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class RepositorioLocalFallback implements RepositorioVotos {
    private final Map<String, Voto> votosEmMemoria = new LinkedHashMap<>();
    public synchronized void registrarVoto(Voto voto) {
        votosEmMemoria.put(voto.getId(), voto);
    }
    public synchronized List<Voto> listarTodosVotos() {
        return List.copyOf(votosEmMemoria.values());
    }
    public String getModoOperacao() {
        return "Local (memória; não permanente)";
    }
}
