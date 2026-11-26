package br.unijorge.urna.view;

 import br.unijorge.urna.model.TipoVoto;
 import br.unijorge.urna.model.Voto;
 

 import javax.swing.*;
 import java.awt.*;
 import java.util.LinkedHashMap;
 import java.util.List;
 import java.util.Map;

 public class TelaApuracaoDialog extends JDialog {

     public TelaApuracaoDialog(JFrame parent, List<Voto> votos, String modo) {
         super(parent, "Boletim de Urna - Apuração da simulação", true);
         setSize(720, 480);
         setLocationRelativeTo(parent);
         setLayout(new BorderLayout(10, 10));

          JTextArea areaTexto = new JTextArea();
          areaTexto.setEditable(false);
          areaTexto.setFont(new Font("Monospaced", Font.PLAIN, 13));
          areaTexto.setMargin(new Insets(12, 12, 12, 12));

          


         StringBuilder sb = new StringBuilder();
         sb.append("====================================================\n");
         sb.append("       URNA CIDADÃ - SIMULAÇÃO EDUCATIVA      \n");
         sb.append("                 BOLETIM DE URNA                    \n");
         sb.append("====================================================\n");
         sb.append("Fonte: ").append(modo).append("\n");
         sb.append("Total de registros computados: ").append(votos.size()).append("\n\n");

         gerarSecaoCargo(sb, votos, "Deputado Federal");
         sb.append("\n----------------------------------------------------\n\n");
         gerarSecaoCargo(sb, votos, "Presidente");

         areaTexto.setText(sb.toString());
         add(new JScrollPane(areaTexto), BorderLayout.CENTER);

         JButton btnFechar = new JButton("Fechar Boletim");
         btnFechar.addActionListener(e -> dispose());
         JPanel rodape = new JPanel();
         rodape.add(btnFechar);
         add(rodape, BorderLayout.SOUTH);
     }

     private void gerarSecaoCargo(StringBuilder sb, List<Voto> votos, String cargo) {
         sb.append("CARGO: ").append(cargo.toUpperCase()).append("\n");
         Map<String, Integer> contagem = new LinkedHashMap<>();
         int brancos = 0;
         int nulos = 0;
         int validos = 0;

         for (Voto v : votos) {
             if (!cargo.equalsIgnoreCase(v.getCargo())) continue;
             if (v.getTipoVoto() == TipoVoto.BRANCO) {
                 brancos++;
             } else if (v.getTipoVoto() == TipoVoto.NULO) {
                 nulos++;
             } else {
                 validos++;
                 String chave = v.getNumeroDigitado() + " - " + v.getNomeCandidato() + " (" +
 v.getPartido() + ")";
                 contagem.put(chave, contagem.getOrDefault(chave, 0) + 1);
             }
         }

         if (contagem.isEmpty()) {
             sb.append(" Nenhum voto nominal registrado.\n");
         } else {
             for (Map.Entry<String, Integer> entry : contagem.entrySet()) {
                 sb.append(String.format(" %-40s : %d voto(s)\n", entry.getKey(), entry.getValue()));
             }
         }
         sb.append(String.format("\n Votos Nominais Válidos : %d\n", validos));
         sb.append(String.format(" Votos em Branco         : %d\n", brancos));
         sb.append(String.format(" Votos Nulos             : %d\n", nulos));
     }
 }
