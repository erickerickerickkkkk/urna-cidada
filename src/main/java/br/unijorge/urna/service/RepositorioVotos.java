package br.unijorge.urna.service;

 import br.unijorge.urna.model.Voto;
 import java.util.List;

 public interface RepositorioVotos {
     void registrarVoto(Voto voto);
     List<Voto> listarTodosVotos();
     String getModoOperacao();
 }
