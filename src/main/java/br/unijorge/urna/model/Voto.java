package br.unijorge.urna.model;

import java.time.Instant;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

public class Voto {
    private final String id, cargo, numeroDigitado, nomeCandidato, partido, dataHora;
    private final TipoVoto tipoVoto;

    public Voto(String cargo, String numeroDigitado, String nomeCandidato,
                String partido, TipoVoto tipoVoto) {
        this(UUID.randomUUID().toString(), cargo, numeroDigitado, nomeCandidato,
                partido, tipoVoto, Instant.now().toString());
    }

    public Voto(String id, String cargo, String numeroDigitado, String nomeCandidato,
                String partido, TipoVoto tipoVoto, String dataHora) {
        this.id = Objects.requireNonNull(id);
        this.cargo = Objects.requireNonNull(cargo);
        this.numeroDigitado = Objects.requireNonNull(numeroDigitado);
        this.nomeCandidato = Objects.requireNonNull(nomeCandidato);
        this.partido = Objects.requireNonNull(partido);
        this.tipoVoto = Objects.requireNonNull(tipoVoto);
        this.dataHora = Objects.requireNonNull(dataHora);
    }
    public String getId() { return id; }
    public String getCargo() { return cargo; }
    public String getNumeroDigitado() { return numeroDigitado; }
    public String getNomeCandidato() { return nomeCandidato; }
    public String getPartido() { return partido; }
    public TipoVoto getTipoVoto() { return tipoVoto; }
    public String getDataHora() { return dataHora; }

    public Map<String, Object> toMap() {
        return Map.of("cargo", cargo, "numeroDigitado", numeroDigitado,
                "nomeCandidato", nomeCandidato, "partido", partido,
                "tipoVoto", tipoVoto.name(), "dataHora", dataHora);
    }
}
