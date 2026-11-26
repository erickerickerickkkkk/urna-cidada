package br.unijorge.urna.model;

 public class CandidatoProporcional extends ParticipanteEleitoral {

     public CandidatoProporcional(String numero, String nome, String partido, String caminhoFoto) {
         super(numero, nome, partido, caminhoFoto);
         if (numero.length() != 4) throw new IllegalArgumentException("São necessários 4 dígitos");
     }

     public String getTipoCargo() {
         return "Deputado Federal";
     }

     public int getQuantidadeDigitos() {


         return 4;
     }
 }
