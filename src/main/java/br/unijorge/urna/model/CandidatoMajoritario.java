package br.unijorge.urna.model;

 public class CandidatoMajoritario extends ParticipanteEleitoral {
     private final String nomeVice;

     public CandidatoMajoritario(String numero, String nome, String partido, String nomeVice, String
 caminhoFoto) {
         super(numero, nome, partido, caminhoFoto);
         if (numero.length() != 2) throw new IllegalArgumentException("São necessários 2 dígitos");
         this.nomeVice = java.util.Objects.requireNonNull(nomeVice);
     }

     public String getNomeVice() { return nomeVice; }


     public String getTipoCargo() {
         return "Presidente";
     }

     public int getQuantidadeDigitos() {
         return 2;
     }
 }
