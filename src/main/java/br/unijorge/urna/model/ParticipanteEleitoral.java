package br.unijorge.urna.model;

import java.util.Objects;

public abstract class ParticipanteEleitoral {
    private final String numero;
    private final String nome;
    private final String partido;
    private final String caminhoFoto;

    protected ParticipanteEleitoral(String numero, String nome, String partido, String caminhoFoto) {
        this.numero = Objects.requireNonNull(numero);
        this.nome = Objects.requireNonNull(nome);
        this.partido = Objects.requireNonNull(partido);
        this.caminhoFoto = Objects.requireNonNull(caminhoFoto);
        if (!numero.matches("[0-9]+")) throw new IllegalArgumentException("Número inválido");
    }
    public String getNumero() { return numero; }
    public String getNome() { return nome; }
    public String getPartido() { return partido; }
    public String getCaminhoFoto() { return caminhoFoto; }
    public abstract String getTipoCargo();
    public abstract int getQuantidadeDigitos();
}
