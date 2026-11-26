package br.unijorge.urna.service;

 import br.unijorge.urna.model.CandidatoMajoritario;
 import br.unijorge.urna.model.CandidatoProporcional;

 import java.util.LinkedHashMap;
 import java.util.Map;

 public class BancoCandidatos {
     private static final Map<String, CandidatoProporcional> DEPUTADOS = new LinkedHashMap<>();
     private static final Map<String, CandidatoMajoritario> PRESIDENTES = new LinkedHashMap<>();

     static {
         DEPUTADOS.put("1010", new CandidatoProporcional("1010", "Profa. Helena Luz", "PCI - Partido da Ciência", ""));
         DEPUTADOS.put("2020", new CandidatoProporcional("2020", "Lucas Verde", "PMA - Partido do Meio Ambiente", ""));
         DEPUTADOS.put("3030", new CandidatoProporcional("3030", "Mariana Código", "PTE - Partido da Tecnologia", ""));
         DEPUTADOS.put("4040", new CandidatoProporcional("4040", "Carlos Cultura", "PED - Partido da Educação", ""));

         PRESIDENTES.put("10", new CandidatoMajoritario("10", "Dr. Alan Turing Jr.", "PCI - Partido da   Ciência", "Ada Lovelace", ""));
         PRESIDENTES.put("20", new CandidatoMajoritario("20", "Marina Floresta", "PMA - Partido do Meio Ambiente", "Chico Rios", ""));
         PRESIDENTES.put("30", new CandidatoMajoritario("30", "Sofia Inovação", "PTE - Partido da Tecnologia", "Rafael Dados", ""));
         PRESIDENTES.put("40", new CandidatoMajoritario("40", "Prof. Paulo Saber", "PED - Partido da Educação", "Anísio Bahia", ""));
     }

     public static CandidatoProporcional buscarDeputado(String numero) {
         return DEPUTADOS.get(numero);
     }

     public static CandidatoMajoritario buscarPresidente(String numero) {
         return PRESIDENTES.get(numero);
     }

     public static String getColaEleitoralTexto() {
         StringBuilder sb = new StringBuilder();
         sb.append("=== COLA ELEITORAL (CANDIDATOS FICTÍCIOS) ===\n\n");
         sb.append("DEPUTADO FEDERAL (4 dígitos):\n");
         for (CandidatoProporcional d : DEPUTADOS.values()) {
             sb.append(" ").append(d.getNumero()).append(" - ").append(d.getNome()).append(" (").append(d.getPartido()).append(")\n");
         }
         sb.append("\nPRESIDENTE (2 dígitos):\n");
         for (CandidatoMajoritario p : PRESIDENTES.values()) {
             sb.append(" ").append(p.getNumero()).append(" - ").append(p.getNome()).append(" | Vice: ").append(p.getNomeVice()).append("\n");
         }
         return sb.toString();
     }
 }
